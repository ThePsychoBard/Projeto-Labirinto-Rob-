# Labirinto do Robô

Ferramenta educacional em Java para simular e comparar algoritmos de busca (BFS, DFS e A*) em labirintos criados pelo próprio usuário. Desenvolvida como parte do Trabalho de Conclusão de Curso (TCC) na Universidade Estadual de Santa Cruz (UESC).

A proposta é levar o estudante da condição de **observador** à de **experimentador**: ele prevê, testa e confronta o comportamento dos algoritmos em cenários que ele mesmo monta.

## Funcionalidades

- Definição do tamanho da grade (N × N)
- Posicionamento de obstáculos, origem e destino
- Algoritmos disponíveis:
  - **BFS** (Busca em Largura): caminho mais curto, com enumeração dos caminhos ótimos (é uma variante do algoritmo tradicional)
  - **DFS** (Busca em Profundidade): encontra um caminho, sem garantia de ser o menor
  - **A\*** com heurística de distância de Manhattan: caminho ótimo guiado pela heurística
- Visualização do caminho encontrado, da árvore de busca e de avisos sobre a execução
- Quadro comparativo entre os algoritmos
- Geração de log passo a passo da execução
- Tela informativa sobre o funcionamento da ferramenta

## Fluxo de uso

1. **Tela inicial:** define o tamanho da grade (ou consulta o informativo).
2. **Tela de configuração:** posiciona obstáculos, origem e destino, escolhe o algoritmo e executa (ou consulta o quadro comparativo).
3. **Tela de resultado:** analisa o caminho, a árvore de busca e os avisos, e gera o log.
4. Retorna à tela inicial para uma nova simulação.

## Tecnologias

| Componente | Tecnologia |
|---|---|
| Linguagem | Java 21 (LTS) |
| Interface gráfica | JavaFX 21 (FXML + CSS) |
| Build e dependências | Apache Maven |
| Testes | JUnit 5 (plugin Surefire) |
| Editor | Visual Studio Code |

Foram adotadas versões LTS pela estabilidade: versões mais recentes do JavaFX apresentaram instabilidades com o Maven e seus plugins.

## Estrutura

```
src/
├── main/java/labirinto/
│   ├── App.java        # ponto de entrada
│   ├── model/          # Sala, Estado, No
│   ├── solver/         # BFS, DFS, A*, heurística e resultado da busca
│   └── view/           # controladores das telas e gerenciador de telas
├── main/resources/     # arquivos FXML e estilo.css
└── test/java/          # testes do pacote solver
```

## Como executar

**Pré-requisitos:** JDK 21 e Maven instalados.

```bash
git clone https://github.com/ThePsychoBard/Projeto-Labirinto-Rob-.git
cd Projeto-Labirinto-Rob-
mvn javafx:run
```

O Maven baixa o JavaFX automaticamente, sem necessidade de configurar o *module-path*.

## Testes

```bash
cd "C:\caminho até ->\labirinto-app"
cd "C:\temp\Labirinto Robo v4\labirinto-app"
mvn test
```

## Autor

**Thiago Souza Oliveira**
[LinkedIn](https://www.linkedin.com/in/thiago-souza-oliveira-b10731449/) · Universidade Estadual de Santa Cruz (UESC)

## Como citar

OLIVEIRA, Thiago Souza. **Labirinto do Robô**: resolva labirintos com algoritmos de busca. [S. l.]: GitHub, 2026. Disponível em: https://github.com/ThePsychoBard/Projeto-Labirinto-Rob-. Acesso em: dd mm. aa.
