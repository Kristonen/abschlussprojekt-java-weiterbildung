package de.projectgame.enemy.behave;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.ability.Ability;
import de.projectgame.components.AbilityComponent;
import de.projectgame.components.ShootingComponent;
import de.projectgame.enemy.EnemyComponent;
import javafx.geometry.Point2D;

/**
 * Magier-Verhalten
 * <pre>
 *     Das Magier-Verhalten nutzt lediglich eine Fähigkeit und hat das gleiche Verhalten wie die
 *     Logik in der EnemyBehaviorArcher-Klasse.
 *     TODO Wegen dem selben Verhalten, vielleicht durch Vererbung das verbessern
 * </pre>
 */
public class EnemyBehaviorMage implements EnemyBehavior{
    private int minimumDistance;
    public EnemyBehaviorMage(AbilityComponent abilityComponent, Ability ability, int minimumDistance){
        abilityComponent.getAbilities().add(ability);
        this.minimumDistance = minimumDistance;
    }
    @Override
    public void behave(EnemyComponent enemy) {
        Entity player = FXGL.geto("player");

        Point2D positionPlayer = player.getPosition();
        Point2D positionEnemy = enemy.getEntity().getPosition();
        if (positionEnemy.distance(positionPlayer) >= minimumDistance) {
            Point2D direction = positionPlayer.subtract(enemy.getEntity().getCenter()).normalize();
            enemy.getEntity().translateX(direction.getX());
            enemy.getEntity().translateY(direction.getY());
        }
    }
}
