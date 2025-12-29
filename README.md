# Labirinto

O nosso jogo é um labirinto textual implementado com Lanterna, com o objetivo de encontrar uma saída para poder avançar para o próximo nível. É single player, ou seja, só é possível ser jogado uma pessoa de cada vez. O jogo terá um total de 5 níveis. Pelo caminho, terá de colecionar moedas (disponíveis durante o labirinto), evitar inimigos e resolver charadas que bloqueiam certos percursos. 
O próximo nível só fica disponível se o jogador apanhar a totalidade das moedas e responder corretamente à charada final depois de encontrar a saída. À medida que o nível aumenta, a dificuldade também aumentará, tornando assim o jogo mais interativo e desafiador para o jogador.

Este projeto foi desenvolvido por Ariana Costa (up202404631@up.pt), Madalena Rodrigues (up202404211@up.pt) e Rita Alves (up202404218@up.pt) no âmbito da UC LDTS 2025/2026.

## FUNCIONALIDADES IMPLEMENTADAS:

Entidades principais criadas: herói, inimigos, moedas; estas derivam de uma classe base Entity através de herança.

Ler o ficheiro do nível: o jogo carrega o labirinto através da ArenaLoader e ArenaFactory; o jogo interpreta ficheiros de texto e instancia dinamicamente os elementos (paredes(#), moedas(C), o herói(@), inimigos(E) e a saída(X)).

Movimento do herói:  com as setas do teclado, o jogador pode mover-se para cima, para baixo, para a esquerda e para direita.

Apanhar moedas: quando o herói passa por cima de uma moeda, esta é removida do percurso.

Colisão com inimigos: quando o herói bate contra um inimigo perde o jogo.

Colisões com paredes: o herói não consegue atravessar as paredes definidas no nível.

Input do jogador: o herói move-se de acordo com a seta que o jogador pressiona.

Output visual: o jogo mostra as paredes, moedas, o herói e os inimigos, através da GameView.

Movimento dos inimigos: os inimigos possuem lógica própria de movimento, que é processada de forma independente do input do jogador através de um temporizador no controller.

Condição de saída: o jogador só consegue sair do labirinto e passar para o próximo nível após apanhar todas as moedas e responder à charada final com a resposta correta. As charadas são focadas nos comandos Git, de forma a incluir uma vertente mais pedagógica no jogo.

Adicionar múltiplos níveis: foram adicionados novos níveis; o jogo apresenta agora 5 níveis que são carregados sequencialmente e apresentam uma dificuldade que aumenta progressivamente

Mostrar pontuação e nível: no ecrã, no canto superior esquerdo, existe um contador de moedas, acompanhado de uma linha que informa o número do nível onde nos encontramos.

Menu inicial e outputs visuais face ao desempenho do jogador: o menu inicial tem as opções de inciar o jogo ou sair do jogo; existem ainda duas mensagens escritas no ecrã, uma para quando o jogador perde e outra para quando o jogador ganha que contemplam os botões de recomeçar o nível, voltar ao menu inicial ou sair do jogo.


**FALTA POR O VÍDEO**
![funcionalidades implementadas]()

(vídeo ilustrativo das funcionalidades implementadas no jogo)




## FUNCIONALIDADES PLANEADAS:

Todas as funcionalidades planeadas foram implementadas.

## DESIGN:

### MVC

**Problema em Contexto**

Na pesquisa realizada sobre design patterns, deparamo-nos com um exemplo bastante utilizado, tanto no projeto “Hero” desenvolvido em aula, como em trabalhos de alunos de anos anteriores. Estamos a falar do design pattern MVC, que faz com que a lógica do jogo, o output visual e o controlo dos inputs, fiquem organizados em vez de todos no mesmo sítio. Se estes se encontrassem todos na mesma estrutura,  violariam o Princípio da Responsabilidade Única. Este princípio defende que cada classe deve ser responsável por uma única função, resultando num código mais fácil de manter, testar e reutilizar.


**O Design pattern**

Aplicamos então o design pattern Model-View-Controller (MVC). Este padrão separa a aplicação em três componentes que se interligam:

-Model: gere os dados do jogo e a lógica do mesmo;

-View: trata da apresentação e do output visual;

-Controller: processa o input do utilizador e coordena entre Model e View;

Este padrão foi selecionado porque obedece ao Princípio da Responsabilidade Única, fornecendo uma clara separação de responsabilidades, tornando cada componente independente, ou seja, não é preciso executar a interface gráfica completa de cada vez que quisermos testar apenas um deles.


**Implementação**

As classes podem ser encontradas nestes ficheiros:


MODEL(M)

-[Model](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/Model.java)

-[Arena](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/arena/Arena.java)

-[Hero](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/entities/Hero.java)

-[Enemy](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/entities/Enemy.java)

-[Coins](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/entities/Coins.java)

-[Position](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/entities/Position.java)

-[Entity](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/entities/Entity.java)

-[Riddle](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/riddle/Riddle.java)

VIEW(V)

-[GameView](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/view/GameView.java)

-[MenuView](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/view/MenuView.java)

-[RiddleView](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/view/RiddleView.java)

-[EndView](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/view/EndView.java)


CONTROLLER(C)

-[Controller](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/Controller.java)

-[MenuController](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/MenuController.java)

-[RiddleController](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/RiddleController.java)

Arranque

-[Application](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/Application.java)


**Consequências**

O uso do design pattern MVC permitiu  o seguinte:

Cada classe tem uma função clara: o Model trata da lógica do jogo, o GameView desenha tudo no ecrã, e o Controller processa as teclas que o jogador pressiona. Isto torna o código mais fácil de entender porque cada ficheiro tem um propósito específico.

Podemos testar as partes separadamente: podemos testar, por exemplo,  se as colisões funcionam bem no Model sem precisar de abrir uma janela gráfica. 

Código mais organizado e fácil de manter: quando queremos adicionar uma nova funcionalidade, sabemos exatamente onde a adicionar - se for uma regra do jogo é no Model,  se for mudar a posição de algo é no GameView, se for para adicionar um novo comando de teclado é no Controller.

Mesmo assim haverá:

Mais ficheiros para gerir: em vez de termos tudo num ficheiro Game.java, agora temos Model.java, GameView.java, Controller.java, Application.java, mais todas as classes das entidades. 

Contudo, neste projeto, este aspeto menos positivo compensa face a todos os outros.


### Factory Method

**Problema em Contexto**

No design antigo da classe Model, esta era responsável por gerir o estado do jogo e o movimento do herói, mas também por toda a lógica de carregamento do mapa e inicialização das entidades (Herói, Saída, Inimigos, Moedas).
Na estrutura do Model antigo o problema residia nos métodos loadMap() e initializeEntities().

     ``` 
     private void loadMap(String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Mapa não encontrado: " + resourcePath);}

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            List<String> lines = new ArrayList<>();
            String line;


            while ((line = br.readLine()) != null) {
                lines.add(line);
                width = Math.max(width, line.length());}

            height = lines.size();
            map = new char[height][width];


            for (int y = 0; y < height; y++) {
                String row = lines.get(y);
                for (int x = 0; x < width; x++) {
                    if (x < row.length()) {
                        map[y][x] = row.charAt(x);
                    } else {
                        map[y][x] = ' '; // fora do texto -> vazio
                    }}}

         catch (IOException e) {
            throw new RuntimeException("Erro ao carregar o mapa", e);}} 
            ``` 
            

            ```  
            private void initializeEntities() {
        coins = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char c = map[y][x];

                if (c == '@') {
                    hero = new Hero(new Position(x, y));
                    map[y][x] = ' '; }

                if (c == 'X') {
                    exit = new Position(x, y);
                    map[y][x] = ' ';}
                    
                if (c == 'E') {
                    enemies.add(new Enemy(new Position(x, y)));}

                if (c == 'C') {
                    coins.add(new Coins(new Position(x, y)));}}}} 
                    ```  
                    

Violação do SRP (Single Responsibility Principle): a classe Model acumulava as responsabilidades de gestão do jogo e de criação e configuração inicial da arena; qualquer alteração no formato do mapa ou na forma como as entidades eram criadas forçava a modificação da classe Model.

Alto Acoplamento: ter esta lógica toda junta, violava o princípio Baixo Acoplamento/Alta Coesão: qualquer mudança na criação da arena (por exemplo, um novo formato de mapa) obrigava a mudar o Model.

**O Design pattern**

Para resolver este problema utilizou-se  o design pattern Factory Method.
Este design pattern utiliza uma “Fábrica” para fazer a Arena em vez de ser a classe Model a responsável pela criação de tudo sozinha. Agora, o Model só se preocupa em mover e verificar colisões. A parte de montar a Arena (carregar o mapa e criar entidades) foi passada para as novas classes ArenaLoader() e ArenaFactory(). 

**Implementação**

As classes podem ser encontradas nestes ficheiros:

-[ArenaFactory](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/arena/ArenaFactory.java)

-[Arena](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/arena/Arena.java)

-[ArenaLoader](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/arena/ArenaLoader.java)


**Consequências**

O uso do design pattern Factory Method permitiu o seguinte:

Código Mais Limpo: a classe Model deixou de ter um código gigante de leitura de ficheiros; cada classe agora só faz uma coisa o que torna o código mais fácil de entender porque cada ficheiro tem um propósito específico.

Mais flexível: se se quiser que o mapa seja lido de um ficheiro que não seja .txt, só é preciso de mudar o ArenaLoader; o Model e o resto do código ficam a funcionar na mesma.

Mais Fácil de Testar: é possível testar se a ArenaFactory coloca as entidades corretamente sem ter que inicializar o jogo todo no Model.

Mesmo assim haverá:

Mais Classes: foi preciso adicionar duas novas classes (Arena Loader e Arena Factory), o projeto fica com mais ficheiros. 

Contudo, este aspeto compensa os outros.


### STATE PATTERN

**Problema em Contexto**

Antes, o controller geria todo o fluxo do jogo através de if/else. À medida que o projeto cresceu, para incluir ecrãs de transição de nível, charadas e ecrãs de fim de jogo, o código tornou-se difícil de manter e violava o Single Responsibility Principle.

**O Design pattern**

Decidimos aplicar o State Pattern. A ideia é tratar cada ecrã do jogo (Menu, Play, Riddle, End) como um estado separado que trata da sua parte de forma independente.

**Implementação**

As classes podem ser encontradas nestes ficheiros:

-[GameState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/GameState.java)

-[MenuState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/MenuState.java)

-[PlayState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/PlayState.java)

-[LevelTransitionState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/LevelTransitionState.java)

-[EndState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/EndState.java)

-[QuitState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/QuitState.java)


**Consequências**

O uso do design pattern State permitiu o seguinte:

Isolamento de Lógica: O Controller apenas encarrega tarefas ao estado atual, tornando o loop principal limpo.

Transições Suaves: É extremamente fácil mudar o fluxo do jogo, basta apenas trocar o objeto de estado.

Organização: Cada ecrã do jogo tem a sua própria classe e lógica isolada.


## STRATEGY PATTERN

**Problema em Contexto**

Existiam dois problemas de rigidez. Primeiro, queríamos que os inimigos pudessem ter movimentos diferentes no futuro. Segundo, cada um dos 5 níveis tem mapas e charadas diferentes. Se escrevêssemos as regras de cada nível dentro do código principal, o jogo ia ficar pesado e difícil de expandir.

**O Design pattern**

Usámos o Strategy Pattern para separar o "como fazer" (a estratégia) da entidade que a usa.

**Implementação**

As classes podem ser encontradas nestes ficheiros:

-[LevelStrategy](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/LevelStrategy.java)

-[Level1](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/Level1.java)

-[Level2](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/Level2.java)

-[Level3](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/Level3.java)

-[Level4](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/Level4.java)

-[Level5](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/levels/Level5.java)

-[EnemyMovement](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/strategy/EnemyMovement.java)

-[RandomMovement](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/strategy/RandomMovement.java)

**Consequências**

O uso do design pattern Strategy permitiu o seguinte:

Open/Closed Principle satisfeito: Podemos adicionar novos níveis ou novos tipos de movimento de inimigos,apenas criando novas classes sem a necessidae de alterar o código existente.

Flexibilidade: O "motor" do jogo tornou-se genérico; ele apenas executa a "estratégia" que lhe for dada.


## COMMAND PATTERN 

**Problema em Contexto**

Para mover o herói, tínhamos um switch que verificava cada tecla. Se quiséssemos mudar as teclas ou usar os mesmos comandos em sítios diferentes, tínhamos de repetir código. Além disso, misturar o código do teclado (Lanterna) com a lógica de movimento do herói tornava as classes muito "pesadas".

**O Design pattern**

Aplicámos o Command Pattern para transformar cada ação (ex: "andar para cima") num objeto ou função que pode ser guardada e chamada.

**Implementação**

As classes podem ser encontradas nestes ficheiros:

-[CommandPattern](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/command/Command.java)

-[PlayState](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/control/state/PlayState.java)

**Consequências**

O uso do design pattern Command permitiu o seguinte:

Código Limpo: O processamento do teclado resume-se a ir ao mapa e executar o comando. Não há if/else espalhados.

Configuração Rápida: É muito simples mudar as teclas do jogo, sem ter de mexer na lógica de movimento do herói.

## CHAIN OF RESPONSIBILITY

**Problema em Contexto**

Para o jogador ganhar o nível, ele tem de cumprir vários requisitos: apanhar todas as moedas, resolver a charada e chegar à saída. Verificar isto tudo de uma vez com ifs tornava o código difícil de ler e pouco flexível para níveis que pudessem ter regras diferentes (uns com charada, outros sem).

**O Design pattern**

Usámos o Chain of Responsibility. Criámos uma "corrente" de condições onde cada uma verifica a sua parte e, se estiver cumprida, passa para a próxima.

**Implementação**

As classes podem ser encontradas nestes ficheiros:

-[ExitCondition](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/conditions/ExitCondition.java)

-[AbstractExitCondition](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/conditions/AbstractExitCondition.java)

-[CollectAllCoinsCondition](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/conditions/CollectAllCoinsCondition.java)

-[RiddleCondition](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/93ccdd0bd05fcdb0e3720dbf6ba493521c07e2b6/src/main/java/model/conditions/RiddleCondition.java)


**Consequências**

O uso do design pattern chain of responsibility permitiu o seguinte:

Configuração por nível: Podemos facilmente dizer que o Nível 2 não precisa de charada, bastando não a incluir na "corrente" de condições daquele nível.

Definições Claras: Cada condição define exatamente porque é que o jogador ainda não pode sair.


### UML 

![UML](https://github.com/user-attachments/assets/e364a6b4-6f84-45aa-87e0-8d87fd5617a7)


## CODING SMELLS

Com a implementação final, todos os coding smells críticos que tinham sido identificados no relatório intermédio foram resolvidos e não foram criados novos problemas estruturais.


## TESTES

![Test Coverage](https://github.com/user-attachments/assets/952c1036-90a0-4427-a283-ddc382390517)



## AUTO-AVALIAÇÃO

O trabalho foi distríbuido igualmente pelas 3 membros do grupo. Trabalhamos muito bem juntas e completámos todas as tarefas com eficiência.
Apesar de na prática termos feito coisas diferentes, todas as partes do trabalho foram realizadas com a aprovação e acompanhamento das restantes membros.

-Ariana Costa: 33,33%

-Madalena Rodrigues: 33,33%

-Rita Alves: 33,33%



