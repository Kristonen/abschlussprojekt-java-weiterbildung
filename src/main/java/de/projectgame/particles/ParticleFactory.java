package de.projectgame.particles;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.particle.ParticleComponent;
import com.almasb.fxgl.particle.ParticleEmitter;
import com.almasb.fxgl.particle.ParticleEmitters;
import javafx.geometry.Point2D;
import javafx.scene.paint.Color;
import javafx.util.Duration;

/**
 * Factory für partikel Effekte, besitzt statische Methoden wo diese Erstellt werden sollen
 */
public class ParticleFactory {
    /** Erstellt eine Explosions-Effekt an einer bestimmten Position.*/
    public static void createExplosion(double positionX, double positionY){
        ParticleEmitter emitter = ParticleEmitters.newExplosionEmitter(50);
        emitter.setStartColor(Color.YELLOW);
        emitter.setEndColor(Color.DARKRED);
        emitter.setNumParticles(150);
        emitter.setEmissionRate(4);
        emitter.setSize(4, 6);
        emitter.setExpireFunction((_) -> Duration.seconds(FXGL.random(3.0, 7.0)));
        ParticleComponent emitterComponent = new ParticleComponent(emitter);
        Entity particleEntity = FXGL.entityBuilder()
                .at(positionX - 15.0, positionY - 15.0)
                .with(emitterComponent)
                .buildAndAttach();
        FXGL.runOnce(() -> particleEntity.removeFromWorld(), Duration.seconds(2));
    }
    /** Erstellt einen Blut-Effekt an einer bestimmten Position.*/
    public static void createBlood(double positionX, double positionY){
        ParticleEmitter emitter = new ParticleEmitter();
        emitter.setNumParticles(50);
        emitter.setEmissionRate(0.05);
        emitter.setSize(1, 2);
        emitter.setStartColor(Color.DARKRED);
        emitter.setEndColor(Color.TRANSPARENT);
        emitter.setExpireFunction((x) -> Duration.seconds(FXGL.random(0.3, 0.4)));
        emitter.setVelocityFunction((i) -> new Point2D(
                FXGL.random(-200, 200),
                FXGL.random(-150, 100)
        ));
        emitter.setAccelerationFunction(() -> new Point2D(0, 200));
        ParticleComponent particleComponent = new ParticleComponent(emitter);
        Entity particleEntity = FXGL.entityBuilder()
                        .at(positionX, positionY)
                        .with(particleComponent)
                        .buildAndAttach();
        FXGL.runOnce(() -> particleEntity.removeFromWorld() , Duration.seconds(0.2));
    }
}
