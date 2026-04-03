package de.projectgame.drop.items;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import com.almasb.fxgl.texture.Texture;
import de.projectgame.EntityType;
import de.projectgame.annotation.ItemAdder;
import de.projectgame.components.CollectComponent;
import de.projectgame.components.PickUpComponent;
import javafx.geometry.Point2D;

/**
 * Item-Klasse, die das Level des Spielers um 1 erhöht
 */
@ItemAdder
public class LevelUpItem extends Item{
    /** Erhöht das Level des Spielers um 1*/
    @Override
    public void pickUp(Entity player) {
        CollectComponent collector = player.getComponent(CollectComponent.class);
        collector.upgradeLevelUp();
    }
    /** Erstellt an der Stelle des verstorbenen Gegners ein LevelUp-Item*/
    @Override
    public Entity drop(double positionX, double positionY) {
        Texture texture = FXGL.texture("levelUp.png");
        texture.setFitWidth(30);
        texture.setFitWidth(30);
        texture.setPreserveRatio(true);

        return FXGL.entityBuilder()
                .at(positionX, positionY)
                .type(EntityType.DROP)
                .view(texture)
                .bbox(new HitBox("BODY", new Point2D(0, 0), BoundingShape.box(30, 30)))
                .with(new CollidableComponent(true))
                .with(new PickUpComponent(this))
                .buildAndAttach();
    }
}
