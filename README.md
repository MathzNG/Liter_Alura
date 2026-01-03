📚 Liter_Alura

Aplicação desenvolvida em Java com Spring Boot que consome uma API pública de livros, armazena os dados em um banco de dados PostgreSQL e permite realizar consultas via console, como busca de livros e autores.


Projeto desenvolvido com fins educacionais, focado no aprendizado de:

Spring Boot

Spring Data JPA

Hibernate

Integração com API externa

Persistência em banco de dados

--

🚀 Tecnologias Utilizadas

☕ Java

🌱 Spring Boot

🗄 Spring Data JPA (Hibernate)

🐘 PostgreSQL

📦 Maven

🌐 Consumo de API externa de livros

--

📦 Funcionalidades

Buscar livros por título através de uma API externa

Salvar livros e autores no banco de dados

Listar livros cadastrados

Listar autores cadastrados

Buscar autores vivos em um determinado ano

Relacionamento entre Livro e Autor usando JPA

--

🛠 Pré-requisitos

Antes de rodar o projeto, você precisa ter instalado:

Java (JDK 17 ou superior)

Maven

PostgreSQL

IDE de sua preferência (IntelliJ, Eclipse, VS Code) recomendado: IntelliJ

--

### ⚙️ Configuração do Banco de Dados

A configuração do banco de dados utiliza variáveis de ambiente para evitar expor dados sensíveis no código.

- `DB_HOST` → endereço do servidor do banco de dados (ex: `localhost:5432`)
- `DB_NAME` → nome do banco de dados
- `DB_USER` → usuário do banco de dados
- `DB_PASSWORD` → senha do banco de dados

--

▶️ Como Executar

1. Configure as variáveis de ambiente do banco de dados
2. Execute a aplicação de uma das formas abaixo:

- Via Maven:
  mvn spring-boot:run

- Ou executando o método `main` da classe `LiterAluraApplication` pela IDE
3. A aplicação será executada via console


