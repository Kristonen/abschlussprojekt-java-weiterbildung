package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.ShootingComponent;

/**
 * Upgrade-Klasse, die die Geschwindigkeit vom Projektil erhöht
 */
@UpgradeAdder(rarity = 1)
public class ProjectileSpeedUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public ProjectileSpeedUpgrade(){
        name = "Geschossgeschwindigkeit";
        description = "Erhöht die Geschwindigkeit des Projektils um 7,5%";
        icon = "bulletspeed.png";
    }
    /** Erhöht die Geschwindigkeit des Projektils in der Shooting-Komponente*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        ShootingComponent shootingComponent = player.getComponent(ShootingComponent.class);
        double newSpeedOfBullet = shootingComponent.getSpeedOfBullet() + shootingComponent.getSpeedOfBullet() * 0.075;
        shootingComponent.setSpeedOfBullet(newSpeedOfBullet);
    }
}
