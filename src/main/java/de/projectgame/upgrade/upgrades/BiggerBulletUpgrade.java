package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.ShootingComponent;

/**
 * Upgrade-Klasse, vergrößert das Projektil
 */
@UpgradeAdder
public class BiggerBulletUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public BiggerBulletUpgrade(){
        name = "Größere Geschosse";
        description = "Erhöht die größe deiner Geschosse um 1 Pixel.";
        icon = "biggerbullet.png";
    }
    /** Vergrößert das Projektil um 1 Pixel*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        ShootingComponent shootingComponent = player.getComponent(ShootingComponent.class);
        shootingComponent.setSize(shootingComponent.getSize() + 1);
    }
}
