package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.EntityType;
import de.projectgame.ability.AroundAbility;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AbilityComponent;
import de.projectgame.drop.items.Item;

@UpgradeAdder(rarity = 3, onlyUseOnce = true)
/**
 * Upgrade-Klasse, die die Igel-Attacke dem Spieler hinzufügt und 2 neue Upgrades freischaltet
 */
public class AroundAbilityUpgrade extends Upgrade {
    /** Konstruktor, der Name, Beschreibung, Bild und Seltenheit des Upgrades festlegt*/
    public AroundAbilityUpgrade(){
        name = "Fähigkeit Igelattacke";
        description = "Verschießt aller 5 Sekunden 8 Kugeln in alle Himmelsrichtungen";
        icon = "igel.png";
    }
    /** Fügt der Ability-Komponente die Igel-Attacke hinzu*/
    @Override
    public void upgrade() {
        AroundAbility aroundAbility = new AroundAbility(5, EntityType.PLAYER_BULLET);
        Entity player = FXGL.geto("player");
        player.getComponent(AbilityComponent.class).getAbilities().add(aroundAbility);
    }
}
