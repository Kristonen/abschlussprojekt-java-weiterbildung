package de.projectgame.components;
import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.physics.PhysicsComponent;
import de.projectgame.EntityType;
import de.projectgame.player.PlayerComponent;
import javafx.geometry.Point2D;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

import static com.almasb.fxgl.dsl.FXGL.*;

/**
 * Komponente, die den Input des Spielers handhaben soll.
 */
public class InputComponent extends Component {
    private double speed;
    /** Konstruktor der eine Methode für das Initialisieren der Inputs aufruft*/
    public InputComponent(){
        speed = 2;
        initInput();
    }
    /** Initialisiert die Inputs:
     * W -> Bewegung nach Oben
     * D -> Bewegung nach Rechts
     * S -> Bewegung nach Unten
     * A -> Bewegung nach Links
     * SPACE -> Schießen*/
    public void initInput(){
        //region Physics
//        onKey(KeyCode.W, () -> getGameWorld()
//                .getSingleton(EntityType.PLAYER)
//                .getComponent(PhysicsComponent.class)
//                .setVelocityY(-200));
//        onKey(KeyCode.S, () -> getGameWorld()
//                .getSingleton(EntityType.PLAYER)
//                .getComponent(PhysicsComponent.class)
//                .setVelocityY(200));
//        onKey(KeyCode.D, () -> getGameWorld()
//                .getSingleton(EntityType.PLAYER)
//                .getComponent(PhysicsComponent.class)
//                .setVelocityX(200));
//        onKey(KeyCode.A, () -> getGameWorld()
//                .getSingleton(EntityType.PLAYER)
//                .getComponent(PhysicsComponent.class)
//                .setVelocityX(-200));
        //endregion
        onKey(KeyCode.W, () -> getGameWorld()
                .getSingleton(EntityType.PLAYER)
                .translate(new Point2D(0, -speed).normalize()));
        onKey(KeyCode.S, () -> getGameWorld()
                .getSingleton(EntityType.PLAYER)
                .translate(new Point2D(0, speed).normalize()));
        onKey(KeyCode.A, () -> getGameWorld()
                .getSingleton(EntityType.PLAYER)
                .translate(new Point2D(-speed, 0).normalize()));
        onKey(KeyCode.D, () -> getGameWorld()
                .getSingleton(EntityType.PLAYER)
                .translate(new Point2D(speed, 0).normalize()));

        onKey(KeyCode.SPACE, () -> getGameWorld()
                .getSingleton(EntityType.PLAYER)
                .getComponent(PlayerComponent.class)
                .shoot());
    }
    /** Getter fyr die Geschwindigkeit*/
    public double getSpeed() {
        return speed;
    }
    /** Setter für die Geschwindigkeit*/
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
