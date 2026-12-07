# Roteiro de Estudos: Engenharia de Software & Arquitetura (Foco Nível Pleno)

## Contexto e Objetivo do Aluno
- **Perfil:** Desenvolvedor com ~6 meses de experiência profissional atuando em sistemas legados (Java, React, Angular) e domínio prévio de lógica de programação e sintaxe básica.
- **Problema a resolver:** Dependência excessiva de geração de código por IA (*vibe coding*) em projetos grandes por falta de domínio sobre arquitetura de software, hierarquia de pastas e padrões de projeto.
- **Meta:** Atingir maturidade técnica de **Desenvolvedor Pleno**, sendo capaz de ler, navegar, estruturar e manter sistemas completos — tanto **aplicações locais/standalone** (desktop/CLI) quanto **sistemas web distribuídos** (fullstack).
- **Metodologia de Ensino:**
  - Pular tutoriais básicos de sintaxe ("Olá, Mundo").
  - Construir a "dor" arquitetural na unha (sem frameworks) antes de introduzir frameworks que abstraem a solução.
  - Foco constante em **anatomia de projetos**, **organização de diretórios** e **decisões de design**.
  - Aprendizado baseado em mini projetos práticos focados em cenários reais, com revisão rigorosa (*Code Review* nível Tech Lead) e sem prazos fixos.

---

## Pilares Transversais (Aplicados em Todas as Fases)
1. **Anatomia e Hierarquia de Pastas:** Comparação prática entre *Package by Layer* (por camada técnica) e *Package by Feature/Domain* (por módulo de negócio), entendendo como projetos corporativos escalam.
2. **Leitura e Navegação de Código Legado:** Técnicas para rastrear fluxos de ponta a ponta (da interface até o banco de dados) em codebases complexas.
3. **Mentalidade de Produção:** Testes automatizados, tratamento estruturado de erros, isolamento de dependências externas e contratos claros entre camadas.

---

## Fase 1: Engenharia de Software & Arquitetura Standalone (Java Puro)
**Objetivo:** Construir aplicações locais completas (CLI organizada ou interface gráfica desktop) sem frameworks web, dominando o núcleo da engenharia de software e o fluxo da memória até o banco de dados.

- **Anatomia de Projetos Java:** Estruturação de pacotes (*Package by Layer* vs. *Package by Feature*), gerenciamento de dependências e separação de responsabilidades.
- **POO Avançada e Design:**
  - Herança, Polimorfismo aplicado (substituindo condicionais complexas por padrões como *Strategy* e *State*) e Composição sobre Herança.
  - **Princípios SOLID:** Ênfase em SRP (Responsabilidade Única), OCP (Aberto/Fechado) e DIP (Inversão de Dependência).
  - **Padrões GRASP:** *Information Expert*, *Creator*, *Controller* (coordenando ações da interface local), *Low Coupling* e *High Cohesion*.
- **Evolução de Camadas:**
  - Refatoração prática de **2 Camadas** (Interface + Banco) para **3 Camadas** (Apresentação, Negócio/Domínio, Persistência) e **N-Camadas** (Domínio, Aplicação, Infraestrutura e Apresentação Local).
- **Persistência na Unha (Sem ORM):**
  - **DAO (Data Access Object):** Implementação manual com JDBC/SQL puro focado em tabelas individuais.
  - **Repository Pattern (Visão DDD):** Implementação de interfaces no domínio e classes na infraestrutura que orquestram DAOs ou queries complexas para montar **Agregados** completos com métodos orientados ao negócio (diferenciando claramente do `JpaRepository`).
  - **DTOs e Mappers:** Uso de `records` imutáveis para trafegar dados entre camadas sem expor entidades de domínio.
- **Integrações e Qualidade:**
  - Consumo de APIs externas via `java.net.http.HttpClient`, desserialização JSON e isolamento via *Adapter* / *Anti-Corruption Layer*.
  - **Testes Unitários (JUnit 5 + Mockito):** Testando regras de negócio e serviços isolando o banco de dados por meio de mocks das interfaces de Repository.

---

## Fase 2: Sistemas Corporativos, Web & Distribuídos (Java + Spring Ecosystem)
**Objetivo:** Transicionar o núcleo arquitetural da Fase 1 para o ecossistema Web de mercado, compreendendo como o framework automatiza a infraestrutura sem comprometer a arquitetura.

- **Anatomia de um Projeto Spring Corporativo:** Rastreamento completo do ciclo de vida de uma requisição (`Filter` -> `Interceptor` -> `Controller` -> `Service` -> `Repository` -> `Entity`).
- **IoC e Injeção de Dependência (DI):** Como o container gerencia interfaces, beans e implementações em tempo de execução.
- **Arquitetura MVC Web e APIs REST Profissionais:**
  - Roteamento, verbos HTTP, códigos de status semânticos, paginação e filtros.
  - DTOs de Request/Response com `Bean Validation` e tratamento global de exceções (`@RestControllerAdvice` / RFC 7807).
- **Spring Data JPA em Escala:**
  - Diferença entre usar `JpaRepository` como mero DAO vs. manter a semântica de Repository de domínio.
  - Controle de transações (`@Transactional`), queries customizadas (JPQL/Criteria) e prevenção do problema *N+1*.
- **Introdução a Microsserviços:**
  - Critérios para decomposição de um monólito.
  - Comunicação síncrona (REST / `RestClient` / `OpenFeign`) vs. comunicação assíncrona orientada a eventos (mensageria com RabbitMQ ou Kafka).

---

## Fase 3: Paradigma Dinâmico & Produtividade (Ruby Puro -> Ruby on Rails)
**Objetivo:** Dominar um segundo ecossistema backend para tornar os conceitos arquiteturais universais, contrastando tipagem estática (Java) com tipagem dinâmica (Ruby) nos cenários local e web.

- **Parte A — Ruby Puro (Aplicação Local / Standalone):**
  - Organização de projetos Ruby sem framework (`lib/`, `bin/`, `spec/`).
  - Paradigma Ruby: *Duck typing*, blocos/iteradores (`map`, `select`, `reduce`) e *mixins* (`Modules`).
  - Implementação manual de arquitetura em camadas e persistência local (SQLite) aplicando DAO/Repository.
- **Parte B — Ruby on Rails (Aplicação Web MVC):**
  - Filosofia *Convention over Configuration* e anatomia padrão das pastas do Rails.
  - **Active Record vs. Data Mapper:** Análise crítica entre o padrão do Rails (dados e persistência na mesma classe) e a separação de camadas do Java.
  - **Arquitetura Rails Nível Pleno:** Como organizar aplicações grandes evitando *Fat Models* e *Fat Controllers* através de **Service Objects**, **Query Objects** e **Form Objects**.

---

## Fase 4: Engenharia de Frontend & Arquitetura SPA (TypeScript, React & Angular)
**Objetivo:** Desmistificar a estrutura de pastas de projetos frontend modernos e aplicar padrões de engenharia de software no cliente web.

- **TypeScript para Arquitetura:**
  - Tipagem estrutural, `interface` vs. `type`, *Union Types*, *Type Guards*, *Generics* e *Utility Types* (`Pick`, `Omit`, `Partial`, `Record`).
- **Anatomia de Projetos Frontend Reais:**
  - Compreensão do papel dos arquivos de configuração/build (`package.json`, `tsconfig.json`, bundlers) e organização de `src/`.
  - Estruturação escalável: organização por tipo técnico vs. modularização por domínio (*Feature-Sliced* / *Features*).
- **Padrões de Componentes e Estado:**
  - Separação entre **Componentes de Apresentação** (*Dumb/UI*) e **Componentes Inteligentes** (*Smart/Containers*).
  - Gerenciamento de estado local, estado global e estado assíncrono (cache de servidor).
- **Camadas e Equivalências Arquiteturais (React & Angular):**
  - **Contratos (`types/` / `models/`):** Interfaces TypeScript espelhando os DTOs do backend.
  - **Comunicação (`services/` / `api/`):** Isolamento de chamadas HTTP (`fetch`/`axios` no React, `HttpClient` + `Interceptors` no Angular) fora dos componentes visuais.
  - **Lógica Reutilizável:** Encapsulamento de regras de estado e efeitos colaterais em **Custom Hooks** (React) e **Services / Signals / RxJS** (Angular).