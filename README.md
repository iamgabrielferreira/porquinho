# 🐷 Porquinho de Economia

Projeto de estudo em Java, criado após concluir o curso de Java para iniciantes do **Gustavo Guanabara** (Curso em Vídeo).

A ideia é simples: um sistema de controle financeiro via terminal que **cresce junto com meu aprendizado**. Cada nova etapa introduz novos conceitos de Java, aplicados na prática por meio da evolução do projeto.

> Este repositório também serve como diário técnico da minha evolução como desenvolvedor. Cada commit representa um passo aprendido na prática.

---

## 🚀 Status atual

**Em desenvolvimento — POO, tratamento de exceções, organização em pacotes e início dos testes automatizados.**

| Funcionalidade | Status |
|---|---|
| Menu principal | ✅ |
| Cadastro de usuário | ✅ |
| Alimentar Porquinho | ✅ |
| Cadastro de gastos | ✅ |
| Listagem de movimentações | ✅ |
| Exclusão de movimentações | ✅ |
| Extrato financeiro | ✅ |
| Resumo financeiro | ✅ |
| Categorias de movimentações | ✅ |
| Validação de entradas | ✅ |
| Tratamento de exceções | ✅ |
| Valores monetários com BigDecimal | ✅ |
| Organização em pacotes | ✅ |
| Projeto estruturado com Maven | ✅ |
| Testes automatizados com JUnit 5 | ⏳ |
| Persistência com JDBC | ⏳ |

---

## 🗺️ Roadmap de evolução

```text
v0.1  Java básico + Collections       → primeiros menus e funcionalidades ✅
v0.2  Organização e validações        → métodos e refatoração do código ✅
v0.3  Programação Orientada a Objetos → classes, objetos, encapsulamento e herança ✅
v0.4  Exceções e regras de negócio    → tratamento de erros e validações ✅
v0.5  Banco de dados                  → estrutura SQL com PostgreSQL ✅
v0.6  JDBC                            → conexão entre Java e banco de dados
v0.7  DAO                             → separação das responsabilidades de acesso a dados
v0.8  JUnit e Maven                   → testes automatizados e build com Maven ⏳
v1.0  Spring Boot + API REST          → evolução para uma aplicação backend
```

---

## 🧠 Conceitos aplicados

### Java e lógica de programação
- Variáveis, tipos de dados e estruturas condicionais.
- Estruturas de repetição (`while`, `do-while`, `for`).
- `switch` para controle de menu.
- Métodos, parâmetros e retorno de valores.
- Collections (`ArrayList`) e generics.
- Enums para representar categorias.

### Programação Orientada a Objetos
- Classes, objetos e construtores.
- Encapsulamento e controle de acesso.
- Herança e classes abstratas.
- Polimorfismo.
- Sobrescrita de métodos.
- Separação de responsabilidades.
- Cópias defensivas de coleções.

### Tratamento e validação
- Exceções com `try/catch`.
- Validação de entradas do usuário.
- Tratamento de valores monetários com `BigDecimal`.
- Formatação de valores e datas.
- Regras de negócio para as movimentações financeiras.

### Organização do projeto
- Pacotes Java (`modelo`, `telas` e `utilitarios`).
- Separação entre modelo, interação com o usuário e funcionalidades auxiliares.
- Projeto Maven (`pom.xml` e estrutura `src/main` e `src/test`).
- Controle de versão com Git e GitHub.

---

## 🛠️ Tecnologias e ferramentas

- **Java (JDK 26)** — linguagem principal.
- **Maven** — gerenciamento de dependências e build do projeto.
- **JUnit 5** — testes automatizados.
- **PostgreSQL** — estrutura e scripts do banco de dados.
- **Git e GitHub** — versionamento e organização do projeto.
- **IntelliJ IDEA** — ambiente de desenvolvimento.

---

## ▶️ Como executar

É necessário ter o **JDK** e o **Maven** instalados.

No PowerShell, abra o terminal na raiz do repositório e execute:

```powershell
mvn compile

java -cp target/classes telas.Menu
```

O comando `mvn compile` compila os arquivos Java e coloca as classes compiladas na pasta `target/classes`. O segundo comando executa o programa a partir do menu principal.

Para rodar os testes automatizados:

```powershell
mvn test
```

---

## 📁 Estrutura do projeto

```text
PorquinhoFinanceiro/
├── src/
│   ├── main/java/
│   │   ├── modelo/
│   │   ├── telas/
│   │   └── utilitarios/
│   └── test/java/
│
├── database/
│   ├── PostgreSQL/
│   │   ├── schema/
│   │   └── seeds/
│   └── README.md
│
├── pom.xml
└── README.md
```

### Organização dos pacotes

- **modelo:** entidades, categorias e regras relacionadas aos dados financeiros.
- **telas:** interação com o usuário, menus, cadastros, consultas e exclusões.
- **utilitarios:** funcionalidades auxiliares, como leitura, validação e formatação de dados.

---

## 💡 Sobre o projeto

O Porquinho não busca ser perfeito ou "enterprise". Ele representa meu processo de aprendizado e evolução como desenvolvedor Java.

Cada funcionalidade é uma oportunidade de aplicar conceitos novos, revisar decisões anteriores e melhorar a qualidade do código.

O objetivo é construir uma base sólida em Java e evoluir gradualmente para desenvolvimento backend, chegando a JDBC, testes automatizados e Spring Boot.

Feedbacks e sugestões são sempre bem-vindos! 🐷

---

## 📬 Contato

Acompanhe minha evolução também pelo [LinkedIn](https://www.linkedin.com/in/gabrielferreiradias-ti/) — compartilho por lá as atualizações e aprendizados durante minha jornada como desenvolvedor.