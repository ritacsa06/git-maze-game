# Labirinto

O nosso jogo é um labirinto textual implementado com Lanterna, com o objetivo de encontrar uma saída para poder avançar para o próximo nível. É single player, ou seja, só é possível ser jogado uma pessoa de cada vez. O jogo terá um total de 5 níveis. Pelo caminho, terá de colecionar moedas (disponíveis durante o labirinto), evitar inimigos e resolver charadas que bloqueiam certos percursos. 
O próximo nível só fica disponível se o jogador apanhar a totalidade das moedas e responder corretamente à charada final depois de encontrar a saída. À medida que o nível aumenta, a dificuldade também aumentará, tornando assim o jogo mais interativo e desafiador para o jogador.

Este projeto foi desenvolvido por Ariana Costa (up202404631@up.pt), Madalena Rodrigues (up202404211@up.pt) e Rita Alves (up202404218@up.pt) no âmbito da UC LDTS 2025/2026.

## FUNCIONALIDADES IMPLEMENTADAS:

Entidades principais criadas: herói, inimigos, moedas.

Ler o ficheiro do nível: o jogo carrega o labirinto a partir de level1.txt, criando paredes(#), moedas(C), o herói(@), inimigos(E) e a saída(X).

Movimento do herói:  com as setas do teclado, o jogador pode mover-se para cima, para baixo, para a esquerda e para direita.

Apanhar moedas: quando o herói passa por cima de uma moeda, esta é removida do percurso.

Colisão com inimigos: quando o herói bate contra um inimigo perde o jogo.

Colisões com paredes: o herói não consegue atravessar as paredes definidas no nível.

Input do jogador: o herói move-se de acordo com a seta que o jogador pressiona.

Output visual: o jogo mostra as paredes, moedas, o herói e os inimigos, através da GameView.

Mensagens de vitória/derrota : o jogo exibe no terminal "GAME OVER!" ao perder e "YOU WIN!" ao completar o nível.



![funcionalidades implementadas](https://github.com/user-attachments/assets/938ca23b-947a-4401-b6e6-28b6ab27d134)

(vídeo ilustrativo de algumas funcionalidades implementadas no jogo)




## FUNCIONALIDADES PLANEADAS:

Movimento dos inimigos: os inimigos vão apresentar um movimento perpétuo de cima/baixo ou de esquerda/direita.


![Enimigos a mover-se](https://i.picasion.com/pic92/cd7e8931a0761db2b81c972ecf588ef8.gif)



Condição de saída: o jogador só consegue sair do labirinto após apanhar todas as moedas e responder à charada final.

Adicionar múltiplos níveis: serão adicionados novos níveis (como level2.txt e level3.txt) que serão carregados sequencialmente.

Mostrar pontuação: no ecrã haverá um contador em percentagem das moedas recolhidas pelo jogador.

![coins_counter](https://github.com/user-attachments/assets/4337b9dc-42d2-4bea-9678-b54ee2cdc265)


Menu inicial e outputs face ao desempenho do jogador: existirá um menu inicial com as opções de iniciar o jogo ou sair do jogo, e duas mensagens escritas no ecrã, uma para quando o jogador perde e outra para quando o jogador ganha; as duas últimas também terão botões interativos que permitem tentar de novo o nível e sair do jogo ou repeti-lo, respetivamente. 

![menu](https://github.com/user-attachments/assets/95e23c20-2a18-496e-b9f5-ecef3b9b1d41)



## DESIGN:

### MVC
Como Gerar os Relatórios de Teste Rapidamente (Java/Maven)Para obter rapidamente os relatórios de Cobertura de Código (JaCoCo) e Testes de Mutação (PIT), se o seu projeto for em Java e utilizar o Maven, a maneira mais rápida é seguir estes passos e adicionar os plugins necessários ao seu ficheiro pom.xml.1. 📊 Cobertura de Código com JaCoCoO JaCoCo é o plugin mais comum para gerar relatórios de cobertura em projetos Maven.Passo a Passo Rápido:Adicionar o Plugin JaCoCo: Certifique-se de que o plugin JaCoCo está no seu pom.xml (dentro da secção <build>).Dica: O objetivo principal aqui é a secção <reportSet> que gera o relatório HTML.Correr os Testes e Gerar o Relatório: Abra a linha de comandos na pasta raiz do seu projeto e execute o comando:Bashmvn clean verify jacoco:report
verify executa os testes unitários.jacoco:report gera o relatório HTML a partir do que foi executado.Obter a Captura de Ecrã:O relatório será gerado na pasta: target/site/jacoco/index.html.Abra esse ficheiro no seu browser.Tire uma captura de ecrã do sumário (index.html) para preencher a secção Cobertura de Código.2. 🧬 Testes de Mutação com PIT (Program-Infection Testing)O PIT é a ferramenta padrão em Java para testes de mutação.Passo a Passo Rápido:Adicionar o Plugin PIT: Adicione o plugin PIT ao seu pom.xml (na secção <build> ou <reporting>).Correr os Testes de Mutação: Na linha de comandos, execute:Bashmvn org.pitest:pitest-maven:mutationCoverage
Este comando irá correr os seus testes, inserir os mutantes, e determinar quais foram "mortos". Atenção: Pode demorar mais tempo do que a execução normal dos testes.Obter o Link para o Relatório:O relatório final será gerado na pasta: target/pit-reports/YYYYMMDDHHMM/index.html (onde YYYYMMDDHHMM é a data/hora da execução).Abra o index.html. O Mutation Score estará no topo.Para obter um link, a forma mais simples é colocar toda a pasta pit-reports no seu repositório GitHub e usar o link direto para o ficheiro index.html na vista do GitHub, ou publicar no GitHub Pages se souber como configurar rapidamente.🛠️ Como Preencher o seu RelatórioAssim que tiver os resultados, preencha o seu modelo:SecçãoOnde encontrar o valorScreenshot of coverage reportA imagem tirada do target/site/jacoco/index.html.[XX]% em linhas de códigoValor de Instruction/Line Coverage do JaCoCo.[YY]% em branchesValor de Branch Coverage do JaCoCo.Link to mutation testing reportO link para o ficheiro index.html na pasta target/pit-reports/.[ZZ]%O Mutation Score do relatório PIT.Exemplo de Redação Final:A cobertura total do projeto é de 87% em linhas de código e 80% em branches (ramificações). Este resultado indica que a maioria da lógica essencial está coberta pelos testes.O Mutation Score (Taxa de Morte de Mutantes) alcançado foi de 92%, o que demonstra que os testes são robustos e capazes de identificar a maioria dos erros introduzidos no código.Precisa de ajuda para encontrar o código exato do pom.xml para incluir o JaCoCo e o PIT, ou quer que eu crie um snippet para adicionar ao seu relatório final?
**Contexto do problema**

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

-[Model](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/Model.java
)

-[Arena](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/Arena.java)

-[Hero](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/entities/Hero.java
)

-[Enemy](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/entities/Enemy.java
)

-[Coins](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/entities/Coins.java
)

-[Position](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/entities/Position.java
)

-[Entity](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/160c78c24f7c1fae00a52b47646b69618952bc46/src/main/java/model/entities/Entity.java
)

-[ArenaFactory](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/ArenaFactory.java)

-[ArenaLoader](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/ArenaLoader.java)


VIEW(V)

-[GameView](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/ec781f021689b459cf956bc28a5746ca64996ca0/src/main/java/view/GameView.java
)


CONTROLLER(C)

-[Controller](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/ec781f021689b459cf956bc28a5746ca64996ca0/src/main/java/control/Controller.java
)


Arranque

-[Application](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/ec781f021689b459cf956bc28a5746ca64996ca0/src/main/java/Application.java
)



(Nota: o UML contém os dois Design Patterns implementados e está contido no final desta seccção)


**Consequências**

O uso do design pattern MVC permitiu  o seguinte:

Cada classe tem uma função clara: o Model trata da lógica do jogo, o GameView desenha tudo no ecrã, e o Controller processa as teclas que o jogador pressiona. Isto torna o código mais fácil de entender porque cada ficheiro tem um propósito específico.

Podemos testar as partes separadamente: podemos testar, por exemplo,  se as colisões funcionam bem no Model sem precisar de abrir uma janela gráfica. 

Código mais organizado e fácil de manter: quando queremos adicionar uma nova funcionalidade, sabemos exatamente onde a adicionar - se for uma regra do jogo é no Model,  se for mudar a posição de algo é no GameView, se for para adicionar um novo comando de teclado é no Controller.

Mesmo assim haverá:

Mais ficheiros para gerir: em vez de termos tudo num ficheiro Game.java, agora temos Model.java, GameView.java, Controller.java, Application.java, mais todas as classes das entidades. 

Contudo, neste projeto, este aspeto menos positivo compensa face a todos os outros.


### Factory Method

**Contexto do problema**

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

-[Model](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/ba7695bf66875b5bd8c1b3922c9983d01e1ce5ad/src/main/java/model/Model.java)

-[ArenaFactory](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/ArenaFactory.java)

-[Arena](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/Arena.java)

-[ArenaLoader](https://github.com/FEUP-LDTS-2025/project-t17g07/blob/f77fd3a953e640b008836fa069fe5dd2f1956d4e/src/main/java/model/arena/ArenaLoader.java)


(Nota: o UML contém os dois Design Patterns implementados e está contido no final desta seccção)


**Consequências**

O uso do design pattern Factory Method permitiu o seguinte:

Código Mais Limpo: a classe Model deixou de ter um código gigante de leitura de ficheiros; cada classe agora só faz uma coisa o que torna o código mais fácil de entender porque cada ficheiro tem um propósito específico.

Mais flexível: se se quiser que o mapa seja lido de um ficheiro que não seja .txt, só é preciso de mudar o ArenaLoader; o Model e o resto do código ficam a funcionar na mesma.

Mais Fácil de Testar: é possível testar se a ArenaFactory coloca as entidades corretamente sem ter que inicializar o jogo todo no Model.

Mesmo assim haverá:

Mais Classes: foi preciso adicionar duas novas classes (Arena Loader e Arena Factory), o projeto fica com mais ficheiros. 

Contudo, este aspeto compensa os outros.

### UML (MVC e Factory Method)

![UML](https://github.com/user-attachments/assets/b64dfd4f-786d-4674-8814-f079d47bc681)


## CODING SMELLS

**1.** Nomenclatura Inconsistente: 

A classe principal Model, está dentro de uma pasta model (package model). Isto torna o nome da classe redundante e âmbiguo, porque viola o princípio de clareza: estamos a dizer a mesma coisa duas vezes. No futuro, para resolver isto, a classe Model deve ser renomeada.


**2.** Responsabilidade Excessiva:

Mesmo depois de usarmos o Factory Method para simplificar, a classe Model ainda está a fazer demasiadas coisas. Ela não só gere o estado do jogo, como também é responsável por toda a lógica de colisão, verificação de limites e recolha de moedas (canMove, checkCoins, checkEnemyCollision). Se tivermos de adicionar novas features, vamos ter sempre de mexer nesta classe. Para resolver isto, vamos criar classes especializadas dentro da pasta model, por exemplo, uma CollisionDetector que só trata das colisões, e o Model apenas a usa.


**3.** Acoplamento Forte:

A classe Controller está demasiada acoplada aos detalhes de implementação do Model, ou seja, o Controller tem conhecimento da lógica do jogo que apenas deveria ser conhecido pelo Model.Para além disso, o Controller tem lógica de apresentação que deveria estar contemplada no view. Para resolver este problema, o Controller deve ser simplificado para apenas receber o input e incumbir a apresentação totalmente à classe View, garantindo que o Model é o único a conhecer e a gerir as regras do jogo.


**4.** Game Loop Mal Implementado:

O game loop no método start() do Controller está a misturar várias responsabilidades num único método muito extenso. Este método tornará dificil o restante desenvolvimento do jogo, como quando quisermos adicionar estados ao mesmo (ex:menu,pausa, game over screen). A solução será implementar um game loop estruturado com fases claras ou até mesmo usar o design pattern State para gerir diferentes estados do jogo.


## TESTES

<img width="1604" height="419" alt="testes" src="https://github.com/user-attachments/assets/cba8b80f-1b35-48dc-aa16-be5c7ef9e41d" />


<img width="889" height="525" alt="testes2" src="https://github.com/user-attachments/assets/6443f77f-6e16-4019-ab60-37956c63dc86" />



## AUTO-AVALIAÇÃO

O trabalho foi distríbuido igualmente pelas 3 membros do grupo. Trabalhamos muito bem juntas e completámos todas as tarefas com eficiência.
Apesar de na prática termos feito coisas diferentes, todas as partes do trabalho foram realizadas com a aprovação e acompanhamento das restantes membros.

-Ariana Costa: 33,33%

-Madalena Rodrigues: 33,33%

-Rita Alves: 33,33%



