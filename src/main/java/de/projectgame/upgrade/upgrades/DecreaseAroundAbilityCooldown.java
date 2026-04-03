package de.projectgame.upgrade.upgrades;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.ability.Ability;
import de.projectgame.ability.AroundAbility;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.components.AbilityComponent;

/**
 * RequierementUpgrade-Klasse, verringert die Abklingzeit von der Igel-Attacke
 */
@UpgradeAdder(rarity = 1)
/** Konstruktor, der Name, Beschreibung, Bild, Seltenheit und die benötigte Klasse des Upgrades festlegt*/
public class DecreaseAroundAbilityCooldown extends RequirementUpgrade{
    public DecreaseAroundAbilityCooldown(){
        requirementUpgrade = AroundAbilityUpgrade.class;
        name = "Verringere Igel-Attacke-Abklingszeit";
        description = "Verringert die Igel-Attacke-Abklingzeit um 6%";
        icon = "igel.png";
    }
    /** Verringert die Zeit, wie oft eine Fähigkeit ausgeführt wird*/
    @Override
    public void upgrade() {
        Entity player = FXGL.geto("player");
        AbilityComponent abilityComponent = player.getComponent(AbilityComponent.class);
        Ability ability = abilityComponent.getAbilityByClass(AroundAbility.class);
        if(ability != null){
            AroundAbility aroundAbility = (AroundAbility) ability;
            aroundAbility.setCooldown(aroundAbility.getCooldown() - (aroundAbility.getCooldown() * 0.06));
        }
    }
}
