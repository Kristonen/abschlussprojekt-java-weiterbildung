package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.ShootingComponent;

/**
 * Upgrade-Klasse, der dem Spieler eine Kugel zusätzlich gibt
 */
@UpgradeAdder(rarity = 3)
public class MultiShotUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public MultiShotUpgrade() {
        name = "Multishot";
        description = "Erhöht die Anzahl an Geschossen um 1.";
        icon = "multishot.png";
    }
    /** Erhöht die Anzahl der Kugeln in der Shooting-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        ShootingComponent shootingComponent = player.getComponent(ShootingComponent.class);
        shootingComponent.setAmount(shootingComponent.getAmount() + 1);
    }
}
