package de.projectgame.upgrade;

import de.projectgame.upgrade.upgrades.Upgrade;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

/**
 * Klasse die nur das StackPane um ein Attribute erweitern soll (Upgrade)
 */
public class UpgradeSlot extends StackPane {
    /** Upgrade, welches hinter dem Slot/StackPane steckt*/
    private Upgrade upgrade;
    /** Erweiterung des Elternkonstruktors, wo das Upgrade noch festgelegt wird*/
    public UpgradeSlot(Upgrade upgrade, Node... nodes) {
        super(nodes);
        this.upgrade = upgrade;
    }
    /** Getter für das Attribute Upgrade*/
    public Upgrade getUpgrade() {
        return upgrade;
    }
}
