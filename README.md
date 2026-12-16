<div align="center">

# 📇 Agenda de Contatos

**Aplicação desktop para gerenciamento de contatos com Java, JavaFX e MySQL**

Cadastre, consulte, pesquise, edite e remova contatos em uma interface desktop.

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=flat-square&logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-17-5382a1?style=flat-square)
![MySQL](https://img.shields.io/badge/banco-MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/build-Maven-c71a36?style=flat-square&logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/testes-JUnit%205-25A162?style=flat-square&logo=junit5&logoColor=white)
![Licença](https://img.shields.io/badge/licen%C3%A7a-MIT-green?style=flat-square)

[Sobre](#-sobre-o-projeto) •
[Funcionalidades](#-funcionalidades) •
[Tecnologias](#-tecnologias) •
[Executar](#-como-executar) •
[Testes](#-testes) •
[Estrutura](#-estrutura-do-projeto) •
[Licença](#-licença)

</div>

---

## 📖 Sobre o projeto

A **Agenda de Contatos** é uma aplicação desktop desenvolvida com **Java 17** e **JavaFX** para organizar informações de contatos. A aplicação oferece operações de cadastro, consulta, pesquisa, edição e remoção, mantendo os registros persistidos em um banco de dados **MySQL**.

O projeto utiliza Maven para gerenciamento de dependências e JUnit 5 para os testes automatizados.

## ✨ Funcionalidades

- ➕ Cadastro de contatos com nome, telefone e e-mail.
- 📋 Listagem dos contatos cadastrados.
- 🔎 Pesquisa de contatos pelo nome.
- ✏️ Edição das informações de um contato.
- 🗑️ Remoção de contatos com confirmação.
- 💾 Persistência dos registros no MySQL.

## 🛠️ Tecnologias

| Categoria | Tecnologia |
|---|---|
| Linguagem | Java 17+ |
| Interface | JavaFX 17 |
| Build e dependências | Maven |
| Banco de dados | MySQL |
| Acesso a dados | JDBC |
| Testes | JUnit 5 |

## 🚀 Como executar

### Requisitos

- Java 17 ou superior.
- Maven.
- MySQL Server e cliente MySQL.
- Bash para utilizar o inicializador.

O script `iniciar.sh` oferece instalação assistida das dependências em **Ubuntu/Debian, Fedora, Arch Linux e macOS com Homebrew**. Em outros sistemas, instale os requisitos manualmente.

### Passo a passo

Clone o repositório:

```bash
git clone https://github.com/MuriStack/Agenda-Contatos.git
cd Agenda-Contatos
```

Inicie a aplicação:

```bash
bash iniciar.sh
```

O inicializador verifica as dependências, verifica se o serviço MySQL está ativo, prepara o banco `agenda_contatos` e o usuário `agenda_user`, executa `database/scripts/schema.sql` e inicia a aplicação.

Durante a configuração, informe a senha administrativa do MySQL e defina uma senha para `agenda_user`. A senha do usuário da aplicação é disponibilizada ao Java pela variável de ambiente `DB_SENHA`.

## 🧪 Testes e execução manual

Para executar os testes automatizados:

```bash
mvn test
```

Para iniciar diretamente pelo Maven, com o banco já configurado e `DB_SENHA` definida:

```bash
mvn javafx:run
```

## 📂 Estrutura do projeto

```text
Agenda-Contatos/
├── database/
│   └── scripts/
│       └── schema.sql
├── resources/
│   ├── com/mycompany/agendacontatos/
│   │   ├── estilo.css
│   │   └── primary.fxml
│   └── icons/
├── src/
│   ├── main/java/com/mycompany/agendacontatos/
│   └── test/java/com/mycompany/agendacontatos/
├── .gitignore
├── iniciar.sh
├── LICENSE
├── pom.xml
└── README.md
```

## 📄 Licença

Este projeto está disponível sob a **licença MIT**. Consulte o arquivo [LICENSE](LICENSE) para mais detalhes.

---

<div align="center">

Desenvolvido por [@MuriStack](https://github.com/MuriStack)

</div>
