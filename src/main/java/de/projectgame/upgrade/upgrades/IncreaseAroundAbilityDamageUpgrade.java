package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.ability.Ability;
import de.projectgame.ability.AroundAbility;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AbilityComponent;

/**
 * RequirementUpgrade-Klasse, die den Schaden der Igel-Attacke erhöht
 */
@UpgradeAdder(rarity = 1)
public class IncreaseAroundAbilityDamageUpgrade extends RequirementUpgrade{
    /** Konstruktor, der Name, Beschreibung, Bild, Seltenheit und die benötigte Upgrade-Klasse des Upgrades festlegt*/
    public IncreaseAroundAbilityDamageUpgrade(){
        requirementUpgrade = AroundAbilityUpgrade.class;
        name = "Mehr Schaden Igel-Attacke";
        description = "Erhöht den Schaden der Igel-Attacke um 10;";
        icon = "igel.png";
    }
    /** Erhöht den Schaden der Igel-Attacke um 10*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        AbilityComponent abilityComponent = player.getComponent(AbilityComponent.class);
        Ability ability = abilityComponent.getAbilityByClass(AroundAbility.class);
        if(ability != null){
            AroundAbility aroundAbility = (AroundAbility) ability;
            aroundAbility.setDamage(aroundAbility.getDamage() + 10);
        }
    }
}
