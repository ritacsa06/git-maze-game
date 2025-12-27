package model;

import model.arena.ArenaLoader;
import model.levels.Level1;
import model.levels.Level2;
import model.levels.Level3;
import model.levels.Level4;
import model.levels.Level5;
import model.levels.LevelStrategy;
import model.riddle.Riddle;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class LevelsTest {

    private final LevelStrategy[] levels = new LevelStrategy[] {
            new Level1(),
            new Level2(),
            new Level3(),
            new Level4(),
            new Level5()
    };

    @Test
    void eachLevel_hasValidMapPath_andResourceExists() {
        for (LevelStrategy level : levels) {
            String path = level.getMapPath();

            assertNotNull(path, level.getClass().getSimpleName() + " mapPath is null");
            assertFalse(path.isBlank(), level.getClass().getSimpleName() + " mapPath is blank");


            assertTrue(path.startsWith("/"), level.getClass().getSimpleName() + " mapPath should start with '/'");
            assertTrue(path.endsWith(".txt"), level.getClass().getSimpleName() + " mapPath should end with '.txt'");


            try (InputStream is = getClass().getResourceAsStream(path)) {
                assertNotNull(is, "Resource not found for " + level.getClass().getSimpleName() + ": " + path);
            } catch (Exception e) {
                fail("Failed to open resource for " + level.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    @Test
    void eachLevel_mapLoadsWithArenaLoader() {
        ArenaLoader loader = new ArenaLoader();

        for (LevelStrategy level : levels) {
            char[][] map = loader.loadMap(level.getMapPath());
            assertNotNull(map, level.getClass().getSimpleName() + " map is null");
            assertTrue(map.length > 0, level.getClass().getSimpleName() + " map has zero height");
            assertTrue(map[0].length > 0, level.getClass().getSimpleName() + " map has zero width");
        }
    }

    @Test
    void eachLevel_hasExitConditions_andRiddle() {
        for (LevelStrategy level : levels) {
            assertNotNull(level.getExitConditions(),
                    level.getClass().getSimpleName() + " exitConditions is null");

            Riddle riddle = level.getRiddle();
            assertNotNull(riddle, level.getClass().getSimpleName() + " riddle is null");
            assertNotNull(riddle.getQuestion(), level.getClass().getSimpleName() + " riddle question is null");
            assertFalse(riddle.getQuestion().isBlank(), level.getClass().getSimpleName() + " riddle question is blank");
        }
    }

    @Test
    void levelNumbers_arePositive_andUnique() {
        Set<Integer> seen = new HashSet<>();

        for (LevelStrategy level : levels) {
            int n = level.getLevelNumber();
            assertTrue(n > 0, level.getClass().getSimpleName() + " levelNumber should be > 0");
            assertTrue(seen.add(n), "Duplicate levelNumber found: " + n);
        }
    }
}
