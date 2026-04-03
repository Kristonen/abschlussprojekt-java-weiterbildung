package de.projectgame.drop.items;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import de.projectgame.EntityType;
import de.projectgame.annotation.ItemAdder;
import de.projectgame.components.PickUpComponent;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * TESTKLASSE
 */
@ItemAdder
public class MovementItem extends Item {
    @Override
    public void pickUp(Entity player) {
        System.out.println("Bewegung wurde erhöht!");
    }

    @Override
    public Entity drop(double positionX, double positionY) {
        return FXGL.entityBuilder()
                .at(positionX, positionY)
                .type(EntityType.DROP)
                .view(new Rectangle(10, 10, Color.BEIGE))
                .bbox(new HitBox("BODY", new Point2D(-5, -5), BoundingShape.box(10, 10)))
                .with(new CollidableComponent(true))
                .with(new PickUpComponent(this))
                .buildAndAttach();
    }
}
