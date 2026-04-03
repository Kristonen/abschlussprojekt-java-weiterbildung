package de.projectgame.drop;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import com.almasb.fxgl.texture.Texture;
import de.projectgame.EntityType;
import de.projectgame.components.CollectComponent;
import de.projectgame.components.GemComponent;
import de.projectgame.components.PickUpComponent;
import de.projectgame.drop.items.Item;
import javafx.geometry.Point2D;
import javafx.scene.shape.Circle;

/**
 * Item-Klasse, die den Wert vom Collector erhöht
 */
public class GemItem extends Item {
    /** Gem-Komponente, damit die Interaktion zwischen Item und CollectComponent des Spielers einfacher ist.
     * Beinhaltet den Wert des Edelsteins*/
    private GemComponent gemComponent;
    /** Typ des Edelsteins*/
    private GemType gem;
    /** Konstruktor, der den Edelstein-Typ setzt*/
    public GemItem(GemType gem){
        this.gem = gem;
    }
    /** Beim aufheben, wird der Wert vom Edelstein auf die CollectComponent übertragen*/
    @Override
    public void pickUp(Entity player) {
        CollectComponent collectComponent = player.getComponent(CollectComponent.class);
        collectComponent.increaseValue(gemComponent.getValue());
        //TODO zur Erinnerung, die Items sollen selber beim Aufheben schauen was sie benötigen
    }
    /** Erstellt beim Sterben des Gegners den richtigen Edelstein*/
    @Override
    public Entity drop(double positionX, double positionY) {
        gemComponent = new GemComponent(gem.getValue());
        Texture texture = FXGL.texture(gem.getTextureName());
        texture.setFitWidth(30);
        texture.setFitHeight(30);
        texture.setPreserveRatio(true);
        return FXGL.entityBuilder()
                .at(positionX, positionY)
                .type(EntityType.DROP)
                .view(texture)
                .bbox(new HitBox("BODY", new Point2D(0, 0), BoundingShape.box(30, 30)))
                .with(gemComponent)
                .with(new PickUpComponent(this))
                .with(new CollidableComponent(true))
                .buildAndAttach();
    }
}
