package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AttackComponent;

/**
 * Upgrade-Klasse, die den Schaden vom Spieler erhöht.
 */
@UpgradeAdder(rarity = 1, onlyUseOnce = false)
public class DamageUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public DamageUpgrade(){
        name = "Mehr Schaden";
        description = "Erhöht den Schaden um 5.";
        icon = "damage.png";
    }
    /** Erhöht den Schaden in der Attack-Komponente um 10*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        AttackComponent attack = player.getComponent(AttackComponent.class);
        attack.setDamage(attack.getDamage() + 5);
    }
}
