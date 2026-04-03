package de.projectgame.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation für alle verfügbaren Upgrades im Spiel.
 * Wenn ein Upgrade mit dieser Annotation erweitert wird, sorgt dafür
 * das zum Beginn des Spiels, das Upgrade automatisch einer Liste hinzugefügt wird (siehe UpgradeRegister)
 *
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface UpgradeAdder {
    /**
     * Gibt die Seltenheit des Upgrades wieder. (siehe Enum Rarity)
     * 0 = COMMON
     * 1 = RARE
     * 2 = EPIC
     * 3 = LEGENDARY
     * @return
     */
    int rarity() default 0;

    /**
     * Gibt an, ob das Upgrade nur einmal genutzt werden kann
     * @return
     */
    boolean onlyUseOnce() default false;
}
