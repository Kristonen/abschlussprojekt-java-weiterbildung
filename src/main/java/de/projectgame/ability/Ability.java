package de.projectgame.ability;

import com.almasb.fxgl.entity.Entity;

/**
 * Abstrakte Klasse Fähigkeiten, ist nur ein Prototyp, soll aber gerade RequirementUpgrades testen
 * Soll Testen, neue Upgrades für den Spieler freizuschalten, wenn bestimmte Konditionen erfüllt werden
 */
public abstract class Ability {
    /** Ab wie vielen Sekunden soll die Fähigkeit genutzt werden*/
    protected double cooldown;
    /** Ob die Fähigkeit genutzt werden kann*/
    protected boolean canCast;
    /** Konstruktor, der die Abklingzeit einer Fähigkeit bestimmt und diese bereit macht*/
    public Ability(double cooldown){
        this.cooldown = cooldown;
        canCast = true;
    }
    /** Abstrakte Methode, was beim Ausführen der Fähigkeit passiert*/
    public abstract void cast(Entity caster);
    /** Getter, ob die Fähigkeit ausgeführt werden kann*/
    public boolean isCanCast() {
        return canCast;
    }
    /** Setter, ob die Fähigkeit ausgeführt werden kann*/
    public void setCanCast(boolean canCast) {
        this.canCast = canCast;
    }
    /** Getter, für die Abklingzeit der Fähigkeit*/
    public double getCooldown() {
        return cooldown;
    }
    /** Setter, für die Abklingzeit der Fähigkeit*/
    public void setCooldown(double cooldown) {
        this.cooldown = cooldown;
    }
}
