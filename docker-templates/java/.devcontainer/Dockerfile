# Ambiente de desenvolvimento Java: JDK 25 (LTS) + Maven 3.9
FROM maven:3.9-eclipse-temurin-25

# Ferramentas que o VS Code / você vão usar dentro do container
RUN apt-get update \
    && apt-get install -y --no-install-recommends git sudo \
    && rm -rf /var/lib/apt/lists/*

# A imagem base já tem o usuário "ubuntu" (UID 1000). Trocamos por "dev".
# O Dev Containers ajusta o UID/GID dele para o do seu usuário no host,
# então os arquivos criados (ex.: target/) ficam com o seu usuário, não root.
RUN userdel -r ubuntu 2>/dev/null || true \
    && groupadd -g 1000 dev \
    && useradd -m -u 1000 -g 1000 -s /bin/bash dev \
    && echo "dev ALL=(ALL) NOPASSWD:ALL" > /etc/sudoers.d/dev \
    && mkdir -p /home/dev/.m2 && chown -R dev:dev /home/dev/.m2

ENV MAVEN_CONFIG=/home/dev/.m2
USER dev
