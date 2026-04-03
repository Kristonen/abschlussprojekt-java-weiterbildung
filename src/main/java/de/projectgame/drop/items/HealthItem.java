package de.projectgame.drop.items;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import com.almasb.fxgl.texture.Texture;
import de.projectgame.EntityType;
import de.projectgame.annotation.ItemAdder;
import de.projectgame.components.PickUpComponent;
import de.projectgame.components.UIAttachComponent;
import javafx.geometry.Point2D;

/**
 * Item-Klasse, heilt den Spieler wenn es aufgehoben wird
 */
@ItemAdder
public class HealthItem extends Item {
    /** Heilt den Spieler um 25 Punkte beim Aufheben*/
    @Override
    public void pickUp(Entity player) {
        HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
        health.setValue(health.getValue() + 25);

        player.getComponent(UIAttachComponent.class).updateHealthbar(health);
    }
    /** Erstellt an der stelle wo der Gegner gestorben ist ein Medizin-Päckchen*/
    @Override
    public Entity drop(double positionX, double positionY) {
        Texture texture = FXGL.texture("health.png");
        texture.setFitWidth(30);
        texture.setFitWidth(30);
        texture.setPreserveRatio(true);

        return FXGL.entityBuilder()
                .at(positionX, positionY)
                .type(EntityType.DROP)
                .view(texture)
                .bbox(new HitBox("BODY", new Point2D(0, 0), BoundingShape.box(30, 30)))
                .with(new PickUpComponent(this))
                .with(new CollidableComponent(true))
                .buildAndAttach();
    }
}
