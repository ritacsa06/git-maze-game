package model;

import java.io.BufferedReader; // classes da biblioteca standard da java para ler ficheiros
import java.io.IOException;    // sao precisas para ler .txt dos niveis
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Model {
    private char[][] map;      // cada map[y][x] do labirinto é um simbolo do labirinto, tipo #, @, etc
    private int width;         // largura e altura do mapa
    private int height;

    private Hero hero;
    private Position exit;

    public Model() {
        loadMap("/level1.txt");     // lê o ficheiro dentro de resources
        initializeEntities();       // percorre o mapa para ver onde está a posição inicial de hero e a saída
    }

    // Carregar Mapa
    private void loadMap(String resourcePath) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Mapa não encontrado: " + resourcePath);
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            List<String> lines = new ArrayList<>();
            String line;

            // guardar todas as linhas e descobrir altura e largura máximas
            while ((line = br.readLine()) != null) {
                lines.add(line);
                width = Math.max(width, line.length());
            }

            height = lines.size();
            map = new char[height][width];

            // copiar as linhas para o array 2D, preenchendo o resto com espaços
            for (int y = 0; y < height; y++) {
                String row = lines.get(y);
                for (int x = 0; x < width; x++) {
                    if (x < row.length()) {
                        map[y][x] = row.charAt(x);
                    } else {
                        map[y][x] = ' '; // fora do texto -> vazio
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar o mapa", e);
        }
    }

    // Criar entidades
    private void initializeEntities() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                char c = map[y][x];

                if (c == '@') {
                    hero = new Hero(new Position(x, y));
                    map[y][x] = ' '; // tira o @ do mapa, o hero é desenhado à parte
                }

                if (c == 'X') {
                    exit = new Position(x, y);
                    map[y][x] = ' '; // tira o X do mapa, só guardamos a posição
                }
            }
        }
    }

    public Hero getHero() {
        return hero;
    }

    public Position getExit() {
        return exit;
    }

    public char[][] getMap() {
        return map;
    }

    // movimento
    public void moveHeroUp()    { tryMove(hero.moveUp()); }
    public void moveHeroDown()  { tryMove(hero.moveDown()); }
    public void moveHeroLeft()  { tryMove(hero.moveLeft()); }
    public void moveHeroRight() { tryMove(hero.moveRight()); }

    private void tryMove(Position next) {
        if (canMove(next)) {
            hero.setPosition(next);
        }
    }

    // Verificar paredes
    private boolean canMove(Position p) {
        int x = p.getX();
        int y = p.getY();

        // fora dos limites
        if (x < 0 || y < 0 || x >= width || y >= height)
            return false;

        // parede
        if (map[y][x] == '#')
            return false;

        return true;
    }

    // Vitória
    public boolean hasWon() {
        return hero.getPosition().equals(exit);
    }
}
