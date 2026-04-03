package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.CollectComponent;

/**
 * Upgrade-Klasse, erhöht den Multiplikator beim Einsammeln von Edelsteinen
 */
@UpgradeAdder(rarity = 2)
public class GemValueMultiplikatorUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public GemValueMultiplikatorUpgrade(){
        name = "Edelstein-Multiplikator";
        description = "Erhöht den Werte-Multiplikator um 1";
        icon = "gemmul.png";
    }
    /** Erhöht den Multiplikator in der Collector-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        CollectComponent collector = player.getComponent(CollectComponent.class);
        collector.setMultiplikator(collector.getMultiplikator() + 1);
    }
}
