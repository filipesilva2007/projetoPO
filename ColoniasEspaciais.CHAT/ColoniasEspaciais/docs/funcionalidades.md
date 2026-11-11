# Tabela de funcionalidades (para o relatório)

| Perfil | Funcionalidade | Estado | Classe / menu |
|---|---|---|---|
| Habitante | Autenticar-se | Implementada | `Aplicacao`, `SistemaColonias.autenticar` |
| Habitante | Ver dados pessoais | Implementada | `MenuHabitante` opção 1 |
| Habitante | Editar dados pessoais (nome, email, profissão, password) | Implementada | `MenuHabitante` opções 2 e 3 |
| Habitante | Ver missões em que participa | Implementada | `MenuHabitante` opção 4 |
| Habitante | Estatísticas pessoais (automáticas) | Implementada | `MenuHabitante` opção 5, `Habitante.getNumero...` |
| Gestor | Autenticar-se | Implementada | `Aplicacao` |
| Gestor | Criar missões | Implementada | `MenuGestor` opção 3 |
| Gestor | Adicionar/remover participantes | Implementada | `MenuGestor` opções 4 e 5 |
| Gestor | Gerir missões (iniciar, concluir, remover planeadas) | Implementada | `MenuGestor` opções 6 e 8 |
| Gestor | Registar descobertas | Implementada | `MenuGestor` opção 7 |
| Gestor | Acompanhar progresso e estado das missões | Implementada | `MenuGestor` opções 1 e 2 |
| Administrador | Autenticar-se | Implementada | `Aplicacao` |
| Administrador | Adicionar/remover habitantes | Implementada | `MenuAdministrador` opções 5–7 |
| Administrador | Adicionar/remover gestores | Implementada | `MenuAdministrador` opções 8–10 |
| Administrador | Criar e gerir colónias (criar, editar, remover) | Implementada | `MenuAdministrador` opções 1–4 |
| Administrador | Monitorizar estatísticas e progresso das missões | Implementada | `MenuAdministrador` opções 11 e 12 |
| Requisito | Back-end e front-end em pacotes distintos | Implementada | `negocio` / `ui` |
| Requisito | Persistência em ficheiro | Implementada | `Persistencia` |
| Requisito | Robustez (validações, sem duplicados) | Implementada | `Validacao`, `SistemaColonias` |
| Extra | Testes automáticos do back-end | Implementada | `teste.TestesSistema` |

(Ajustem a coluna "Estado" se alterarem o código.)
