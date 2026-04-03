package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import de.projectgame.EntityType;
import de.projectgame.bullet.BulletComponent;
import de.projectgame.player.PlayerComponent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.util.Duration;

import static com.almasb.fxgl.dsl.FXGLForKtKt.spawn;

/**
 * Komponente, die das Schießen vom Spieler handhaben soll
 */
public class ShootingComponent extends Component {
    /** Angriffsgeschwindigkeit des Spielers TODO Überlegung ob in AttackComponent*/
    private double attackSpeed;
    /** Ob der Spieler schießen kann*/
    private boolean canShoot;
    /** Anzahl an Geschossen*/
    private int amount;
    /** Größe der Kugel*/
    private int size;
    /** Geschwindigkeit der kugel*/
    private double speedOfBullet;
    /** Form der Kugel*/
    private Shape shape;
    /** Konstruktor, setzt die Angriffsgeschwindigkeit und das der Spieler schießen kann.*/
    public ShootingComponent(double attackSpeed, double speedOfBullet){
        this.attackSpeed = attackSpeed;
        canShoot = true;
        amount = 1;
        this.speedOfBullet = speedOfBullet;
        size = 10;
    }
    /** Kugel wird erstellt und ihr die AttackComponent vom Spieler hinzugefügt. Daraufhin wird
     * dafür gesorgt, dass der Spieler nicht mehr schießen kann und ein Timer erstellt, sobald
     * der Timer abgelaufen ist, kann der Spieler wieder schießen.
     * Kugeln werden autoamtisch nach 10 Sekunden zerstört, damit sie nicht unendlich im Nirvana
     * herumfliegen.*/
    public void shoot(Entity shooter){
        if(canShoot){
            canShoot = false;
            createBullet(shooter);
        }
    }
    /** Erstellt die zu verschiessenen Bullets, entscheidet zwischen Spieler und Gegner Projektille*/
    private void createBullet(Entity shooter) {
        if(shooter.hasComponent(PlayerComponent.class)){
            FXGL.play("shoot.wav");
            double x = shooter.getX() + 15;
            double y = shooter.getY() + 15;
            Point2D playerPosition = shooter.getCenter();
            Point2D mousePosition = FXGL.getInput().getMousePositionWorld();
            Point2D direction = mousePosition.subtract(playerPosition).normalize();
            double baseAngle = Math.atan2(direction.getY(), direction.getX());
            double spread = 30;
            double step = spread / (amount - 1);
            double start = baseAngle - Math.toRadians(spread/2.0);

            if(amount == 1){
                Entity bullet = FXGL.entityBuilder()
                        .at(x, y)
                        .type(EntityType.PLAYER_BULLET)
                        .view(new Rectangle(size, size))
                        .bbox(new HitBox(BoundingShape.box(size, size)))
                        .with(new CollidableComponent(true))
                        .with(new BulletComponent(speedOfBullet, direction))
                        .buildAndAttach();
                bullet.addComponent(shooter.getComponent(AttackComponent.class));
//                bullet.getComponent(BulletComponent.class).setDirection(direction);
//                FXGL.runOnce(() -> bullet.removeFromWorld(), Duration.seconds(10));
            } else{
                for (int i = 0; i < amount; i++) {
                    double angle = start + Math.toRadians(step * i);
                    double dx = Math.cos(angle);
                    double dy = Math.sin(angle);

                    Point2D bulletDirection = new Point2D(dx, dy);
                    Entity bullet = FXGL.entityBuilder()
                            .at(x, y)
                            .type(EntityType.PLAYER_BULLET)
                            .view(new Rectangle(size, size))
                            .bbox(new HitBox(BoundingShape.box(size, size)))
                            .with(new CollidableComponent(true))
                            .with(new BulletComponent(speedOfBullet, bulletDirection))
                            .buildAndAttach();
                    bullet.addComponent(shooter.getComponent(AttackComponent.class));
//                    bullet.getComponent(BulletComponent.class).setDirection(bulletDirection);
//                    FXGL.runOnce(() -> bullet.removeFromWorld(), Duration.seconds(10));
                }
            }
        } else { //Gegner Projektil
            Entity player = FXGL.geto("player");

            Point2D enemyPosition = shooter.getCenter();
            Point2D playerPosition = player.getCenter();

            double positionX = enemyPosition.getX() + 15;
            double positionY = enemyPosition.getY() + 15;

            Point2D direction = playerPosition.subtract(enemyPosition).normalize();
            Entity bullet = FXGL.entityBuilder()
                    .at(positionX, positionY)
                    .type(EntityType.ENEMY_BULLET)
                    .view(new Circle(5, Color.ORANGE))
                    .bbox(new HitBox(BoundingShape.circle(5)))
                    .with(new CollidableComponent(true))
                    .with(new BulletComponent(speedOfBullet, direction))
                    .buildAndAttach();
            bullet.addComponent(shooter.getComponent(AttackComponent.class));
        }
        Timeline cooldown = new Timeline(new KeyFrame(Duration.seconds(attackSpeed), e -> {
            canShoot = true;
        }));
        cooldown.setCycleCount(1);
        cooldown.play();
    }
    /** Getter für die Größe des Projektils*/
    public int getSize() {
        return size;
    }
    /** Setter für die Größe des Projektils*/
    public void setSize(int size) {
        this.size = size;
    }

    /** Setter, für das Attribute was bestimmt, ob der Spieler schießen kann*/
    public void setCanShoot(boolean canShoot) {
        this.canShoot = canShoot;
    }
    /** Getter für die Angriffschgeschwindigkeit*/
    public double getAttackSpeed() {
        return attackSpeed;
    }
    /** Setter für die Angriffsgeschwindigkeit*/
    public void setAttackSpeed(double attackSpeed) {
        this.attackSpeed = attackSpeed;
    }
    /** Getter für die Anzahl der zu verschiessenden Projektile*/
    public int getAmount() {
        return amount;
    }
    /** Setter für die Anzahl der zu verschiessenden Projektile*/
    public void setAmount(int amount) {
        this.amount = amount;
    }
    /** Getter für die Geschwindigkeit des Projektils*/
    public double getSpeedOfBullet() {
        return speedOfBullet;
    }
    /** Setter für die Geschwindigkeit des Projektils*/
    public void setSpeedOfBullet(double speedOfBullet) {
        this.speedOfBullet = speedOfBullet;
    }
}
