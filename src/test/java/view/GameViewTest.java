package view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import model.Model;
import model.entities.Coins;
import model.entities.Enemy;
import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class GameViewTest {

    @Test
    void draw_rendersHudAndEntitiesAtExpectedPositions_whenMapFitsScreen() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(10, 10));

        Model model = mock(Model.class);

        char[][] map = new char[][]{
                "#  ".toCharArray(),
                "   ".toCharArray(),
                "   ".toCharArray()
        };
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(1);
        when(model.getCoinsTotal()).thenReturn(3);
        when(model.getLevelNumber()).thenReturn(2);

        Hero hero = new Hero(new Position(1, 1));
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of(new Coins(new Position(2, 1))));
        when(model.getEnemies()).thenReturn(List.of(new Enemy(new Position(1, 2), null)));
        when(model.getExit()).thenReturn(new Position(2, 2));

        GameView view = new GameView(screen);
        view.draw(model);

        verify(g).putString(1, 0, "Coins: 1/3   Level: 2");

        // offsets: X=3, Y=4 (explicação do teste anterior)
        verify(g).putString(3, 4, "#"); // wall at (0,0)
        verify(g).putString(4, 5, "@"); // hero (1,1)
        verify(g).putString(5, 5, "C"); // coin (2,1)
        verify(g).putString(4, 6, "E"); // enemy (1,2)
        verify(g).putString(5, 6, "X"); // exit (2,2)

        verify(screen, atLeastOnce()).refresh();
    }

    @Test
    void draw_doesNotCrash_whenHeroIsDead_andStillDrawsHud() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(10, 10));

        Model model = mock(Model.class);

        char[][] map = new char[][]{
                "   ".toCharArray(),
                "   ".toCharArray(),
                "   ".toCharArray()
        };
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        Hero hero = new Hero(new Position(1, 1));
        hero.setPosition(null);
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(2, 2));

        GameView view = new GameView(screen);
        view.draw(model);

        verify(g).putString(1, 0, "Coins: 0/0   Level: 1");
        verify(screen, atLeastOnce()).refresh();
    }

    @Test
    void draw_showingRiddle_writesRiddleOverlay() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));

        Model realModel = new Model(); // tem riddle real
        GameView view = new GameView(screen);

        view.draw(realModel, true, "abc");

        verify(g, atLeastOnce()).putString(anyInt(), anyInt(), contains("=== RIDDLE ==="));
        verify(screen, atLeastOnce()).refresh();
    }

    // ✅ NOVO: mapa não cabe -> entra no ramo fitsX=false e usa camX + screenOffsetX=0
    @Test
    void draw_usesCameraWhenMapDoesNotFitX() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        // ecrã pequeno para forçar scroll horizontal
        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(5, 6)); // cols=5, rows=6

        Model model = mock(Model.class);

        // mapa 3 linhas x 10 colunas (mapWidth=10 > viewWidth=5) => fitsX=false
        char[][] map = new char[3][10];
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 10; x++) map[y][x] = ' ';
        }
        map[1][9] = '#'; // uma parede no extremo direito (x=9,y=1)
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        // hero perto do fim para deslocar câmara
        Hero hero = new Hero(new Position(8, 1));
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(0, 0));

        GameView view = new GameView(screen);
        view.draw(model);

        // Calcula o esperado:
        // viewWidth=5, mapWidth=10 => fitsX=false
        // camX = anchorX - viewWidth/2 = 8 - 2 = 6 (clamp 0..5 -> fica 5? espera: mapWidth-viewWidth=5)
        // camX = min(6,5) = 5
        // Logo wx = camX + sx => wx = 5..9 aparecem
        //
        // A parede está em wx=9, wy=1 -> sx = 9-5 = 4
        // dy = sy + HUD_HEIGHT, e fitsY? mapHeight=3, viewHeight=rows-1=5 => fitsY=true
        // Como fitsY=true e fitsX=false, o teu código usa (fitsX || fitsY) => true, então dx=screenOffsetX+sx
        // screenOffsetX=0 (fitsX=false)
        // screenOffsetY = HUD_HEIGHT + (viewHeight-mapHeight)/2 = 1 + (5-3)/2 = 2
        // wy=1 => sy=1, dy=screenOffsetY+sy = 3
        //
        // Portanto parede desenhada em (dx=4, dy=3)
        verify(g, atLeastOnce()).putString(4, 3, "#");

        verify(screen, atLeastOnce()).refresh();
    }
    @Test
    void draw_usesCameraWhenMapDoesNotFitY() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        // força scroll vertical
        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(8, 4)); // rows=4 => viewHeight=3

        Model model = mock(Model.class);

        // mapa 10x4 (altura 10 > viewHeight 3) => fitsY=false
        char[][] map = new char[10][4];
        for (int y = 0; y < 10; y++)
            for (int x = 0; x < 4; x++)
                map[y][x] = ' ';

        // parede lá em baixo para só aparecer quando camY mexe
        map[9][1] = '#';
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        Hero hero = new Hero(new Position(1, 8)); // perto do fundo
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(0, 0));

        GameView view = new GameView(screen);
        view.draw(model);

        // Queremos garantir que a parede do y=9 entrou na viewport => tem de aparecer como "#"
        verify(g, atLeastOnce()).putString(anyInt(), anyInt(), eq("#"));
        verify(screen, atLeastOnce()).refresh();
    }
    @Test
    void draw_drawsAllVisibleWalls_exactCount() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(10, 10));

        Model model = mock(Model.class);

        // mapa 3x3 com 2 paredes
        char[][] map = new char[][]{
                "# #".toCharArray(),
                "   ".toCharArray(),
                "   ".toCharArray()
        };
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        when(model.getHero()).thenReturn(new Hero(new Position(1, 1)));
        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(2, 2));

        GameView view = new GameView(screen);
        view.draw(model);

        // exatamente 2 walls "#"
        verify(g, times(2)).putString(anyInt(), anyInt(), eq("#"));
        verify(screen, atLeastOnce()).refresh();
    }
    @Test
    void close_callsScreenClose() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);
        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(10, 10));

        GameView view = new GameView(screen);
        view.close();

        verify(screen, times(1)).close();
    }

    @Test
    void draw_clearsViewport_drawsLotsOfSpaces() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(8, 6)); // viewHeight = 5

        Model model = mock(Model.class);

        // mapa pequeno para fitsX=true fitsY=true (usa offsets e itera viewWidth*viewHeight)
        char[][] map = new char[][]{
                "   ".toCharArray(),
                "   ".toCharArray(),
                "   ".toCharArray()
        };
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        when(model.getHero()).thenReturn(new Hero(new Position(1, 1)));
        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(2, 2));

        GameView view = new GameView(screen);
        view.draw(model);

        // O loop faz "graphics.putString(dx,dy," ")" para MUITAS células.
        // Se o PIT remover/alterar isto, morre aqui.
        verify(g, atLeast(20)).putString(anyInt(), anyInt(), eq(" "));
        verify(screen, atLeastOnce()).refresh();
    }

    // ✅ fitsX=true fitsY=false (scroll vertical) com ASSERTS EXATOS
    @Test
    void draw_whenFitsXButNotFitsY_positionsAreCorrect() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        // cols grandes, rows pequenas -> fitsX=true, fitsY=false
        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(12, 4)); // viewHeight=3

        Model model = mock(Model.class);

        // mapa 10x3 (altura 10, largura 3)
        char[][] map = new char[10][3];
        for (int y = 0; y < 10; y++)
            for (int x = 0; x < 3; x++)
                map[y][x] = ' ';

        // parede em (1,9) no fundo
        map[9][1] = '#';
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        // hero perto do fundo para mover camY
        Hero hero = new Hero(new Position(1, 8));
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(0, 0));

        GameView view = new GameView(screen);
        view.draw(model);

        // Calcula esperado:
        // viewWidth=12, mapWidth=3 => fitsX=true => screenOffsetX=(12-3)/2=4
        // viewHeight=3, mapHeight=10 => fitsY=false => camY = anchorY - viewHeight/2 = 8 - 1 = 7
        // clamp: mapHeight-viewHeight = 7 => camY=min(7,7)=7
        //
        // parede (x=1,y=9):
        // sx = x - camX (camX=0) = 1
        // sy = y - camY = 9-7 = 2
        // dx (fitsX=true) = screenOffsetX + x = 4 + 1 = 5
        // dy (fitsY=false) = sy + HUD_HEIGHT = 2 + 1 = 3
        verify(g, atLeastOnce()).putString(5, 3, "#");

        verify(screen, atLeastOnce()).refresh();
    }

    // ✅ fitsX=false fitsY=false (scroll nos dois) com ASSERT EXATO
    @Test
    void draw_whenNotFitsXAndNotFitsY_cameraAndCoordsCorrect() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(5, 4)); // viewWidth=5, viewHeight=3

        Model model = mock(Model.class);

        // mapa 10x10
        char[][] map = new char[10][10];
        for (int y = 0; y < 10; y++)
            for (int x = 0; x < 10; x++)
                map[y][x] = ' ';

        // parede no canto (9,9)
        map[9][9] = '#';
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        // hero perto do canto para puxar camX e camY
        Hero hero = new Hero(new Position(8, 8));
        when(model.getHero()).thenReturn(hero);

        when(model.getCoins()).thenReturn(List.of());
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(0, 0));

        GameView view = new GameView(screen);
        view.draw(model);

        // Esperado:
        // fitsX=false => camX = 8 - (5/2=2) = 6, clamp max=5 => camX=5
        // fitsY=false => camY = 8 - (3/2=1) = 7, clamp max=7 => camY=7
        //
        // parede (9,9):
        // sx = 9 - 5 = 4
        // sy = 9 - 7 = 2
        // Como fitsX||fitsY = false||false = false, dx = sx = 4
        // dy = sy + HUD_HEIGHT = 2 + 1 = 3
        verify(g, atLeastOnce()).putString(4, 3, "#");

        verify(screen, atLeastOnce()).refresh();
    }

    // ✅ NOVO: drawChar deve NÃO desenhar quando fora do ecrã (mata mutants do if final)
    @Test
    void draw_doesNotDrawEntityOutsideVisibleArea() throws IOException {
        Screen screen = mock(Screen.class);
        TextGraphics g = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(g);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(5, 5)); // pequeno

        Model model = mock(Model.class);

        // mapa grande para forçar camera
        char[][] map = new char[20][20];
        for (int y = 0; y < 20; y++) {
            for (int x = 0; x < 20; x++) map[y][x] = ' ';
        }
        when(model.getMap()).thenReturn(map);

        when(model.getCoinsCollected()).thenReturn(0);
        when(model.getCoinsTotal()).thenReturn(0);
        when(model.getLevelNumber()).thenReturn(1);

        // hero num canto para camX=0 camY=0
        Hero hero = new Hero(new Position(0, 0));
        when(model.getHero()).thenReturn(hero);

        // mete um coin MUITO longe, deve ficar fora da viewport e não ser desenhada
        when(model.getCoins()).thenReturn(List.of(new Coins(new Position(19, 19))));
        when(model.getEnemies()).thenReturn(List.of());
        when(model.getExit()).thenReturn(new Position(0, 0));

        GameView view = new GameView(screen);
        view.draw(model);

        // não deve desenhar "C" em lado nenhum (o loop coins chama drawChar mas o if final bloqueia)
        verify(g, never()).putString(anyInt(), anyInt(), eq("C"));
        verify(screen, atLeastOnce()).refresh();
    }
}
