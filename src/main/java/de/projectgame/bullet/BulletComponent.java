package de.projectgame.bullet;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import javafx.geometry.Point2D;

/**
 * Komponente für Kugeln des Spielers, sorgt dafür das die Kugel immer Richtung der Maus geht.
 */
public class BulletComponent extends Component {
    /** Richtung die die Kugel fliegt*/
    private Point2D direction;
    /** Geschwindigkeit der Kugel*/
    private double speed;
    /** Konstruktor, der die Richtung der Kugel und ob die Kugel beim Kollidieren initialisiert*/
    public BulletComponent(double speed, Point2D direction) {
        this.direction = direction;
        this.speed = speed;
    }
    /** Per Frame*/
    @Override
    public void onUpdate(double tpf) {
        entity.translateX(direction.getX() * speed);
        entity.translateY(direction.getY() * speed);

        Entity player = FXGL.geto("player");

        if(entity.distance(player) > 900){
            entity.removeFromWorld();
        }
    }
}
