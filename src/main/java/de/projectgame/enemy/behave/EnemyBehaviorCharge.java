package de.projectgame.enemy.behave;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.enemy.EnemyComponent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Point2D;
import javafx.util.Duration;
/**
 * Charge-Verhalten
 * <pre>
 *     Gegner mit einem Charge-Verhalten gehen immer Richtung Spieler, bis zu einer bestimmten
 *     Distanz. Danach bleiben diese stehen für eine Zeitlang (wird selber festgelegt) und
 *     rennen sehr schnell auf die Position zu wo der Spieler sich befand, als der Gegner stehen
 *     blieb.
 * </pre>
 * */
public class EnemyBehaviorCharge implements EnemyBehavior{
    /** Minaimale Distanz zwischen Gegner und Spieler*/
    private double minimumDistance;
    /** Zeit bis der Gegner losrennt*/
    private double timeToCharge;
    /** Geschwindigkeit des Charges vom Gegner*/
    private double chargeSpeed;
    /** Timer fyrs warten, bis der Geggner einen neuen Charge beginnen kann*/
    private Timeline wait;
    /** Ob der Gegner überhaupt einen Charge-Starten darf*/
    private boolean canCharge;
    /** Ob der Gegner grad dabei ist zu Chargen*/
    private boolean charging;
    /** Position auf die der Gegner hin rennt*/
    private Point2D chargingPosition;
    /** Konstruktor der alle wichtigen Attribute setzt und den Timer fürs warten erstellt*/
    public EnemyBehaviorCharge(double minimumDistance, double timeToCharge, double waitingTime, double chargeSpeed) {
        this.minimumDistance = minimumDistance;
        this.timeToCharge = timeToCharge;
        this.chargeSpeed = chargeSpeed;
        canCharge = true;
        charging = false;
        this.wait = new Timeline(new KeyFrame(Duration.seconds(waitingTime), event ->{
            canCharge = true;
        }));
    }
    /** Hier wird wie in der Beschreibung der Klasse das Verhalten dargestellt
     * 1. Gegner läuft zum Spieler, bis die minimale Distanz erreicht wurde
     * 2. Gegner merkt sich die Position vom Spieler und fängt den Charge an
     * 3. Nachdem der Charge aufgeladen ist, rennt der Gegner zur gemerkten Position
     * 4. Gegner wartet kurz und startet entweder einen neuen Charge oder läuft zum Spieler*/
    @Override
    public void behave(EnemyComponent enemy) {

        Entity player = FXGL.geto("player");
        Point2D positionPlayer = player.getPosition();
        Point2D positionEnemy = enemy.getEntity().getPosition();
        double distanceToPlayer = positionEnemy.distance(positionPlayer);
        boolean enemyIsNear = distanceToPlayer <= minimumDistance;

        if(charging){
            Point2D direction = chargingPosition.subtract(positionEnemy).normalize();
            enemy.getEntity().translateX(direction.getX() * chargeSpeed);
            enemy.getEntity().translateY(direction.getY() * chargeSpeed);
            setCharging(chargingPosition.distance(positionEnemy) > 10);
        }

        if(enemyIsNear && canCharge){
            canCharge = false;
            chargingPosition = positionPlayer;
            Timeline charging = new Timeline(new KeyFrame(Duration.seconds(timeToCharge), event ->{
                setCharging(true);
            }));
            charging.play();
        } else if (!enemyIsNear && canCharge) {
            Point2D direction = positionPlayer.subtract(positionEnemy).normalize();
            enemy.getEntity().translateX(direction.getX());
            enemy.getEntity().translateY(direction.getY());
        }


    }
    /** Setter ob der Gegner grad dabei ist zu Chargen*/
    public void setCharging(boolean charging) {
        if(!charging){
            wait.play();
        }
        this.charging = charging;
    }
}
