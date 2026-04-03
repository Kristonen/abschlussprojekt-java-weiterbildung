package de.projectgame.enemy;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.enemy.behave.EnemyBehavior;
import javafx.geometry.Point2D;

/**
 * Komponente, die Entities bekommen, die sich wie Gegner verhalten sollen.
 */
public class EnemyComponent extends Component {
    /** Spieler, damit die Komponente zugreifen kann, z.B. zum Verfolgen des Spielers*/
    private Entity player;
    /** Richtung, in die der Gegner schauen oder laufen soll*/
    private Point2D direction;
    /** Geschindigkeit des Gegners*/
    private double speed;
    /** Schaden des Gegners TODO Soll auch mit der AttackComponent berreichert werden*/
    private double damage;
    /** Verantwortlicher Spawner für den Gegner*/
    private SpawnerComponent spawner;
    /** Wie sich der Gegner verhält*/
    private EnemyBehavior behavior;
    /** Kosntruktor, der den Schaden des Gegners bestimmt.
     * Dazu wird noch den Attributen 'player' und 'speed' einen Wert gegeben.*/
    public EnemyComponent(double speed, EnemyBehavior behavior){
        this.damage = damage;
        player = FXGL.geto("player");
        this.speed = speed;
        this.behavior = behavior;
    }
    /** Per Frame, Gegner bewegt sich nur stumpf auf Spieler zu TODO Verhaltensmuster nach Strategy-Pattern*/
    @Override
    public void onUpdate(double tpf) {
        behavior.behave(this);
    }
    /** Getter für den Schaden*/
    public double getDamage() {
        return damage;
    }
    /** Setter für den Spawner*/
    public void setSpawner(SpawnerComponent spawner) {
        this.spawner = spawner;
    }
    /** Getter für den Spawner*/
    public SpawnerComponent getSpawner() {
        return spawner;
    }
    /** Getter für die Geschwindigkeit des Gegners*/
    public double getSpeed() {
        return speed;
    }
}
