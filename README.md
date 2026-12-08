# 📒 Agenda de Contatos

Projeto didático desenvolvido em **Java** na disciplina de **Programação Orientada a Objetos (POO)**.

O projeto é desenvolvido de forma incremental, com cada versão introduzindo novos conceitos, estruturas e funcionalidades.

**Versão atual: V10.0.0 — JDBC e MySQL**

## 🎯 Objetivo

Desenvolver uma Agenda de Contatos em Java, acompanhando a evolução das estruturas de armazenamento, da organização do código, da persistência de dados e das funcionalidades do sistema.

## 📈 Evolução do projeto

| Versão | Estrutura | Principais conceitos |
|---|---|---|
| **V.0.0.0** | Variáveis simples | `String`, `Scanner`, `if-else`, `switch`, `while` |
| **V.0.1.0** | Arrays | Vetores, índices, `for` e capacidade fixa |
| **V.0.2.0** | `List` + `ArrayList` | Coleções, tamanho dinâmico, `add()`, `get()`, `remove()`, `size()` |
| **V.0.3.0** | `List` + `ArrayList` | Alteração de contatos com `set()` e CRUD |
| **V.1.0.0** | Métodos | Organização do código em métodos |
| **V.1.1.0** | Classes `Agenda` e `Uteis` | Separação de responsabilidades e organização do código |
| **V.1.1.1** | Classes `Agenda` e `Uteis` | Correção do encerramento do sistema e opção "Sobre" |
| **V.2.1.0** | Classe `Persistencia` | Persistência de dados em arquivos (`FileWriter`, `PrintWriter`, `BufferedReader`) |
| **V.3.0.0** | Classe `Contato` | Criação de objetos e acesso aos atributos |
| **V.3.1.0** | Coleção de objetos | `List<Contato>`, `add()`, `get()` e `for-each` |
| **V.3.2.0** | CRUD orientado a objetos | Operações e persistência com `List<Contato>` |
| **V.3.3.0** | Encapsulamento | Atributos privados, construtores, getters e setters |
| **V.4.0.0** | Classe `ContatoDAO` | Organização em pacotes e acesso ao arquivo |
| **V.4.1.0** | DAO orientado a objetos | Construtor e métodos de instância |
| **V.5.0.0** | Modelo, visão e controlador | Separação entre interação e operações da agenda |
| **V.5.1.0** | MVC completo | Menu na visão e inicialização na classe principal |
| **V.10.0.0** | JDBC e MySQL | Banco de dados relacional, operações SQL e persistência com DAO |

### V.0.0.0

Primeira versão do projeto, utilizando variáveis simples para armazenar **apenas um contato**.

### V.0.1.0

Substituição das variáveis por **arrays**, permitindo armazenar vários contatos com capacidade fixa.

### V.0.2.0

Substituição dos arrays por **`List` e `ArrayList`**, permitindo o armazenamento dinâmico de contatos.

### V.0.3.0

Adição da funcionalidade de **alterar contatos**, utilizando o método `set()`.

Com essa versão, o sistema passou a possuir um CRUD básico:

- **CREATE** → Adicionar contato
- **READ** → Listar e procurar contato
- **UPDATE** → Alterar contato
- **DELETE** → Excluir contato

### V.1.0.0

Organização do código por meio da criação de **métodos**, separando as diferentes funcionalidades da aplicação.

As operações de adicionar, listar, pesquisar, atualizar, excluir e sair passaram a ser implementadas em métodos próprios.

### V.1.1.0

Organização do projeto em diferentes classes, separando as responsabilidades da aplicação.

A classe **`Agenda`** passou a concentrar as operações relacionadas aos contatos, enquanto a classe **`Uteis`** passou a concentrar funcionalidades auxiliares, como inicialização, menu, seleção de opção e informações sobre o sistema.

Também foi adicionada a opção **"Informações Sobre a Agenda de Contatos"**, utilizando `JOptionPane`.

### V.1.1.1

Correção do funcionamento da opção **Sair**.

Na versão anterior, o método `sair()` recebia a variável `continuar`, mas a alteração feita dentro do método não modificava a variável existente no `main`.

Na V.1.1.1, o método `sair()` passou a retornar um valor `boolean`, permitindo que o `main` atualize corretamente a variável `continuar` e encerre o sistema.

### V.2.1.0

Introdução da classe **`Persistencia`** para salvar e carregar os contatos em arquivo de texto (`contatos.txt`).

- **Carregamento automático:** Os dados são lidos do arquivo ao iniciar a aplicação.
- **Salvamento automático:** Os dados são gravados no arquivo ao optar por sair do sistema.

### V.3.0.0

Introdução da classe **`Contato`**, reunindo os atributos `nome`, `celular` e `email` em um objeto.

Nesta etapa, são apresentados a criação de objetos e o acesso aos seus atributos.

### V.3.1.0

Introdução de uma **`List<Contato>`** para armazenar vários objetos em uma única coleção.

Os exemplos utilizam `add()`, `get()` e `for-each`. O CRUD e a persistência ainda utilizam as listas de strings nesta etapa.

### V.3.2.0

Adaptação das operações de adicionar, listar, pesquisar, alterar e excluir contatos para trabalhar com **objetos `Contato`**.

As três listas de strings são substituídas por uma única **`List<Contato>`**. A persistência também passa a utilizar objetos, mantendo o formato `nome;celular;email` no arquivo `contatos.txt`.

### V.3.3.0

Introdução do **encapsulamento** na classe `Contato`.

- **Atributos privados:** Proteção dos dados do contato com `private`.
- **Getters e setters:** Métodos para consultar e alterar os atributos.
- **Construtores:** Inicialização dos dados na criação do objeto, utilizando `this`.

O CRUD e a persistência são adaptados para utilizar os construtores, getters e setters. O encerramento do programa passa a fechar o `Scanner` e finalizar o `main` com `return`.

### V.4.0.0

A classe `ContatoDAO` assume a leitura e a gravação de contatos. O modelo, os serviços da agenda e os utilitários passam a ter pacotes próprios.

### V.4.1.0

O caminho do arquivo passa a ser definido no construtor de `ContatoDAO`. Se o salvamento falhar, a agenda informa o erro e mantém o menu aberto.

### V.5.0.0

A classe `AgendaView` lê e exibe os dados, e `AgendaController` executa as operações sobre os contatos. A classe `Principal` ainda coordena o menu.

### V.5.1.0

A `AgendaView` passa a conduzir o menu e a chamar o controlador. A classe `Principal` carrega os contatos, conecta os componentes e inicia a visão.

### V.10.0.0 — Versão atual

Substituição da persistência em arquivo TXT pelo banco de dados relacional **MySQL**, utilizando **JDBC**.

A arquitetura MVC foi mantida. A camada DAO passou a executar as operações SQL, enquanto a classe `Contato` recebeu o atributo `id`, utilizado para identificar cada registro.

Principais alterações:

- Criação do pacote `br.edu.conexao`, com as classes `Conexao` e `InicializadorBanco`.
- Configuração centralizada da conexão JDBC com o MySQL.
- Verificação da existência do banco `dbAgenda` e da tabela `tbContato`.
- Solicitação de autorização antes de criar o banco ou a tabela, quando não existirem.
- Substituição da leitura e gravação de arquivos por operações SQL.
- Implementação do CRUD com `PreparedStatement` e `ResultSet`.
- Pesquisa de contatos por ID ou por nome, com correspondência parcial.
- Atualização e exclusão pelo ID do contato selecionado.
- Persistência direta no MySQL, sem necessidade de salvar os dados ao encerrar a aplicação.

## ⚙️ Funcionalidades

- ➕ Adicionar contato
- 📋 Listar contatos
- 🔎 Procurar contato por ID ou nome
- ✏️ Alterar contato
- 🗑️ Excluir contato
- 💾 Persistência no banco de dados MySQL
- 🚪 Sair
- ℹ️ Informações sobre a Agenda de Contatos

Cada contato possui os atributos **ID**, **nome**, **celular** e **e-mail**. O ID é gerado automaticamente pelo banco de dados.

## 🗄️ Banco de dados

O projeto utiliza o banco **`dbAgenda`**, com a tabela **`tbContato`**.

| Coluna | Tipo | Descrição |
|---|---|---|
| `id` | `INT AUTO_INCREMENT PRIMARY KEY` | Identificador único do contato |
| `nome` | `VARCHAR(100) NOT NULL` | Nome do contato |
| `cel` | `VARCHAR(20)` | Número de celular |
| `email` | `VARCHAR(100)` | Endereço de e-mail |

O atributo Java `celular` corresponde à coluna `cel` no banco de dados.

## 🛠️ Tecnologias utilizadas

- **Java** e Programação Orientada a Objetos.
- **Collections Framework** (`List` e `ArrayList`).
- **JDBC (Java Database Connectivity)**.
- **MySQL** e comandos SQL.
- **MySQL Connector/J**.
- **Padrão DAO** (Data Access Object).
- **Padrão MVC** (Model-View-Controller).
- **Tratamento de exceções** e gerenciamento de recursos com `try-with-resources`.
- **Eclipse IDE**, **Git** e **GitHub**.

A aplicação continua utilizando uma **interface textual no terminal**. A interface gráfica com Swing permanece planejada para uma versão futura.

## 📂 Estrutura do projeto

```text
Agenda-Contatos/
├── .gitignore
├── README.md
└── src/
    └── br/
        └── edu/
            ├── conexao/
            │   ├── Conexao.java
            │   └── InicializadorBanco.java
            ├── controle/
            │   └── AgendaController.java
            ├── dao/
            │   └── ContatoDAO.java
            ├── modelo/
            │   └── Contato.java
            ├── principal/
            │   └── Principal.java
            └── visao/
                └── AgendaView.java
```

## 🧩 Organização das classes

| Classe | Responsabilidade |
|---|---|
| `Principal` | Inicializar a aplicação, preparar as dependências e iniciar a View |
| `Contato` | Representar os dados de um contato (Model) |
| `AgendaView` | Apresentar o menu, receber informações e exibir resultados (View) |
| `AgendaController` | Coordenar as operações de cadastro, consulta, atualização e exclusão (Controller) |
| `ContatoDAO` | Executar as operações SQL e converter registros em objetos `Contato` (DAO) |
| `Conexao` | Disponibilizar conexões JDBC com o servidor MySQL e com `dbAgenda` |
| `InicializadorBanco` | Verificar a existência do banco e da tabela e realizar sua criação quando autorizada |

### Fluxo de execução

```text
Principal
   ├── Conexao + InicializadorBanco
   │      └── MySQL: verificação de dbAgenda e tbContato
   └── AgendaView (menu)
          ↕
      AgendaController
          ↕
       ContatoDAO
          ↕
     MySQL / dbAgenda / tbContato
```

A View concentra a interação com o usuário, o Controller coordena as operações e o DAO concentra o acesso aos dados. Essa separação permite alterar a tecnologia de persistência sem transferir comandos SQL para a interface.

## ⚙️ Requisitos e configuração

Para executar a aplicação, precisamos de:

1. **Java JDK 21** ou compatível com os recursos utilizados no projeto.
2. **Eclipse IDE** com suporte a projetos Java.
3. **MySQL Server** instalado e em execução.
4. **MySQL Connector/J** adicionado ao *Build Path* do projeto.
5. Credenciais de acesso ao MySQL configuradas no ambiente de execução.

O projeto utiliza Java tradicional, **sem Maven**. Portanto, o arquivo JAR do Connector/J deve estar disponível nas bibliotecas do projeto.

### Configuração da conexão

A classe `Conexao` utiliza as seguintes variáveis de ambiente:

| Variável | Valor padrão |
|---|---|
| `AGENDA_DB_URL` | `jdbc:mysql://localhost:3306/` |
| `AGENDA_DB_USER` | `root` |
| `AGENDA_DB_PASSWORD` | vazio |

A senha deve ser configurada no ambiente local, sem ser publicada no repositório.

### Execução

1. Iniciar o servidor MySQL.
2. Abrir o projeto no Eclipse.
3. Conferir a configuração do MySQL Connector/J no *Build Path*.
4. Configurar as variáveis de ambiente de conexão, se necessário.
5. Localizar a classe `Principal`, no pacote `br.edu.principal`.
6. Executar o método `main()`.
7. Autorizar, se necessário, a criação do banco `dbAgenda` e da tabela `tbContato`.
8. Utilizar o menu apresentado no terminal.

Para conferir os registros no MySQL Workbench:

```sql
USE dbAgenda;

SELECT id, nome, cel, email
FROM tbContato
ORDER BY id;
```

## 🧪 Validação

O roteiro de testes da V10.0.0 contempla:

- Inicialização com banco e tabela existentes ou ausentes.
- Autorização e recusa de criação de estruturas.
- Cadastro e listagem de contatos.
- Pesquisa por ID e por nome, incluindo contatos com nomes semelhantes.
- Atualização e exclusão do registro selecionado pelo ID.
- Cancelamento de exclusão e tratamento de entradas inválidas.
- Falhas de conexão e tratamento de exceções SQL.
- Persistência dos contatos após encerrar e reiniciar a aplicação.

## 🚀 Próxima versão

**V11.0.0 — Interface gráfica com Java Swing**

Na próxima versão, a proposta é substituir a interação textual no terminal por uma **interface gráfica desenvolvida com Java Swing**.

A organização MVC e a camada DAO serão aproveitadas, concentrando as mudanças na apresentação e na interação com o usuário.
