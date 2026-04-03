package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.CollectComponent;

/**
 * Upgrade-Klasse, die ein Level-Up bringt
 */
@UpgradeAdder(rarity = 3)
public class IncreaseLevelUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public IncreaseLevelUpgrade(){
        name = "Level erhöhen";
        description = "Erhöht das Level des Spielers um 1";
        icon = "muscle.png";
    }
    /** Löst in der Collect-Komponente ein Level-Up aus*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        CollectComponent collector = player.getComponent(CollectComponent.class);
        collector.upgradeLevelUp();
    }

}
