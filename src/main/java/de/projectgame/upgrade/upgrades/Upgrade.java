package de.projectgame.upgrade.upgrades;

import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.upgrade.Rarity;

import java.util.Objects;

/**
 * Abstrakte Klasse für alle nachkommenen Upgrades (auch RequirementUpgrades, nur das diese von RequirementUpgrades erben)
 * Soll dafür sorgen, dass Upgrades gleich behandelt werden und eine Methode
 * miteinander teilen, nur diese in den jeweiligen Klassen (z.B. DamageUpgrade) sich dementsprechend ihres Sinns
 * verhalten.
 */
public abstract class Upgrade {
    /** Name des Upgrades*/
    protected String name;
    /** Beschreibung des Upgrades*/
    protected String description;
    /** Bild des Upgrades*/
    protected String icon;
    /** Seltenheit des Upgrades*/
    protected Rarity rarity;
    /** Gibt an, ob es sich um ein einmaliges Upgrade handelt*/
    protected boolean onlyUseOnce;
    /** Leerer Konstruktor des Upgrades*/
    public Upgrade() {
        int rarityNumber = getClass().getAnnotation(UpgradeAdder.class).rarity();
        this.rarity = Rarity.values()[rarityNumber];
        boolean onlyUseOnce = getClass().getAnnotation(UpgradeAdder.class).onlyUseOnce();
        this.onlyUseOnce = onlyUseOnce;

        name = "";
        description = "";
        icon = "";
    }
    /** Abstrakte Methode, die in den erbenden Klassen, das Verhalten einzigartig wiederspiegeln soll*/
    public abstract void upgrade();
    /** Getter für den Namen des Upgrades*/
    public String getName() {
        return name;
    }
    /** Getter für die Beschreibung des Upgrades*/
    public String getDescription() {
        return description;
    }
    /** Getter für das Bild der Klasse*/
    public String getIcon() {
        return icon;
    }
    /** Getter für die Seltenheit des Upgrades*/
    public Rarity getRarity() {
        return rarity;
    }
    /** Setter für die Seltenheit des Upgrades*/
    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
    }
    /** Getter ob Upgrade nur einmal genutzt werden darf*/
    public boolean isOnlyUseOnce() {
        return onlyUseOnce;
    }
    /** Für print-Ausgaben auf der Konsole bzw. Debuggen*/
    @Override
    public String toString() {
        return "Upgrade{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", icon='" + icon + '\'' +
                ", rarity=" + rarity +
                '}';
    }
}
