# Contexto do projeto

Monorepo de **estudos de arquitetura de software**, com vários mini projetos organizados por fase.
O aluno tem cerca de 6 meses de experiência (Java, React, Angular legados). O método é construir
a "dor" arquitetural na unha antes de usar frameworks. Resumo das fases:

| Fase | Pasta              | Stack                                                    |
|------|--------------------|----------------------------------------------------------|
| 1    | `fase-1-java/`     | Java puro (POO, SOLID, DAO/Repository com JDBC, JUnit 5 + Mockito, HttpClient) |
| 2    | `fase-2-spring/`   | Spring Boot (REST, Spring Data JPA, microsserviços, RabbitMQ/Kafka) |
| 3    | `fase-3-ruby/`     | Ruby puro (SQLite) → Ruby on Rails                       |
| 4    | `fase-4-frontend/` | TypeScript, React, Angular                               |

O objetivo é **aprender arquitetura**, não Docker. Docker existe só para não instalar nada
na máquina do usuário. Os templates devem ser simples e fáceis de ler.

# Templates de ambiente (Dev Containers)

Cada stack tem um template em `docker-templates/<stack>/`. O usuário copia o template para a
pasta de um mini projeto e abre essa pasta no VS Code com **Dev Containers: Reopen in Container**:

```bash
cp -r docker-templates/<stack>/. fase-N-xxx/meu-projeto/
code fase-N-xxx/meu-projeto
```

Template de referência, já pronto e testado: [docker-templates/java/](docker-templates/java/).
**Copie a estrutura e as convenções dele** ao criar um template novo.

## Estrutura obrigatória de um template

```
docker-templates/<stack>/
├── .devcontainer/
│   ├── Dockerfile           # imagem de desenvolvimento
│   ├── devcontainer.json    # extensões do VS Code, usuário, volumes de cache
│   └── compose.yaml         # SÓ se houver serviços extras (banco, broker)
├── .gitignore               # artefatos de build da stack
└── README.md                # como usar, em português
```

## Convenções (ver o template java como exemplo)

- **Usuário não-root `dev`**: o Dockerfile cria `dev` com UID/GID 1000 e sudo sem senha. O
  `devcontainer.json` usa `"remoteUser": "dev"` e `"updateRemoteUserUID": true`.
  - O UID do host é **1001**. O Dev Containers ajusta o `dev` para esse UID automaticamente,
    então **não** use build args de UID nem peça para o usuário exportar variáveis.
  - Imagens oficiais baseadas em Ubuntu 24.04 (eclipse-temurin, maven etc.) já têm o usuário
    `ubuntu` com UID 1000: remova-o com `userdel -r ubuntu` antes de criar o `dev`. Imagens
    Debian (ruby, node) podem ter outro usuário com UID 1000 (a `node` tem o usuário `node`):
    trate do mesmo jeito.
- **Imagem base oficial** da linguagem, com a **versão estável/LTS mais recente**. Confirme a
  versão no momento de criar o template, não confie em versões de memória.
- Instale sempre `git` e `sudo`.
- **Cache de dependências em volume nomeado e compartilhado** entre todos os projetos da stack,
  com prefixo `estudos-`. Exemplo do java:
  `"source=estudos-maven-cache,target=/home/dev/.m2,type=volume"`. Crie o diretório-alvo no
  Dockerfile com dono `dev`, para o volume nascer com a permissão certa.
- **Extensões do VS Code** da stack em `customizations.vscode.extensions`.
- **Serviços extras** (Postgres, RabbitMQ, Kafka): use `"dockerComposeFile"` no
  `devcontainer.json`, com um serviço `app` (o ambiente de dev) mais os serviços necessários.
  Volumes de dados com prefixo `estudos-`.
- Comentários e READMEs em **português**, curtos e didáticos.
- Ao terminar, adicione o template à lista "Templates disponíveis" do [README.md](README.md).

## Dependências por fase

Use isto quando o usuário pedir "crie o template da fase N".

### Fase 1: `java` (já existe)
- `maven:3.9-eclipse-temurin-25` (JDK 25 LTS + Maven), extensão `vscjava.vscode-java-pack`.
- Para JDBC, o usuário pode pedir um banco depois. Nesse caso, crie uma variante
  `java-postgres` com compose (Postgres oficial) em vez de mudar o template `java`.

### Fase 2: `spring`
- A mesma base Java do template `java` (JDK 25 LTS + Maven). O Spring Boot vem pelo Maven,
  não precisa instalar nada. Gere projetos pelo Spring Initializr (start.spring.io), com a
  versão estável mais recente do Spring Boot.
- Extensões: `vscjava.vscode-java-pack` e `vmware.vscode-boot-dev-pack`.
- Serviços via compose: **PostgreSQL** (JPA), mais **RabbitMQ** (imagem `rabbitmq:*-management`)
  e/ou **Kafka** (modo KRaft, sem Zookeeper) para a parte de mensageria. Se ficar pesado, faça
  variantes (`spring`, `spring-postgres`, `spring-mensageria`) ou use `profiles` no compose.
- Encaminhe as portas (`forwardPorts`): 8080 (app), 5432, 15672 (painel do RabbitMQ).
- Cache Maven: reaproveite o mesmo volume `estudos-maven-cache`.

### Fase 3: `ruby` e `rails`
- `ruby`: imagem oficial `ruby:<estável>` (Debian), com `build-essential`, `libsqlite3-dev`,
  `sqlite3` e `libyaml-dev`. Cache de gems em volume (`estudos-gems-cache`, apontando
  `BUNDLE_PATH`/`GEM_HOME` para um diretório do `dev`). Extensão `shopify.ruby-lsp`.
  Estrutura dos projetos: `lib/`, `bin/`, `spec/` com RSpec.
- `rails`: a mesma base e a gem `rails` na versão estável mais recente. Banco SQLite (o padrão
  do Rails, sem serviço extra). `forwardPorts`: 3000. O Rails moderno usa importmap e não
  precisa de Node. Só inclua Node se o usuário pedir um bundler JS.

### Fase 4: `node` (TypeScript/React) e `angular`
- `node`: imagem oficial `node:<LTS>` (Debian). Remova ou reaproveite o usuário `node`
  (UID 1000). Cache npm em volume (`estudos-npm-cache` → `/home/dev/.npm`). Extensões:
  `dbaeumer.vscode-eslint` e `esbenp.prettier-vscode`. Projetos React com Vite.
  `forwardPorts`: 5173.
- `angular`: a mesma base, com `@angular/cli` instalado globalmente na imagem. Extensão
  `angular.ng-template`. `forwardPorts`: 4200. O `ng serve` precisa de `--host 0.0.0.0`.
- O Vite precisa de `--host` para ser acessível de fora do container.

## Como testar um template

1. Copie o template para um diretório descartável no scratchpad (nunca dentro do repo).
2. `docker build -t teste .devcontainer` e `docker run --rm -v "$PWD":/w -w /w teste bash -c '...'`
   para checar as versões, o usuário `dev`, git, sudo e uma compilação ou execução mínima.
3. O sandbox do Claude bloqueia a rede **dentro** dos containers (por exemplo, o Maven baixando
   dependências). O `docker build`/`pull` funciona porque quem baixa é o daemon. Se precisar de
   rede no container, peça permissão ao usuário.
4. Rodar `npx @devcontainers/cli` foi negado pelo controle de permissões. Não insista: valide
   com docker build/run e peça ao usuário para testar o "Reopen in Container".
5. Apague o diretório e as imagens de teste no final.

# Regras gerais

- Não faça commit sem o usuário pedir.
- O usuário está aprendendo: explique as decisões de forma curta e em português.
