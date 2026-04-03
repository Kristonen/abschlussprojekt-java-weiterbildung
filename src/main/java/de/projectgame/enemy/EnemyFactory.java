package de.projectgame.enemy;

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
import com.almasb.fxgl.texture.Texture;
import de.projectgame.EntityType;
import de.projectgame.ability.AroundAbility;
import de.projectgame.annotation.SpawnDetails;
import de.projectgame.components.AbilityComponent;
import de.projectgame.components.AttackComponent;
import de.projectgame.components.DropComponent;
import de.projectgame.components.ShootingComponent;
import de.projectgame.enemy.behave.EnemyBehaviorArcher;
import de.projectgame.enemy.behave.EnemyBehaviorCharge;
import de.projectgame.enemy.behave.EnemyBehaviorMage;
import de.projectgame.enemy.behave.EnemyBehaviorMoveToPlayer;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * Factory, für alle Gegner bezogenen Entities
 * <pre>
 *     Wie funktioniert das System?
 *     Ganz einfach: Man erstellt gewöhnlich eine Methode (Name egal, nur Rückgabewert und Parameter sind wichtig), in
 *     dieser Methode wird von FXGL der EntityBuilder genutzt (FXGL.entityBuilder) und man erstellt da den Gegner mit allen
 *     Details.
 *     Wenn dies passiert ist, muss man nun die 2 Annotationen hinzufügen: Spawns und SpawnDetails
 *     Spawns gibt dem Spawn von diesen Gegner den man gerade erstellt hat einen Namen
 *     Während in SpawnDetails geklärt wird, ab welchen Level gespawnt werden soll, wie viele und wie viel pro Level erhöht
 *     werden soll.
 * </pre>
 */
public class EnemyFactory implements EntityFactory {
    /** Spawnt Gegner (wird nur von Spawner genutzt (siehe unten oder SpawnerComponent))*/
    @SpawnDetails(level = 1,maximum = 2, increaserPerLevel = 2)
    @Spawns("enemy")
    public Entity newEnemy(SpawnData data){
        PhysicsComponent physics = new PhysicsComponent();
        physics.setBodyType(BodyType.DYNAMIC);

        return FXGL.entityBuilder(data)
                .at(data.getX(), data.getY())
                .type(EntityType.ENEMY)
                .view(new Circle(20, Color.RED))
                .bbox(new HitBox("BODY", new Point2D(-20, -20),BoundingShape.circle(20)))
//                .with(physics)
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(20))
                .with(new EnemyComponent(0.75, new EnemyBehaviorMoveToPlayer()))
                .with(new AttackComponent(5))
                .with(new DropComponent())
                .build();
    }
    /** Spawnt einen stärkeren Gegner*/
    @SpawnDetails(level = 5, maximum = 3)
    @Spawns("enemy_stronger")
    public Entity newStrongerEnemy(SpawnData data){
        PhysicsComponent physics = new PhysicsComponent();
        physics.setBodyType(BodyType.DYNAMIC);

        return FXGL.entityBuilder(data)
                .at(data.getX(), data.getY())
                .type(EntityType.ENEMY)
                .view(new Circle(20, Color.LIGHTGRAY))
                .bbox(new HitBox("BODY", new Point2D(-20, -20), BoundingShape.circle(20)))
//                .with(physics)
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(50))
                .with(new EnemyComponent(0.5, new EnemyBehaviorMoveToPlayer()))
                .with(new AttackComponent(20))
                .with(new DropComponent())
                .build();
    }
    /** Spawnt einen Fernkampf-Gegner*/
    @SpawnDetails(level = 15, maximum = 3, increaserPerLevel = 0)
    @Spawns("enemy_archer")
    public Entity newDistanceEnemy(SpawnData data){
        Texture texture = FXGL.texture("distanceEnemy.png");
        texture.setFitWidth(40);
        texture.setFitHeight(40);
        return FXGL.entityBuilder(data)
                .type(EntityType.ENEMY)
                .view(texture)
                .bbox(new HitBox("BODY", new Point2D(-10, -10),BoundingShape.circle(20)))
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(15))
                .with(new EnemyComponent(0.6, new EnemyBehaviorArcher(300)))
                .with(new ShootingComponent(1, 2))
                .with(new AttackComponent(7))
                .with(new DropComponent())
                .build();
    }
    /** Spawnt einen Fernkampf-Gegner mit hoher Reichweite*/
    @SpawnDetails(level = 20, maximum = 1, increaserPerLevel = 0)
    @Spawns("enemy_sniper")
    public Entity newSniperEnemy(SpawnData data){
        return FXGL.entityBuilder(data)
                .type(EntityType.ENEMY)
                .view(new Circle(15, Color.ORCHID))
                .bbox(new HitBox("BODY", new Point2D(-7.5, -7.5), BoundingShape.circle(15)))
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(10))
                .with(new EnemyComponent(0.3, new EnemyBehaviorArcher(1000)))
                .with(new ShootingComponent(3, 0.5))
                .with(new AttackComponent(25))
                .with(new DropComponent())
                .build();
    }

    /** Spawnt einen Charge-Gegner*/
    @SpawnDetails(level = 25, maximum = 2)
    @Spawns("enemy_berserker")
    public Entity newBerserker(SpawnData data){
        return FXGL.entityBuilder(data)
                .at(data.getX(), data.getY())
                .type(EntityType.ENEMY)
                .view(new Circle(30, Color.LIME))
                .bbox(new HitBox("BODY", new Point2D(-30, -30),BoundingShape.circle(30)))
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(200))
                .with(new EnemyComponent(0.5, new EnemyBehaviorCharge(300, 0.75, 0.5, 6)))
                .with(new AttackComponent(20))
                .with(new DropComponent())
                .build();
    }

    /** Spawnt einen Magier-Gegner*/
    @SpawnDetails(level = 25, maximum = 2, increaserPerLevel = 0)
    @Spawns("enemy_mage")
    public Entity newMage(SpawnData data){

        AroundAbility ability = new AroundAbility(5, EntityType.ENEMY_BULLET);
        ability.setDamage(5);
        Entity mage = FXGL.entityBuilder()
                .at(data.getX(), data.getY())
                .type(EntityType.ENEMY)
                .view(new Circle(20, Color.DARKBLUE))
                .bbox(new HitBox("BODY", new Point2D(-10, -10), BoundingShape.circle(20)))
                .with(new CollidableComponent(true))
                .with(new HealthDoubleComponent(10))
                .with(new DropComponent())
                .build();
        AbilityComponent abilityComponent = new AbilityComponent(mage);
        mage.addComponent(new EnemyComponent(0.5, new EnemyBehaviorMage(abilityComponent, ability, 250)));
        mage.addComponent(abilityComponent);
        return mage;

    }
    /** Spawnt einen Spawner, dieser handhabt das Spawnen verschiedenster Gegner*/
    @Spawns("spawner")
    public Entity newSpawner(SpawnData data){
        return FXGL.entityBuilder(data)
//                .type(EntityType.ENEMY)
                .with(new SpawnerComponent("enemy", 10))
                .build();
    }
}
