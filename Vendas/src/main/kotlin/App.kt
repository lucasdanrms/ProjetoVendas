/*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.like
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SchemaUtils

//Definir a tabela Clientes como objeto que herda da classe Table
object Clientes : Table(){
    val id = integer("id").autoIncrement()
    val nome = varchar("nome", 50)
    val email = varchar("email", 100)
    override val primaryKey = PrimaryKey(id)
}

fun main(){
    //conectar com o banco de dados
    Database.connect(
        url = "jdbc:mysql://localhost:3306/vendas",
        driver = "com.mysql.cj.jdbc.Driver",
        user = "root",
        password = ""
    )

    // Criar tabela Clientes
    transaction {
        SchemaUtils.create(Clientes)
    }

    // Incluir na tabela Clientes
    /*transaction {
        Clientes.insert {
            it[nome] = "José Maria"
            it[email] = "jmaria@exemplo.com"
        }
    }
     */

    /*
    // Atualizar o nome do registro 1
    transaction {
        Clientes.update({ Clientes.id eq 4 }){
            it[nome] = "José correa"
        }
    }
     */

    /*
    //Deletar tegistro pelo nome do cliente
    transaction {
        Clientes.deleteWhere { Clientes.nome like "José atualizado" }
    }
     */

    // Contar o número de registros na tabela Clientes
    transaction {
        val CLienCount = Clientes.selectAll().count()
        println("Número de Clientes ${CLienCount} ")
    }
}

 */