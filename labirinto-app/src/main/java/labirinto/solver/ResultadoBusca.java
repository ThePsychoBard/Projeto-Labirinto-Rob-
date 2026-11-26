package labirinto.solver;

import java.util.Collections;
import java.util.List;

import labirinto.model.No;

/**
 * Resultado de uma busca no labirinto.
 * Guarda o caminho principal, todos os caminhos ótimos encontrados,
 * a árvore, estatísticas e o log passo a passo.
 */
public class ResultadoBusca {

    private final boolean encontrou;
    private final List<No> caminho;                 // caminho principal (o primeiro achado)
    private final List<List<No>> caminhosOtimos;    // todos os caminhos ótimos (inclui o principal)
    private final int totalCaminhosOtimos;          // quantos caminhos ótimos foram contados
    private final boolean totalTruncado;            // true = existem MAIS caminhos ótimos além dos contados
    private final No raiz; 
    private final int nosVisitados;
    private final int tamanhoCaminho;
    private final List<String> log;
    private final boolean limiteNosAtingido;  // true = a busca foi interrompida pelo teto de nós


// A (7 parâmetros) — usado pela DFS e pelo A*
public ResultadoBusca(boolean encontrou,
                      List<No> caminho,
                      List<List<No>> caminhosOtimos,
                      int totalCaminhosOtimos,
                      No raiz,
                      int nosVisitados,
                      List<String> log) {
    this(encontrou, caminho, caminhosOtimos, totalCaminhosOtimos, false,
         raiz, nosVisitados, log);
}

// B (8 parâmetros) — usado pela BFS hoje; só repassa para o C
public ResultadoBusca(boolean encontrou,
                      List<No> caminho,
                      List<List<No>> caminhosOtimos,
                      int totalCaminhosOtimos,
                      boolean totalTruncado,
                      No raiz,
                      int nosVisitados,
                      List<String> log) {
    this(encontrou, caminho, caminhosOtimos, totalCaminhosOtimos, totalTruncado,
         raiz, nosVisitados, log, false);
}

 // C (9 parâmetros) — o que guarda os campos
public ResultadoBusca(boolean encontrou,
                      List<No> caminho,
                      List<List<No>> caminhosOtimos,
                      int totalCaminhosOtimos,
                      boolean totalTruncado,
                      No raiz,
                      int nosVisitados,
                      List<String> log,
                      boolean limiteNosAtingido) {
    this.limiteNosAtingido = limiteNosAtingido;
    this.encontrou = encontrou;
    this.caminho = caminho == null ? Collections.emptyList() : List.copyOf(caminho);
    this.caminhosOtimos = caminhosOtimos == null
        ? Collections.emptyList()
        : List.copyOf(caminhosOtimos);
    this.totalCaminhosOtimos = totalCaminhosOtimos;
    this.totalTruncado = totalTruncado;
    this.raiz = raiz;
    this.nosVisitados = nosVisitados;
    this.tamanhoCaminho = this.caminho.isEmpty() ? 0 : this.caminho.size() - 1;
    this.log = log == null ? Collections.emptyList() : List.copyOf(log);
}

    public boolean isEncontrou() { return encontrou; }
    public List<No> getCaminho() { return caminho; }
    public boolean isTotalTruncado() { return totalTruncado; }
    public boolean isLimiteNosAtingido() { return limiteNosAtingido; }
    public List<List<No>> getCaminhosOtimos() { return caminhosOtimos; }
    public int getTotalCaminhosOtimos() { return totalCaminhosOtimos; }
    public No getRaiz() { return raiz; }
    public int getNosVisitados() { return nosVisitados; }
    public int getTamanhoCaminho() { return tamanhoCaminho; }
    public List<String> getLog() { return log; }
}