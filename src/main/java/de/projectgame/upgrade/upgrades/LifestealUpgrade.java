package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AttackComponent;

/**
 * Upgrade-Klasse, erhöht den Lebensraub den der Spieler macht
 */
@UpgradeAdder(rarity = 2)
public class LifestealUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public LifestealUpgrade() {
        name = "Lebensraub erhöhen";
        description = "Erhöht den Lebensraub um 1%";
        icon = "lifesteal.png";
    }
    /** Erhöht den Lebensraub in der Attack-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        AttackComponent attackComponent = player.getComponent(AttackComponent.class);
        attackComponent.setLifeSteal(attackComponent.getLifeSteal() + 0.01);
    }
}
