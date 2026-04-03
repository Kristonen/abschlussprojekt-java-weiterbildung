package de.projectgame.enemy.behave;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.enemy.EnemyComponent;
import javafx.geometry.Point2D;
/**
 * Plumbes Verhalten
 * <pre>
 *     Hier wird einfach nur das Verhalten beschrieben, dass ein Gegner zur Position vom Spieler laufen
 *     soll.
 * </pre>
 * */
public class EnemyBehaviorMoveToPlayer implements EnemyBehavior{
    /** Holt sich die Position vom Spieler und lässt den Gegner dorthin laufen*/
    @Override
    public void behave(EnemyComponent enemy) {
        Entity player = FXGL.geto("player");
        double playerX = player.getX() + 20.0;
        double playerY = player.getY() + 20.0;

        Point2D position = new Point2D(playerX, playerY);
        Point2D direction = position.subtract(enemy.getEntity().getCenter()).normalize();

        enemy.getEntity().translateX(direction.getX() * enemy.getSpeed());
        enemy.getEntity().translateY(direction.getY() * enemy.getSpeed());
    }
}
