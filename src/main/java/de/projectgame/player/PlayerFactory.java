package de.projectgame.player;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.EntityFactory;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.Spawns;
import com.almasb.fxgl.entity.components.CollidableComponent;
import com.almasb.fxgl.physics.BoundingShape;
import com.almasb.fxgl.physics.HitBox;
import com.almasb.fxgl.physics.PhysicsComponent;
import com.almasb.fxgl.physics.box2d.dynamics.BodyType;
import de.projectgame.EntityType;
import de.projectgame.components.*;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * Factory, für alle Spieler bezogenen Entities
 */
public class PlayerFactory implements EntityFactory {
    /** Spawnt den Spieler*/
    @Spawns("player")
    public Entity newPlayer(SpawnData data){
        PhysicsComponent physics = new PhysicsComponent();
        physics.setBodyType(BodyType.KINEMATIC);

        HealthDoubleComponent health = new HealthDoubleComponent(100);
        CollectComponent collector = new CollectComponent();

        Entity player = FXGL.entityBuilder(data)
                .at(data.getX(), data.getY())
                .type(EntityType.PLAYER)
                .view(new Rectangle(40, 40, Color.PURPLE))
                .bbox(new HitBox("BODY", new Point2D(2.5, 2.5), BoundingShape.box(35, 35)))
//                .bbox(new HitBox("COLLECTOR", new Point2D(0, 0), BoundingShape.box(40, 40)))
//                .with(physics)
                .with(new InputComponent())
                .with(new CollidableComponent(true))
                .with(new PlayerComponent())
                .with(new ShootingComponent(0.2, 3))
                .with(health)
                .with(new AttackComponent(5))
                .with(collector)
                .with(new UIAttachComponent(health, collector))
                .with(new DifficultComponent())
                .build();
        player.addComponent(new AbilityComponent(player));
        return player;
    }
//    /** Spawnt eine Kugel vom Spieler*/
//    @Spawns("bPlayer")
//    public Entity newBullet(SpawnData data){
//        return FXGL.entityBuilder(data)
//                .type(EntityType.PLAYER_BULLET)
//                .view(new Rectangle(10, 10))
//                .bbox(new HitBox(BoundingShape.box(10, 10)))
//                .with(new CollidableComponent(true))
//                .with(new BulletComponent(true, 3))
//                .build();
//    }
}
