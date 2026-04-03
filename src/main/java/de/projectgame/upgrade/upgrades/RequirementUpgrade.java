package de.projectgame.upgrade.upgrades;

/**
 * Requirement-Upgrades sind einfach Upgrades
 * <pre>
 *     Der einzige Unterschied, diese Upgrades benötigen ein anderen Upgrade, was vorher genommen wurde
 *     damit diese genutzt werden können.
 *     Beispiel:
 *          Ein Upgrade was den Schaden vom Feuerball erhöht
 *          Magier kann kein Feuerball, also bringt das Upgrade nix
 *          Magier erlernt Feuerball und ist nun in der Lage auch das Upgrade zu nutzen
 * </pre>
 */
public abstract class RequirementUpgrade extends Upgrade {
    /** Klasse bzw. Upgrade welches man braucht um dieses freizuschalten*/
    protected Class<?> requirementUpgrade;
    /** Ob das Upgrade genutzt werden kann*/
    protected boolean canUsed;
    /** Konstruktor, der automatisch das Upgrade so setzt, damit es nicht genutzt werden kann
     * Auch wenn beim initialisieren von booleans als Attribute eines Objektes automatisch auf false
     * gesetzt wird, hab ich das so erstmal gelassen*/
    public RequirementUpgrade(){
        canUsed = false;
    }
    /** Setter ob das Upgrade genutzt werden kann*/
    public void setCanUsed(boolean canUsed) {
        this.canUsed = canUsed;
    }
    /** Getter ob das Upgrade genutzt werden kann*/
    public boolean isCanUsed() {
        return canUsed;
    }
    /** Getter der zu benötigen Klasse, um das Upgrade freizuschalten*/
    public Class<?> getRequirementUpgrade() {
        return requirementUpgrade;
    }
}
