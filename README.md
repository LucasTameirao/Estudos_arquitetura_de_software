# Estudos de Arquitetura de Software

Monorepo com mini projetos de estudo, organizados por fase.

| Fase | Pasta              | Stack                       |
|------|--------------------|-----------------------------|
| 1    | `fase-1-java/`     | Java puro (sem frameworks)  |
| 2    | `fase-2-spring/`   | Java + Spring Boot          |
| 3    | `fase-3-ruby/`     | Ruby puro → Ruby on Rails   |
| 4    | `fase-4-frontend/` | TypeScript, React, Angular  |

## Ambientes de desenvolvimento (Dev Containers)

Docker é usado só para não instalar nada na máquina: cada mini projeto roda
num **Dev Container** do VS Code, com a IDE funcionando como se fosse local.

Cada stack tem um template em [`docker-templates/`](docker-templates/). Para começar
um mini projeto, copie o template e abra a pasta do projeto no VS Code:

```bash
cp -r docker-templates/java/. fase-1-java/meu-projeto/
code fase-1-java/meu-projeto
# Ctrl+Shift+P → "Dev Containers: Reopen in Container"
```

Pré-requisitos: Docker + extensão **Dev Containers** (`ms-vscode-remote.remote-containers`).

Templates disponíveis:

- [`java`](docker-templates/java/) — JDK 25 (LTS) + Maven
