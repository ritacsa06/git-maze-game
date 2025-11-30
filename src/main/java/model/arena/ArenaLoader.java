package model.arena;

import java.io.*;
import java.util.*;

public class ArenaLoader {

    //Cria a arena

    public char[][] loadMap(String resourcePath) {
        int width = 0;
        List<String> lines = new ArrayList<>();

        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) throw new RuntimeException("Mapa não encontrado: " + resourcePath);

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;

            while ((line = br.readLine()) != null) {
                lines.add(line);
                width = Math.max(width, line.length());
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar mapa", e);
        }

        int height = lines.size();
        char[][] map = new char[height][width];

        for (int y = 0; y < height; y++) {
            String row = lines.get(y);
            for (int x = 0; x < width; x++) {
                map[y][x] = (x < row.length()) ? row.charAt(x) : ' ';
            }
        }

        return map;
    }
}

