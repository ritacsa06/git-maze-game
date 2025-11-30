<Nome_do_projeto>

O nosso jogo é um labirinto textual implementado com Lanterna, com o objetivo de encontrar uma saída para poder avançar para o próximo nível. É single player, ou seja, só é possível ser jogado uma pessoa de cada vez. O jogo terá um total de 5 níveis. Pelo caminho, terá de colecionar moedas (disponíveis durante o labirinto), evitar inimigos e resolver charadas que bloqueiam certos percursos. 
O próximo nível só fica disponível se o jogador apanhar a totalidade das moedas e responder corretamente à charada final depois de encontrar a saída. À medida que o nível aumenta, a dificuldade também aumentará, tornando assim o jogo mais interativo e desafiador para o jogador.

Este projeto foi desenvolvido por Ariana Costa (up202404631@up.pt), Madalena Rodrigues (up202404211@up.pt) e Rita Alves (up202404218@up.pt) no âmbito da UC LDTS 2025/2026.

Funcionalidades Implementadas:

Entidades principais criadas: Herói, inimigos, moedas.

Ler o ficheiro do nível: O jogo carrega o labirinto a partir de level1.txt, criando paredes(#), moedas(C), o herói(@), inimigos(E) e a saída(X).

Movimento do herói:  Com as setas do teclado, o jogador pode mover-se para cima, para baixo, para a esquerda e para direita.

Apanhar moedas: Quando o herói passa por cima de uma moeda, esta é removida do percurso.

Colisão com inimigos: Quando o herói bate contra um inimigo perde o jogo.

Colisões com paredes: O herói não consegue atravessar as paredes definidas no nível.

Input do jogador: O herói move-se de acordo com a seta que o jogador pressiona.

Output visual: O jogo mostra as paredes, moedas, o herói e os inimigos, através da GameView.

Mensagens de vitória/derrota : O jogo exibe no terminal "GAME OVER!" ao perder e "YOU WIN!" ao completar o nível;



Planned feautures:

Movimento dos inimigos: Os inimigos vão apresentar um movimento perpétuo de cima/baixo ou de esquerda/direita


![Enimigos a mover-se](https://i.picasion.com/pic92/cd7e8931a0761db2b81c972ecf588ef8.gif)



Condição de saída: O jogador só consegue sair do labirinto após apanhar todas as moedas e responder à charada final.

Adicionar múltiplos níveis: Serão adicionados novos níveis (como level2.txt e level3.txt) que serão carregados sequencialmente.

Mostrar pontuação: No ecrã haverá um contador em percentagem das moedas recolhidas pelo jogador.

Menu inicial e outputs face ao desempenho do jogador: Existirá um menu inicial com as opções de iniciar o jogo ou sair do jogo, e duas mensagens escritas no ecrã, uma para quando o jogador perde e outra para quando o jogador ganha. As duas últimas também terão botões interativos que permitem tentar de novo o nível e sair do jogo ou repeti-lo, respetivamente. 
![menu](https://github.com/user-attachments/assets/95e23c20-2a18-496e-b9f5-ecef3b9b1d41)

