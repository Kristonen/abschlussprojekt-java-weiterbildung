package de.projectgame.components;

import com.almasb.fxgl.entity.component.Component;

/**
 * Komponente, die Entities alle Infos zu Angriffen abnimmt.
 * Zum Beispiel: Kugeln
 */
public class AttackComponent extends Component {
    /** Schaden des Angriffs*/
    private double damage;
    /** Ob die kugel beim Kollidieren mit einem anderen Objekt zerstört wird*/
    private boolean destroyOnHit;
    /** Lebensraub als Prozentsatz*/
    private double lifeSteal;
    /** Konstruktor des Angriffs, wo der Schaden gesetzt wird*/
    public AttackComponent(double damage) {
        this.damage = damage;
        this.destroyOnHit = true;
    }
    /** Konstruktor des Angriffs, der den Schaden setzt und ob eine Kugel bei gültiger Kollision zerstört
     * werden soll*/
    public AttackComponent(double damage, boolean destroyOnHit){
        this.damage = damage;
        this.destroyOnHit = destroyOnHit;
    }
    /** Getter für den Schaden*/
    public double getDamage() {
        return damage;
    }
    /** Setter, für den Schaden*/
    public void setDamage(double damage) {
        this.damage = damage;
    }
    /** Getter für den Lebensraub*/
    public double getLifeSteal() {
        return lifeSteal;
    }
    /** Setter für den Lebensraub*/
    public void setLifeSteal(double lifeSteal) {
        this.lifeSteal = lifeSteal;
    }
    /** Getter, ob der Angriff bei Kollision zerstört werden soll*/
    public boolean isDestroyOnHit() {
        return destroyOnHit;
    }
    /** Setter, ob der Angriff bei Kollision zerstört werden soll*/
    public void setDestroyOnHit(boolean destroyOnHit) {
        this.destroyOnHit = destroyOnHit;
    }
}
