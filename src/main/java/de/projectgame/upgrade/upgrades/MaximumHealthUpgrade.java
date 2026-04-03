package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.UIAttachComponent;

/**
 * Upgrade-Klasse, die das maximale Leben des Spielers erhöht
 */
@UpgradeAdder
public class MaximumHealthUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public MaximumHealthUpgrade() {
        name = "Mehr Leben";
        description = "Erhöht das Leben um 5 Lebenspunkte.";
        icon = "heart.png";
    }
    /** Erhöht das Leben des Spielers in der Healt-Komponente
     * und aktualtisiert das UI*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
        health.setMaxValue(health.getMaxValue() + 5);
        health.setValue(health.getValue() + 5);

        UIAttachComponent uiComponent = player.getComponent(UIAttachComponent.class);
        uiComponent.updateHealthbar(health);
    }
}
