data class Produto(
    var nome: String,
    var preco: Double
)

class ListaSupermercado {
    private val produtos = mutableListOf<Produto>()

    fun adicionarProduto() {
        print("Digite o nome do produto: ")
        val nome = readln()

        print("Digite o preço do produto: ")
        val preco = readln().toDoubleOrNull()

        if (preco == null) {
            println("Preço inválido!")
            return
        }

        produtos.add(Produto(nome, preco))
        println("Produto adicionado com sucesso!")
    }

    fun removerProduto() {
        listarProdutos()

        print("Digite o número do produto para remover: ")
        val index = readln().toIntOrNull()

        if (index == null || index !in 1..produtos.size) {
            println("Opção inválida!")
            return
        }

        val removido = produtos.removeAt(index - 1)
        println("Produto '${removido.nome}' removido com sucesso!")
    }

    fun alterarPreco() {
        listarProdutos()

        print("Digite o número do produto para alterar o preço: ")
        val index = readln().toIntOrNull()

        if (index == null || index !in 1..produtos.size) {
            println("Opção inválida!")
            return
        }

        print("Digite o novo preço: ")
        val novoPreco = readln().toDoubleOrNull()

        if (novoPreco == null) {
            println("Preço inválido!")
            return
        }

        produtos[index - 1].preco = novoPreco
        println("Preço atualizado com sucesso!")
    }

    fun listarProdutos() {
        if (produtos.isEmpty()) {
            println("Lista vazia!")
            return
        }

        println("\n--- Lista de Produtos ---")
        produtos.forEachIndexed { index, produto ->
            println("${index + 1}. ${produto.nome} - R$ %.2f".format(produto.preco))
        }
    }
}

fun main() {
    val lista = ListaSupermercado()

    while (true) {
        println(
            """
            |==== LISTA DE SUPERMERCADO ====
            |1 - Adicionar produto
            |2 - Remover produto
            |3 - Alterar preço
            |4 - Listar produtos
            |0 - Sair
            |Escolha uma opção:
            """.trimMargin()
        )

        when (readln()) {
            "1" -> lista.adicionarProduto()
            "2" -> lista.removerProduto()
            "3" -> lista.alterarPreco()
            "4" -> lista.listarProdutos()
            "0" -> {
                println("Saindo...")
                break
            }
            else -> println("Opção inválida!")
        }
    }
}