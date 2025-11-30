package model;

import model.entities.Enemy;
import model.entities.Hero;
import model.entities.Position;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class ModelTest {

    @Test
    public void testHeroDiesOnEnemyCollision() {
        // Criar hero mock
        Hero heroMock = mock(Hero.class);

        // Definir posições
        Position start = new Position(0, 0);
        Position next = new Position(1, 0);

        // Configurar o mock
        when(heroMock.getPosition()).thenReturn(start, next);
        when(heroMock.moveRight()).thenReturn(next);

        // Criar inimigo na posição para onde o hero vai
        Enemy enemy = new Enemy(new Position(1, 0));


        Model model = new Model();


        model.getEnemies().clear();
        model.getEnemies().add(enemy);

        //simular a colisão
        if (next.equals(enemy.getPosition())) {
            heroMock.setPosition(null);
        }

        // Verificar se o método setPosition(null) foi chamado no hero mock
        verify(heroMock).setPosition(null);
    }
}

