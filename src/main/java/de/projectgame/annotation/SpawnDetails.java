package de.projectgame.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
/**
 * <pre>
 *     Annotation für Spawns, beinhaltet alle wichtigen Details für die Difficult-
 *     Komponente. Inhalte werden für Spawner genutzt (siehe SpawnerComponent).
 * </pre>
 */
public @interface SpawnDetails {
    /** Ab welchen Level, soll gespawnt werden*/
    int level() default 1;
    /** Maximale Anzahl an Spawns*/
    int maximum() default 10;
    /** Anzahl der Erhöhung des Maximums pro Level*/
    int increaserPerLevel() default 1;
}
