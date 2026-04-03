package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AttackComponent;
import de.projectgame.components.InputComponent;
import de.projectgame.components.ShootingComponent;
import de.projectgame.components.UIAttachComponent;

/**
 * Upgrade-Klasse, erhöht einige Werte vom Spieler (Leben, Schaden, Angriffsgeschwindigkeit, Bewegungsgeschwindigkeit
 * aber kostet auch die Hälfte an Leben dem Spieler)
 */
@UpgradeAdder(rarity = 3)
public class DivineSacrificeUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public DivineSacrificeUpgrade(){
        name = "Göttliches Opfer";
        description = "Erhöht das maximale Leben um 10, den Schaden um 10, die " +
                "Angriffsgeschwindigkeit um 5% und die Bewegungsgeschwindigkeit um 10%." +
                " Aber kostet dich die Hälfte deiner Lebenspunkte.";
        icon = "divine.png";
    }
    /** Wie oben im Klassen-Kommentar beschrieben, wird hier die jeweiligen Komponenten geholt
     * und diese dem Upgrade entsprechend genutzt.*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");

        HealthDoubleComponent health = player.getComponent(HealthDoubleComponent.class);
        health.setMaxValue(health.getMaxValue() + 10);
        health.setValue(health.getValue() / 2);

        AttackComponent attack = player.getComponent(AttackComponent.class);
        attack.setDamage(attack.getDamage() + 10);

        ShootingComponent shoot = player.getComponent(ShootingComponent.class);
        shoot.setAttackSpeed(shoot.getAttackSpeed() - (shoot.getAttackSpeed() * 0.05));

        InputComponent input = player.getComponent(InputComponent.class);
        input.setSpeed(input.getSpeed() + (input.getSpeed() * 0.1));

        UIAttachComponent ui = player.getComponent(UIAttachComponent.class);
        ui.updateHealthbar(health);
    }
}
