# Template Dev Container — Java

JDK **25 (LTS)** + **Maven 3.9**, rodando num Dev Container do VS Code:
você coda com autocomplete, debug e testes da IDE, mas nada é instalado na máquina.

## Como usar num mini projeto novo

```bash
# 1. copie o template para a pasta do projeto (o "/." copia a .devcontainer/ oculta)
mkdir -p fase-1-java/meu-projeto
cp -r docker-templates/java/. fase-1-java/meu-projeto/

# 2. abra A PASTA DO PROJETO no VS Code (não a raiz do repositório)
code fase-1-java/meu-projeto
```

3. No VS Code: `Ctrl+Shift+P` → **Dev Containers: Reopen in Container**.

Na primeira vez a imagem é construída (demora um pouco). Depois disso, o terminal
do VS Code já está dentro do container, em `/workspaces/meu-projeto`:

```bash
# Java puro
javac -d out src/main/java/app/Main.java
java -cp out app.Main

# Maven
mvn compile
mvn test
```

Os botões Run / Debug / Testes do Extension Pack for Java também funcionam.

## O que tem aqui

| Arquivo                           | Função                                                       |
|-----------------------------------|--------------------------------------------------------------|
| `.devcontainer/Dockerfile`        | Imagem com JDK + Maven + git e o usuário `dev`               |
| `.devcontainer/devcontainer.json` | Configuração do VS Code: extensões, usuário, cache do Maven  |
| `.gitignore`                      | Ignora `target/`, `*.class`, `out/`                          |

- O volume `estudos-maven-cache` é compartilhado: uma dependência baixada num projeto já fica disponível nos outros.
- O UID do usuário `dev` é ajustado automaticamente para o seu, então os arquivos gerados ficam com você, não com root.
- Mudou algo na `.devcontainer/`? `Ctrl+Shift+P` → **Dev Containers: Rebuild Container**.
