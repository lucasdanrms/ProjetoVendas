import org.jetbrains.exposed.exceptions.ExposedSQLException
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.like
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SchemaUtils
import java.sql.Connection


import java.util.Scanner



fun main(){
    val scanner = Scanner(System.`in`)
    var conexao: Connection? = null

    try {
        //conectar com o banco de dados
        Database.connect(
            url = "jdbc:mysql://localhost:3307/vendas",
            driver = "com.mysql.cj.jdbc.Driver",
            user = "root",
            password = ""
        )

        println("Conexão com o banco de dados 'atividades' realizada com sucesso!\n")


        while (true) {

            //exibe o menu
            exibeMenu()

            print("entre com a opção: ")
            val opcao = scanner.nextInt()
            scanner.nextLine()

            when (opcao) {
                1 -> criarTabelaClientes()
                2 -> inserirCliente(scanner)
                3 -> atualizarNomeCliente(scanner)
                4 -> deleteClientePorNome(scanner)
                5 -> {
                    val totalClientes = contarClientes()
                    println(
                        """
                            ---------------------------------------------------
                                Número de clientes na tabela: $totalClientes
                            ---------------------------------------------------
                                                                                """.trimIndent()
                    )
                }
                6 -> buscarEImprimirTodosClientes()
                7 -> {
                    println("Saindo do sistema...")
                    break
                }
                else -> println("Opção inválida, tente novamente.")
            }

        }







    } catch (e: ExposedSQLException){
        println("Erro no acesso ao banco de dados: ${e.message}")
    } catch (e: Exception){
        println("A transação falhou: ${e.message}")
    }

}
//--------------------------------------------------------------------------------------





fun exibeMenu() {
    println(
        """
                =========================================
                |          Controle de clientes         |
                |                                       |
                | [1] - Criar tabela de Clientes        |
                | [2] - Incluir Cliente                 |
                | [3] - Atualizar nome/e-mail           |
                | [4] - Excluir cliente                 |
                | [5] - Contar clientes                 |
                | [6] - Listar todos os itens           |
                | [7] - Sair                            |
                =========================================
    """.trimIndent()
    )
}

//Definir a tabela Clientes como objeto que herda da classe Table
object Clientes : Table() {
    val id = integer("id").autoIncrement()
    val nome = varchar("nome", 50)
    val email = varchar("email", 100)
    override val primaryKey = PrimaryKey(id)
}

fun criarTabelaClientes() {
    // Criar tabela Clientes
    println("Criando tabela Clientes...")
    transaction {
        SchemaUtils.create(Clientes)
        println("Tabela Criada com sucesso")
    }
}

fun inserirCliente(scanner: Scanner) {
    println("digite o  nome do cliente")
    val nomeCliene = scanner.nextLine()
    println("digite o  email do cliente")
    val emailCliete = scanner.nextLine()


    val idIserido = transaction {
        Clientes.insert {
            it[nome] = nomeCliene
            it[email] = emailCliete
        } get Clientes.id //obter o id gerado
    }
    println("cliente inserido com ID: $idIserido")
}

fun atualizarNomeCliente(scanner: Scanner) {
    println("digite o id do cliente que você quer atualizar")
    val clienteId = scanner.nextInt()
    scanner.nextLine()
    println("digite o novo nome do cliente")
    val novoNome = scanner.nextLine()
    println("digite o novo email do cliente")
    val novoEmail = scanner.nextLine()
    //clienteId: Int, novoNome: String, novoEmail: String
    val linhasAfetadas = transaction {
        Clientes.update({ Clientes.id eq clienteId }) {
            it[nome] = novoNome
            it[email] = novoEmail
        }
    }
    if (linhasAfetadas > 0) {
        println("Cliente ID $clienteId atualizado com sucesso.")
    } else {
        println("Nenhum cliente encontrado com ID $clienteId para atualizar")
    }
}

fun deleteClientePorNome(scanner: Scanner) {
    //nomeCliene: String
    print("digite o nome exato do cliente que deseja deletar: ")
    val nomeCliene = scanner.nextLine()
    val linhasAfetadas = transaction {
        Clientes.deleteWhere { Clientes.nome like nomeCliene }
    }
    if (linhasAfetadas > 0) {
        println("Cliente com nome $nomeCliene deletado(s)!")
    } else {
        println("Nenhum cliente encontrado com nome $nomeCliene para deletar!")
    }
}

fun contarClientes(): Long {
    return transaction {
        println("Contando clientes... ")
        Clientes.selectAll().count()
    }
    // 5. Contar os registros da tabela e imprimir
}



fun buscarEImprimirTodosClientes() {
    transaction {
        (StdOutSqlLogger)
        println("Buscando e Imprimindo todos os clientes")

        val todosOsClientes = Clientes.selectAll()

        if (todosOsClientes.empty()) {
            println("Nenhum cliente encontrado.")
        } else {
            todosOsClientes.forEach { linha ->
                val id = linha[Clientes.id]
                val nome = linha[Clientes.nome]
                val email = linha[Clientes.email]
                println("ID: $id, Nome: $nome, Email: $email")
            }
        }
    }
}