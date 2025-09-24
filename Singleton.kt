import java.util.Scanner

// Singleton que controla o labirinto
object Labirinto {
    // 0 = caminho livre, 1 = parede, 2 = saída
    private val mapas = listOf(
        arrayOf(
        arrayOf(0, 0, 0, 0, 0, 0, 0),
        arrayOf(0, 1, 0, 0, 1, 0, 1),
        arrayOf(0, 0, 1, 0, 0, 0, 0),
        arrayOf(1, 0, 1, 0, 1, 1, 0),
        arrayOf(1, 0, 0, 0, 0, 0, 1),
        arrayOf(2, 0, 0, 1, 1, 0 ,0)
        ),
        arrayOf(
        arrayOf(0, 0, 1, 0, 0, 0, 0),
        arrayOf(1, 0, 0, 0, 1, 0, 0),
        arrayOf(0, 0, 1, 0, 0, 0, 1),
        arrayOf(0, 1, 1, 0, 2, 0, 0),
        arrayOf(0, 0, 0, 0, 0, 0, 1),
        arrayOf(0, 1, 0, 1, 1, 0 ,0)
        )
    )

    // Posição inicial do jogador

    private var mapaAtual = 0
    private var jogadorLinha = 0
    private var jogadorColuna = 0

    private var tempoInicio: Long = 0

    //Scanner é o responsável por identificar o input do teclado
    private val scanner = Scanner(System.`in`)

    // Inicia o jogo
    fun jogar() {
        println("Bem-vindo ao Labirinto! 🎮")
        println("Use W (cima), A (esquerda), S (baixo), D (direita) para se mover.")
        println("Objetivo: chegar até a saída ().")

        tempoInicio = System.currentTimeMillis()

        while (mapaAtual < mapas.size) {
            imprimirMapa()

            // Se chegou à saída, encerra
            if (mapas[mapaAtual][jogadorLinha][jogadorColuna] == 2) {
                println("🏁 Você encontrou a saída do mapa ${mapaAtual + 1}!")

                mapaAtual++ // Vai para o próximo mapa
                if (mapaAtual < mapas.size) {
                    println("➡️ Indo para o próximo mapa...")
                    jogadorLinha = 0
                    jogadorColuna = 0
                } else {
                    val tempoFim = System.currentTimeMillis()
                    val segundos = (tempoFim - tempoInicio) / 1000.0

                    println()
                    println("🎉 Parabéns, você terminou todos os mapas!")
                    println("⏱️ Tempo total: %.2f segundos".format(segundos))
                }
                continue
            }

            print("Digite seu movimento (w/a/s/d): ")
            val movimento = scanner.nextLine().lowercase()

            mover(movimento)
        }
    }

    // Imprime o labirinto no console
    private fun imprimirMapa() {
        println("\nMapa ${mapaAtual + 1}:")
        val mapa = mapas[mapaAtual]
        for (i in mapa.indices) {
            for (j in mapa[i].indices) {
                if (i == jogadorLinha && j == jogadorColuna) {
                    print("P ") // Jogador
                } else if (mapa[i][j] == 1) {
                    print("■ ") // Parede
                } else if (mapa[i][j] == 2) {
                    print("🏁 ") // Saída
                } else {
                    print(". ") // Caminho
                }
            }
            println()
        }
    }

    // Faz o jogador se mover
    private fun mover(movimento: String) {

        val mapa = mapas[mapaAtual]

        val novaLinha = when (movimento) {
            "w" -> jogadorLinha - 1 // cima
            "s" -> jogadorLinha + 1 // baixo
            else -> jogadorLinha
        }

        val novaColuna = when (movimento) {
            "a" -> jogadorColuna - 1 // esquerda
            "d" -> jogadorColuna + 1 // direita
            else -> jogadorColuna
        }

        // Verifica se é um movimento válido
        if (novaLinha !in mapa.indices || novaColuna !in mapa[0].indices) {
            println("")
            println("🚧 Movimento inválido! Fora do labirinto.")
            return
        }

        if (mapa[novaLinha][novaColuna] == 1) {
            println("")
            println("🚧 Bateu na parede!")
            return
        }

        // Atualiza posição do jogador
        jogadorLinha = novaLinha
        jogadorColuna = novaColuna
    }
}
