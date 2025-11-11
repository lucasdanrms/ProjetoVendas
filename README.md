# 📈 Controle de Clientes (Kotlin + Exposed)
### Este é um projeto de console (CLI) simples, escrito em Kotlin, que demonstra as operações básicas de um CRUD (Create, Read, Update, Delete) em um banco de dados MySQL.
### O projeto utiliza a biblioteca JetBrains Exposed como um framework SQL para gerenciar as conexões e consultas ao banco de dados de forma idiomática em Kotlin

## 🚀 Funcionalidades
### O aplicativo exibe um menu no console que permite ao usuário realizar as seguintes ações:
* [1] Criar tabela de Clientes: Cria a tabela Clientes no banco de dados, caso ela não exista.
* [2] Incluir Cliente: Solicita um nome e e-mail e insere um novo cliente.
* [3] Atualizar nome/e-mail: Atualiza o nome e o e-mail de um cliente existente com base no seu ID.
* [4] Excluir cliente: Remove um cliente do banco de dados com base no seu nome.
* [5] Contar clientes: Exibe o número total de clientes cadastrados.
* [6] Listar todos os itens: Imprime no console todos os clientes e seus dados (ID, Nome, Email).
* [7] Sair: Encerra o aplicativo.

## 🛠️ Tecnologias Utilizadas
* Linguagem: Kotlin
* Framework SQL: JetBrains Exposed
* Banco de Dados: MySQL
* Driver: com.mysql.cj.jdbc.Driver (MySQL Connector/J)

## 📋 Pré-requisitos
###Antes de executar o projeto, você precisará ter:
* JDK (Java Development Kit) (versão 11 ou superior).
* Um servidor MySQL instalado e em execução.
* Um IDE de sua preferência (o IntelliJ IDEA é recomendado para projetos Kotlin).

## ⚙️ Configuração
### Para que o aplicativo funcione, você deve configurar o banco de dados exatamente como o código espera.
#### antes de tudo não esqueça de atualizar as dependencias do gradle(build.gradle.kts)
1. Configuração do Banco de Dados MySQL
#### O aplicativo está configurado para se conectar a:
* Host: localhost
* Porta: 3307 (Atenção: A porta padrão do MySQL é 3306. Verifique se o seu servidor está rodando na 3307 ou altere o código).
* Usuário: root
* Senha: "" (vazia)
#### Você precisa criar o banco de dados vendas manualmente antes de executar o aplicativo. Conecte-se ao seu MySQL e execute:
* CREATE DATABASE vendas;
#### A tabela Clientes será criada automaticamente pelo próprio aplicativo ao selecionar a Opção 1 do menu.

2. Configuração das Dependências (build.gradle.kts)
* lembre-se de atualizar as dependencias do gradle e caso necessário mude o número da versao do jdk

## ▶️ Como Executar
* Clone este repositório (ou apenas copie o arquivo .kt e as dependencias do gradle para seu projeto).
* Certifique-se de que seu servidor MySQL está rodando e que o banco de dados vendas existe.
* Configure as dependências no seu arquivo build.gradle.kts (como no exemplo acima).
* Execute a função main() diretamente pelo seu IDE (clicando no ícone de "play" ao lado dela no IntelliJ).
* O menu aparecerá no seu console. Comece selecionando a Opção 1 para criar a tabela.
   
  
