# Tetris

Implementação do jogo clássico de Tetris em Java/Swing com arquitetura em camadas e padrões de projeto aplicados. A refatoração parte do projeto base de Jan Bodnar, adicionando regras modernas (geração 7-bag, painel de próxima peça, pontuação e níveis progressivos) e uma camada de testes automatizados com JUnit 5.

## Requisitos

- Java 11 ou superior
- Nenhuma dependência externa para executar o jogo
- (Opcional para testes) [JUnit Platform Console Standalone 1.10.1](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar)

## Como compilar e executar

```bash
rm -rf out
mkdir -p out
javac -Xlint:all -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out tetris.App
```

Em ambientes Windows/PowerShell:

```powershell
Remove-Item -Recurse -Force .\out -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force .\out | Out-Null
$files = Get-ChildItem -Recurse -Path .\src -Filter *.java | ForEach-Object FullName
javac -Xlint:all -encoding UTF-8 -d out $files
java -cp "out" tetris.App
```

## Como executar os testes

Baixe o JAR standalone do JUnit (caso ainda não possua):

```bash
curl -L -o lib/junit-platform-console-standalone-1.10.1.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar
```

Execute os testes:

```bash
javac -Xlint:all -encoding UTF-8 -cp "lib/junit-platform-console-standalone-1.10.1.jar" -d out $(find src test -name "*.java")
java -jar lib/junit-platform-console-standalone-1.10.1.jar -cp out --scan-classpath
```

> **Nota:** o ambiente deste repositório não possui acesso externo por padrão. Caso o download do JUnit falhe, transfira o JAR manualmente para a pasta `lib/` antes de rodar os testes.

## Controles

- ← / →: mover peça
- ↓: queda suave (soft drop)
- ↑: rotacionar sentido horário (com wall-kick básico)
- Espaço: queda rápida (hard drop)
- P: pausar/retomar
- R: reiniciar partida

## Arquitetura

```
tetris/
  App.java                  # ponto de entrada e composição da UI
  controller/
    GameEngine.java         # loop do jogo e regras centrais
    InputHandler.java       # captura de teclado
    BoardChangeListener.java, NextPieceListener.java, GameStateListener.java
  model/
    Board.java              # colisões e limpeza de linhas
    Score.java, Level.java  # regras de pontuação e nível (Observer)
    Tetromino.java          # classe base para as peças
    pieces/                 # I, O, T, S, Z, J, L
    GameState.java, TetrominoType.java
  service/
    RandomBagGenerator.java # gerador 7-bag (Factory)
    TetrominoFactory.java   # fábrica de peças
  util/
    Constants.java, MatrixOps.java
  view/
    GamePanel.java          # renderização do tabuleiro
    ScorePanel.java         # painel de pontuação/nível/linhas
    NextPiecePanel.java     # pré-visualização da próxima peça
    ControlPanel.java       # lembrete de controles
```

### Padrões aplicados

- **Factory**: `TetrominoFactory` usa `RandomBagGenerator` para produzir peças com baralho embaralhado (7-bag).
- **Observer**: `Score` e `Level` notificam painéis (`ScorePanel`, `NextPiecePanel`) via listeners, evitando polling.
- **State**: `GameState` governa comportamento da engine (entrada, pausa e game over).

## Regras de jogo

### Pontuação (por linhas limpas simultaneamente)

| Linhas | Pontos base | Fórmula |
| ------ | ----------- | ------- |
| 1      | 40          | `40 × nível` |
| 2      | 100         | `100 × nível` |
| 3      | 300         | `300 × nível` |
| 4      | 1200        | `1200 × nível` |

### Progressão de nível

- Sobe 1 nível a cada 10 linhas acumuladas (mínimo nível 1).
- Velocidade de queda automática:
  - Níveis 1–3: 1000 ms
  - Níveis 4–6: 700 ms
  - Nível 7+: 400 ms

## Checklist de requisitos

| Requisito | Status |
| --------- | ------ |
| Tabuleiro 10×20 renderizado em Swing | ✓ |
| Geração 7-bag com painel de próxima peça | ✓ |
| Movimentação, rotação (wall-kick) e colisões corretas | ✓ |
| Limpeza de 1–4 linhas com pontuação 40/100/300/1200 × nível | ✓ |
| Progressão de nível a cada 10 linhas e aceleração da queda | ✓ |
| Painel exibe Score / Level / Lines em tempo real | ✓ |
| Pause (P) e Restart (R) funcionando | ✓ |
| Código modular com padrões Factory/Observer/State + testes | ✓ |
| README documentado com arquitetura e regras | ✓ |

## Créditos

Baseado no projeto [Java Tetris Game](https://github.com/janbodnar/Java-Tetris-Game) de Jan Bodnar.
