package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.InputComponent;

/**
 * Upgrade-Klasse, die das Movement erhöht
 */
@UpgradeAdder
public class MovementUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public MovementUpgrade(){
        name = "Bewegungstempo erhöhen";
        description = "Erhöht die Bewegungsgeschwindigkeit um 5%";
        icon = "fast.png";
    }
    /** Erhöht die Geschwindigkeit des Spielers in der Input-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        InputComponent inputComponent = player.getComponent(InputComponent.class);
        inputComponent.setSpeed(inputComponent.getSpeed() + (inputComponent.getSpeed() * 0.05));
    }
}
