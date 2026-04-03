package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AttackComponent;

/**
 * Upgrade-Klasse, der Kugeln erlaubt nun durch Gegner zu gehen
 */
@UpgradeAdder(rarity = 2, onlyUseOnce = true)
public class PenetrateUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public PenetrateUpgrade() {
        name = "Durchborhende Geschosse";
        description = "Geschosse können nun durch mehrere Gegner gehen!";
        icon = "penetrate.png";
    }
    /** Verändert das destroyOnHit-Attribut in der Attack-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        AttackComponent attack = player.getComponent(AttackComponent.class);
        attack.setDestroyOnHit(false);
    }


}
