package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.UIAttachComponent;

/**
 * Upgrade-Klasse, heilt den Spieler komplett
 */
@UpgradeAdder(rarity = 2)
public class FullHealUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public FullHealUpgrade(){
        name = "Heilendes Wasser";
        description = "Heilt dich komplett";
        icon = "water.png";
    }
    /** Setzt das Leben in der Health-Komponente auf das Maximum und aktualisiert das UI*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
        health.setValue(health.getMaxValue());
        UIAttachComponent ui = player.getComponent(UIAttachComponent.class);
        ui.updateHealthbar(health);
    }
}
