package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.ShootingComponent;

/**
 * Upgrade-Klasse, der die Angriffsgeschwindigkeit vom Spieler verbessert
 */
@UpgradeAdder(rarity = 1)
public class AttackCooldownUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public AttackCooldownUpgrade(){
        name = "Schneller Angreifen";
        description = "Erhöht die Angriffsgeschwindigkeit um 10%.";
        icon = "attackspeed.png";
    }
    /** Erhöht in der Shooting-Komponente die Angriffsgeschwindigkeit, bzw reduziert damit man kürzer warten muss*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        ShootingComponent shootingComponent = player.getComponent(ShootingComponent.class);
        shootingComponent.setAttackSpeed(shootingComponent.getAttackSpeed() - shootingComponent.getAttackSpeed() * 0.1);
    }
}
