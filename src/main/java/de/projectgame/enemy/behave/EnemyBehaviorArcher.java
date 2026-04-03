package de.projectgame.enemy.behave;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.components.ShootingComponent;
import de.projectgame.enemy.EnemyComponent;
import javafx.geometry.Point2D;

/**
 * Fernkampf-Verhalten
 * <pre>
 *     <h2>WICHTIG</h2>
 *     <b>Gegner sollte über eine ShooterComponent verfügen</b>
 *
 *     Im Grunde sind Gegner mit einem Fernkampf-Verhalten genau das, was man sich plumb drunter
 *     vorstellt. Sie laufen Richtung-Spieler und ab einer bestimmten Distanz, fangen diese
 *     an mit Fernkampf-Angriffen den Spieler zu attackieren.
 *
 *     TODO Die ShooterComponent muss noch stark angepasst werden (z.B. Kugeln vernichten)
 * </pre>
 */
public class EnemyBehaviorArcher implements EnemyBehavior{
    /** Minimale Distanz zwischen Spieler und Gegner*/
    private double minimumDistance;
    /** Konstruktor, der die minimale Distanz zwischen Spieler und Gegner setzt*/
    public EnemyBehaviorArcher(double minimumDistance){
        this.minimumDistance = minimumDistance;
    }
    /** Lässt den Gegner richtung Spieler bewegen. Wenn die minimale Distanz erreicht wurde, bleibt
     * der Gegner stehen und schießt auf den Spieler.*/
    @Override
    public void behave(EnemyComponent enemy) {
        Entity player = FXGL.geto("player");

        Point2D positionPlayer = player.getPosition();
        Point2D positionEnemy = enemy.getEntity().getPosition();
        if(positionEnemy.distance(positionPlayer) <= minimumDistance){
            //Shoot
            ShootingComponent shootingComponent = enemy.getEntity().getComponent(ShootingComponent.class);
            shootingComponent.shoot(enemy.getEntity());
        } else{
            Point2D direction = positionPlayer.subtract(enemy.getEntity().getCenter()).normalize();
            enemy.getEntity().translateX(direction.getX());
            enemy.getEntity().translateY(direction.getY());
        }

    }
}
