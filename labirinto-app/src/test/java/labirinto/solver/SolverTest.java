package labirinto.solver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import labirinto.model.Estado;
import labirinto.model.No;
import labirinto.model.Sala;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Testes dos algoritmos de busca (pacote solver).
 * Os cenários 1, 2 e 3 são os mesmos da demonstração (Seção 4.4 do TCC, Tabela 3).
 */
class SolverTest {

    // ---------- utilitários ----------

    private static Sala sala(int n, int[]... barreiras) {
        Sala s = new Sala(n);
        for (int[] b : barreiras) {
            s.marcarBarreira(b[0], b[1]);
        }
        return s;
    }

    private static ResultadoBusca rodar(AlgoritmoBusca alg, Sala sala, int[] ini, int[] fim) {
        return alg.resolver(sala, new Estado(ini[0], ini[1]), new Estado(fim[0], fim[1]));
    }

    private static Sala cenario1() {
        return sala(4, new int[]{0, 1}, new int[]{1, 1}, new int[]{3, 2});
    }

    private static Sala cenario3() {
        return sala(4, new int[]{0, 1}, new int[]{1, 1}, new int[]{2, 1}, new int[]{3, 1});
    }

    private static final int[] ORIGEM = {0, 0};

    private static int[] canto(int n) {
        return new int[]{n - 1, n - 1};
    }

    // ---------- cenário 1: caminho único (grade 4x4 com obstáculos) ----------

    @Test
    @DisplayName("Cenário 1 - BFS: 14 nós, 6 passos, 1 caminho ótimo")
    void cenario1Bfs() {
        ResultadoBusca r = rodar(new BuscaLargura(), cenario1(), ORIGEM, canto(4));
        assertTrue(r.isEncontrou());
        assertEquals(14, r.getNosVisitados());
        assertEquals(6, r.getTamanhoCaminho());
        assertEquals(1, r.getTotalCaminhosOtimos());
    }

    @Test
    @DisplayName("Cenário 1 - DFS: 13 nós, 12 passos")
    void cenario1Dfs() {
        ResultadoBusca r = rodar(new BuscaProfundidade(), cenario1(), ORIGEM, canto(4));
        assertTrue(r.isEncontrou());
        assertEquals(13, r.getNosVisitados());
        assertEquals(12, r.getTamanhoCaminho());
    }

    @Test
    @DisplayName("Cenário 1 - A*: 9 nós, 6 passos")
    void cenario1AEstrela() {
        ResultadoBusca r = rodar(new BuscaAEstrela(), cenario1(), ORIGEM, canto(4));
        assertTrue(r.isEncontrou());
        assertEquals(9, r.getNosVisitados());
        assertEquals(6, r.getTamanhoCaminho());
    }

    // ---------- cenário 2: grade 3x3 vazia (seis caminhos ótimos) ----------

    @Test
    @DisplayName("Cenário 2 - BFS identifica os 6 caminhos ótimos de 4 passos")
    void cenario2Bfs() {
        ResultadoBusca r = rodar(new BuscaLargura(), sala(3), ORIGEM, canto(3));
        assertTrue(r.isEncontrou());
        assertEquals(19, r.getNosVisitados());
        assertEquals(4, r.getTamanhoCaminho());
        assertEquals(6, r.getTotalCaminhosOtimos());
        assertFalse(r.isTotalTruncado());
        assertEquals(6, r.getCaminhosOtimos().size());
    }

    @Test
    @DisplayName("Cenário 2 - DFS (9 nós, 8 passos) e A* (8 nós, 4 passos)")
    void cenario2DfsEAEstrela() {
        ResultadoBusca dfs = rodar(new BuscaProfundidade(), sala(3), ORIGEM, canto(3));
        assertEquals(9, dfs.getNosVisitados());
        assertEquals(8, dfs.getTamanhoCaminho());

        ResultadoBusca a = rodar(new BuscaAEstrela(), sala(3), ORIGEM, canto(3));
        assertEquals(8, a.getNosVisitados());
        assertEquals(4, a.getTamanhoCaminho());
    }

    // ---------- cenário 3: destino inalcançável ----------

    @Test
    @DisplayName("Cenário 3 - nenhum algoritmo encontra solução e todos visitam 4 nós")
    void cenario3SemSolucao() {
        for (AlgoritmoBusca alg : todos()) {
            ResultadoBusca r = rodar(alg, cenario3(), ORIGEM, canto(4));
            assertFalse(r.isEncontrou(), alg.getNomeCurto());
            assertEquals(4, r.getNosVisitados(), alg.getNomeCurto());
            assertEquals(0, r.getTamanhoCaminho(), alg.getNomeCurto());
            assertFalse(r.isLimiteNosAtingido(), alg.getNomeCurto());
        }
    }

    // ---------- propriedades gerais ----------

    private static List<AlgoritmoBusca> todos() {
        return List.of(new BuscaLargura(), new BuscaProfundidade(), new BuscaAEstrela());
    }

    private static List<Sala> grades() {
        return List.of(
            cenario1(),
            sala(3),
            sala(5),
            sala(6, new int[]{1, 1}, new int[]{1, 2}, new int[]{2, 4}, new int[]{3, 0},
                    new int[]{3, 3}, new int[]{4, 2}, new int[]{4, 3}, new int[]{0, 3}));
    }

    @Test
    @DisplayName("O caminho é válido: começa na origem, termina no destino, passos ortogonais, sem obstáculos")
    void caminhoValido() {
        for (Sala s : grades()) {
            int n = s.getDimensao();
            for (AlgoritmoBusca alg : todos()) {
                ResultadoBusca r = rodar(alg, s, ORIGEM, canto(n));
                String ctx = alg.getNomeCurto() + " em " + n + "x" + n;
                assertTrue(r.isEncontrou(), ctx);
                List<No> caminho = r.getCaminho();
                assertEquals(new Estado(0, 0), caminho.get(0).getEstado(), ctx);
                assertEquals(new Estado(n - 1, n - 1), caminho.get(caminho.size() - 1).getEstado(), ctx);
                assertEquals(r.getTamanhoCaminho() + 1, caminho.size(), ctx);
                for (int i = 0; i < caminho.size(); i++) {
                    Estado e = caminho.get(i).getEstado();
                    assertFalse(s.isBarreira(e.linha(), e.coluna()), ctx + " atravessa obstáculo");
                    if (i > 0) {
                        Estado p = caminho.get(i - 1).getEstado();
                        int d = Math.abs(e.linha() - p.linha()) + Math.abs(e.coluna() - p.coluna());
                        assertEquals(1, d, ctx + " passo não ortogonal");
                    }
                }
            }
        }
    }

    @Test
    @DisplayName("Otimalidade: BFS e A* têm o mesmo comprimento; DFS nunca é menor")
    void otimalidade() {
        for (Sala s : grades()) {
            int n = s.getDimensao();
            int bfs = rodar(new BuscaLargura(), s, ORIGEM, canto(n)).getTamanhoCaminho();
            int astar = rodar(new BuscaAEstrela(), s, ORIGEM, canto(n)).getTamanhoCaminho();
            int dfs = rodar(new BuscaProfundidade(), s, ORIGEM, canto(n)).getTamanhoCaminho();
            assertEquals(bfs, astar, "BFS e A* em " + n + "x" + n);
            assertTrue(dfs >= bfs, "DFS menor que o ótimo em " + n + "x" + n);
        }
    }

    @Test
    @DisplayName("Garantia de otimalidade declarada: BFS e A* sim, DFS não")
    void garantiaDeOtimalidade() {
        assertTrue(new BuscaLargura().garanteCaminhoOtimo());
        assertTrue(new BuscaAEstrela().garanteCaminhoOtimo());
        assertFalse(new BuscaProfundidade().garanteCaminhoOtimo());
    }

    @Test
    @DisplayName("Reprodutibilidade: a mesma execução produz sempre o mesmo resultado")
    void reprodutibilidade() {
        for (AlgoritmoBusca alg : todos()) {
            ResultadoBusca a = rodar(alg, cenario1(), ORIGEM, canto(4));
            ResultadoBusca b = rodar(alg, cenario1(), ORIGEM, canto(4));
            assertEquals(a.getNosVisitados(), b.getNosVisitados(), alg.getNomeCurto());
            assertEquals(a.getCaminho().toString(), b.getCaminho().toString(), alg.getNomeCurto());
            assertEquals(a.getLog(), b.getLog(), alg.getNomeCurto());
        }
    }

    // ---------- limites de visualização da BFS ----------

    @Test
    @DisplayName("BFS em grade grande e aberta é interrompida no teto de nós e marcada como parcial")
    void bfsAtingeTetoDeNos() {
        ResultadoBusca r = rodar(new BuscaLargura(), sala(9), ORIGEM, canto(9));
        assertTrue(r.isLimiteNosAtingido());
        assertEquals(BuscaLargura.LIMITE_NOS, r.getNosVisitados());
        assertFalse(r.isEncontrou());
    }

    @Test
    @DisplayName("Cenários pequenos não atingem o teto de nós")
    void cenariosPequenosNaoAtingemTeto() {
        assertFalse(rodar(new BuscaLargura(), cenario1(), ORIGEM, canto(4)).isLimiteNosAtingido());
        assertFalse(rodar(new BuscaLargura(), sala(3), ORIGEM, canto(3)).isLimiteNosAtingido());
        assertFalse(rodar(new BuscaLargura(), sala(8), ORIGEM, canto(8)).isLimiteNosAtingido());
    }

    @Test
    @DisplayName("DFS e A* resolvem a grade máxima (30x30) sem atingir o teto")
    void dfsEAEstrelaEmGradeMaxima() {
        for (AlgoritmoBusca alg : List.of(new BuscaProfundidade(), new BuscaAEstrela())) {
            ResultadoBusca r = rodar(alg, sala(30), ORIGEM, canto(30));
            assertTrue(r.isEncontrou(), alg.getNomeCurto());
            assertFalse(r.isLimiteNosAtingido(), alg.getNomeCurto());
        }
    }

    @Test
    @DisplayName("Log da BFS: a fila é registrada com no máximo 10 elementos (o restante vira +N)")
    void logComFilaTruncada() {
        ResultadoBusca r = rodar(new BuscaLargura(), sala(8), ORIGEM, canto(8));
        Pattern estado = Pattern.compile("\\(\\d+,\\d+\\)");
        boolean viuTruncamento = false;
        for (String linha : r.getLog()) {
            if (!linha.contains("Fila agora:")) {
                continue;
            }
            Matcher m = estado.matcher(linha);
            int elementos = 0;
            while (m.find()) {
                elementos++;
            }
            assertTrue(elementos <= 10, "fila com " + elementos + " elementos no log: " + linha);
            if (linha.contains("(+")) {
                viuTruncamento = true;
            }
        }
        assertTrue(viuTruncamento, "esperava ver pelo menos uma fila truncada em 8x8");
    }
}
