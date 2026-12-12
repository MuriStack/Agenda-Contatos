<p align="left">
  <img src="resources/icons/contatos.svg" width="48" height="48" alt="Ícone da Agenda de Contatos">
</p>

# Agenda de Contatos

Aplicação desktop para cadastrar, consultar, editar e remover contatos, desenvolvida com Java 17, JavaFX, Maven e MySQL.

## Funcionalidades

- Cadastro de contatos com nome, telefone e e-mail.
- Listagem e pesquisa pelo nome.
- Edição dos dados cadastrados.
- Remoção com confirmação.
- Persistência dos registros no MySQL.

## Tecnologias

- Java 17+
- JavaFX 17
- Maven
- MySQL
- JDBC
- JUnit 5

## Requisitos

- Java 17 ou superior.
- Maven.
- MySQL Server e cliente MySQL.
- Bash para utilizar o inicializador.

O script iniciar.sh oferece instalação assistida das dependências em Ubuntu/Debian, Fedora, Arch Linux e macOS com Homebrew. Em outros sistemas, instale os requisitos manualmente.

## Como executar

Clone o repositório:

    git clone https://github.com/MuriStack/Agenda-Contatos.git
    cd Agenda-Contatos

Inicie a aplicação:

    bash iniciar.sh

O inicializador verifica as dependências, verifica se o serviço MySQL está ativo, prepara o banco agenda_contatos e o usuário agenda_user, executa database/scripts/schema.sql e inicia a aplicação.

Durante a configuração, informe a senha administrativa do MySQL e defina uma senha para agenda_user. A senha do usuário da aplicação é disponibilizada ao Java pela variável de ambiente DB_SENHA.

Para executar os testes automatizados:

    mvn test

Para iniciar diretamente pelo Maven, com o banco já configurado e DB_SENHA definida:

    mvn javafx:run

## Estrutura

    Agenda-Contatos/
    ├── database/
    │   └── scripts/
    │       └── schema.sql
    ├── resources/
    │   ├── com/mycompany/agendacontatos/
    │   │   ├── images/
    │   │   ├── estilo.css
    │   │   └── primary.fxml
    │   ├── icons/
    │   └── images/
    ├── src/
    │   ├── main/java/com/mycompany/agendacontatos/
    │   └── test/java/com/mycompany/agendacontatos/
    ├── .gitignore
    ├── iniciar.sh
    ├── LICENSE
    ├── pom.xml
    └── README.md

## Licença

Este projeto está sob a licença MIT. Consulte o arquivo LICENSE.
