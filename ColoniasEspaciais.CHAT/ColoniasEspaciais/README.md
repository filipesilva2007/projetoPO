# Colónias Espaciais – Projeto de Grupo 2026/2027 (Programação com Objetos)

Gestão de colónias humanas em diferentes planetas: habitantes, gestores, missões de
exploração e descobertas. Aplicação Java em modo texto, com persistência em ficheiro.

## Como compilar e executar (só `javac`, Java 8+)

Linux/macOS:

    ./compilar.sh      # javac -d out ...
    ./executar.sh      # arranca o programa
    ./testar.sh        # corre os testes automáticos do back-end

Windows: `compilar.bat`, `executar.bat`, `testar.bat`.

Comandos manuais equivalentes:

    javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -cp out ui.Main [ficheiro-de-dados]
    java -cp out teste.TestesSistema

Os dados ficam em `dados/sistema.dat` (ou no caminho passado como argumento).

**Primeira utilização:** existe uma conta de administrador criada automaticamente:
`admin@colonias.pt` / `admin123` (o aviso desaparece quando a password for alterada).
Fluxo sugerido: administrador cria colónia → habitantes e gestor → gestor cria a missão,
adiciona participantes, inicia-a, regista descobertas e conclui-a.

## Arquitetura

    src/negocio/   back-end (regras de negócio, estado e persistência)
    src/ui/        front-end (interface em modo texto)
    src/teste/     testes automáticos do back-end

O pacote do front-end chama-se `ui` porque `interface` é palavra reservada em Java.
O pacote `negocio` não depende de `ui`, e `ui` só fala com `SistemaColonias`.

| Conceito de POO | Onde |
|---|---|
| Herança / abstração | `Utilizador` (abstrata) → `Administrador`, `GestorColonia`, `Habitante` (abstrata) → `Cientista`, `Engenheiro`, `Explorador` |
| Polimorfismo | `getTipo()`, `getCaracteristicaEspecifica()`, `getPerfil()`; menus por perfil via `Menu` |
| Encapsulamento | atributos privados; operações que alteram estado são de visibilidade de pacote e só o `SistemaColonias` as chama; listas devolvidas só de leitura |
| Template Method | `Menu.executar()` define o ciclo; cada menu define opções e tratamento |
| Fábrica | `TipoHabitante.criar(...)`: a interface não conhece as subclasses |
| Fachada | `SistemaColonias` |
| Excecões próprias | `NegocioException` e subclasses (dados inválidos, duplicado, não encontrado, operação inválida, autenticação, persistência) |

## Regras e decisões de modelação

- IDs automáticos por tipo (habitante, gestor, administrador, colónia, missão, descoberta), guardados
  com o estado: continuam a sequência após reiniciar e não há "buracos" quando uma criação falha.
- Unicidade: email único em todo o sistema; nome de colónia único; designação de missão única por colónia;
  não se regista a mesma descoberta duas vezes.
- Cada gestor pertence a uma colónia e só gere missões dessa colónia; os participantes têm de ser
  habitantes dessa colónia. Só o gestor responsável altera uma missão.
- Ciclo de vida: Planeada → Em curso (exige equipa) → Concluída. Descobertas só em missões em curso,
  por membros da equipa, com data não futura. Missões concluídas ficam fechadas.
- Estatísticas calculadas: *missões realizadas* = missões concluídas em que o habitante participou
  (mostra-se também em curso/planeadas/total); *descobertas* = registadas em seu nome;
  *missões supervisionadas* do gestor = todas as suas (e quantas ativas); *missões concluídas* da colónia.
- Remoções protegidas: habitante só sem missões ativas; gestor só sem missões ativas; colónia só vazia.
- Passwords guardadas com hash SHA-256 + salt. Não são ocultadas ao escrever (leitura simples em consola).
- Persistência por serialização, gravada após cada operação e à saída, com ficheiro temporário
  (nunca se perde o ficheiro anterior se a escrita falhar). Se o ficheiro estiver danificado,
  o programa propõe arquivá-lo e começar de novo.
- Fim de entrada (Ctrl+D) é tratado: os dados são gravados e o programa termina.
