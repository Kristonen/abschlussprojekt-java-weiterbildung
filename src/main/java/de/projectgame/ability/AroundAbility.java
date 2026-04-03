package de.projectgame.ability;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import de.projectgame.EntityType;
import de.projectgame.bullet.BulletComponent;
import de.projectgame.components.AttackComponent;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * <pre>
 *     Igel-Fähigkeit, schießt in alle Himmelsrichtungen 8 Projektile.
 *     Erbt von der Ability-Klasse.
 * </pre>
 */
public class AroundAbility extends Ability {
    /** Schaden der Fähigkeit*/
    private double damage;
    /** Typ des Projektils der Fähigkeit (Spieler-Proejktil oder Gegner-Projektil)*/
    private EntityType bulletType;
    /** Konstruktor, der den Konstruktor von Ability aufruft und den Schaden auf 10 setzt*/
    public AroundAbility(double cooldown, EntityType type) {
        super(cooldown);
        this.bulletType = type;
        this.damage = 10;
    }
    /** Überschreibt die cast-Methode und verschießt 8 Projektile in alle Himmelsrichtungen
     * Merke: Hier wird nur eine Entity caster genutzt, bedeutet im Umkehrschluss, dass auch Gegner diese
     * verwenden können*/
    @Override
    public void cast(Entity caster) {
        double positionX = caster.getX() + 15;
        double positionY = caster.getY() + 15;
        for (int i = 0; i < 8; i++) {
            double angle = Math.toRadians((360/8) * i);
            Point2D direction = new Point2D(Math.cos(angle), Math.sin(angle));
            FXGL.entityBuilder()
                    .at(positionX, positionY)
                    .type(bulletType)
                    .view(new Rectangle(25, 25, Color.OLIVE))
                    .bbox(new HitBox(BoundingShape.box(25, 25)))
                    .with(new AttackComponent(damage, false))
                    .with(new CollidableComponent(true))
                    .with(new BulletComponent(3, direction))
                    .buildAndAttach();
        }
    }
    /** Getter, für den Schaden der Fähigkeit*/
    public double getDamage() {
        return damage;
    }
    /** Setter, für den Schaden der Fähigkeit*/
    public void setDamage(double damage) {
        this.damage = damage;
    }
}
