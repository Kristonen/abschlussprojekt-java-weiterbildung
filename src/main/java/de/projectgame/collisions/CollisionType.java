package de.projectgame.collisions;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.physics.CollisionHandler;
import com.almasb.fxgl.physics.HitBox;
import de.projectgame.EntityType;
import de.projectgame.components.AttackComponent;
import de.projectgame.components.DropComponent;
import de.projectgame.components.UIAttachComponent;
import de.projectgame.components.PickUpComponent;
import de.projectgame.enemy.EnemyComponent;
import de.projectgame.particles.ParticleFactory;

/**
 * Statische Konstanten die verschiedene Kollisionen handhaben und dessen Verhalten wiedergeben
 */
public class CollisionType {
    /** Hier wird das Verhalten bei einer Kollision zwischen Spieler und Gegner ausgewertet*/
    public static final CollisionHandler PLAYER_ENEMY = new CollisionHandler(EntityType.PLAYER, EntityType.ENEMY) {

        @Override
        protected void onHitBoxTrigger(Entity player, Entity enemy, HitBox playerBox, HitBox enemyBox) {
            HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
            AttackComponent attack = enemy.getComponent(AttackComponent.class);
            health.damage(attack.getDamage());
            if(health.isZero()){
                FXGL.getGameController().exit();
            }

            player.getComponent(UIAttachComponent.class).updateHealthbar(health);
        }
    };
    /** Hier wird das Verhalten bei einer Kollision zwischen Spieler-Kugel und Gegner ausgewertet*/
    public static final CollisionHandler PLAYERBULLET_ENEMY = new CollisionHandler(
            EntityType.PLAYER_BULLET, EntityType.ENEMY) {

        @Override
        protected void onHitBoxTrigger(Entity bullet, Entity enemy, HitBox bulletBox, HitBox enemyBox) {
            HealthDoubleComponent health = enemy.getComponent(HealthDoubleComponent.class);
            AttackComponent attack = bullet.getComponent(AttackComponent.class);
            health.damage(attack.getDamage());
            Entity player = FXGL.geto("player");
            HealthDoubleComponent playerHealth = player.getComponent(HealthDoubleComponent.class);
            playerHealth.setValue(playerHealth.getValue() + (attack.getLifeSteal() * attack.getDamage()));
            player.getComponent(UIAttachComponent.class).updateHealthbar(playerHealth);
            ParticleFactory.createBlood(enemy.getX(), enemy.getY());
            if(health.isZero()){
                // Kann rausgenommen werden, da es ab einer bestimmten Anzahl von Gegnern zu Frameeinbrüchen kommt
//                ParticleFactory.createExplosion(enemy.getX(), enemy.getY());

                enemy.getComponent(DropComponent.class).drop(enemy.getX() - 15, enemy.getY() - 15);
                enemy.getComponent(EnemyComponent.class).getSpawner().decreaseCount();
                enemy.removeFromWorld();
            }

            if(attack.isDestroyOnHit()){
                bullet.removeFromWorld();
            }
        }
    };
    /** Hier wird das Verhalten bei einer Kollision zwischen Spieler und Gem ausgewertet (WIRD NOCH VERÄNDERT)*/
    public static final CollisionHandler PLAYER_GEM = new CollisionHandler(EntityType.PLAYER, EntityType.DROP) {

        @Override
        protected void onHitBoxTrigger(Entity player, Entity drop, HitBox playerBox, HitBox dropBox) {
            PickUpComponent pickUpComponent = drop.getComponent(PickUpComponent.class);
            pickUpComponent.getItem().pickUp(player);
            drop.removeFromWorld();
//            DropItemComponent gemComponent = drop.getComponent(DropComponent.class);
//            CollectComponent collectComponent = player.getComponent(CollectComponent.class);
//            collectComponent.increaseValue(gemComponent);
//            gem.removeFromWorld();
        }
    };
    /** Hier wird das Verhalten bei einer Killision zwischen Spieler und Gegner-Kugel ausgewertet*/
    public static final CollisionHandler ENEMYBULLET_PLAYER = new CollisionHandler(EntityType.ENEMY_BULLET, EntityType.PLAYER) {
        @Override
        protected void onHitBoxTrigger(Entity bullet, Entity player, HitBox bulletBox, HitBox playerBox) {
            HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
            AttackComponent attack = bullet.getComponent(AttackComponent.class);

            health.damage(attack.getDamage());
            ParticleFactory.createBlood(player.getX(), player.getY());
            if(health.isZero()){
                FXGL.getGameController().exit();
            }
            player.getComponent(UIAttachComponent.class).updateHealthbar(health);

            if(attack.isDestroyOnHit()){
                bullet.removeFromWorld();
            }
        }
    };
}
