package de.projectgame.register;
import com.almasb.fxgl.dsl.FXGL;
import de.projectgame.annotation.UpgradeAdder;
import de.projectgame.upgrade.Rarity;
import de.projectgame.upgrade.upgrades.RequirementUpgrade;
import de.projectgame.upgrade.upgrades.Upgrade;
import org.reflections.Reflections;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Klasse, die alle existierenden Upgrades (Klassen die eine UpgradeAdder-Annotation besitzen) bei sich aufnimmt
 * <pre>
 *     Durch Annotation und dieser Klasse ist es möglich ganz einfach selber Upgrades zum Spiel hinzuzufügen.
 *     Wie macht man das:
 *     1. Man erstellt im Package de.projectgame.upgrade.upgrades eine neue Klasse
 *     2. Man lässt diese von Upgrade oder RequirementUpgrade erben
 *     3. Man implementiert die upgrade-Methode
 *     4. Man fügt der Klasse noch die UpgradeAdder Annotation hinzu
 *     5. Fertig :)
 * </pre>
 */
public class UpgradeRegister implements Register {
    /** Liste aller Upgrades*/
    private List<Upgrade> upgrades = new ArrayList<>();
    /** Konstruktor der eine Methode aufruft, die Upgrades in die Liste hinzufügt*/
    public UpgradeRegister(){
        scanAndRegister();
        printAmountOfRarities();
    }
    /** Hier wird durch ein Package gegangen und nach alle Klassen gesucht, die die UpgradeAdder-Annotation
     * besitzen. Von diesen Klassen wird ein Objekt erstellt und dann der Liste hinzugefügt.*/
    public void scanAndRegister(){
        Reflections reflections = new Reflections("de.projectgame.upgrade.upgrades");
        Set<Class<?>> annotatedClasses = reflections.getTypesAnnotatedWith(UpgradeAdder.class);

        for(Class<?> classy : annotatedClasses){
            if(Upgrade.class.isAssignableFrom(classy)){
                try{
                    Upgrade upgrade = (Upgrade) classy.getDeclaredConstructor().newInstance();
                    upgrades.add(upgrade);
                } catch (Exception exception){
                    exception.printStackTrace();
                }

            }
        }
    }
    /** Hilfsmethode die Anzeigt, wie viele Upgrades mit bestimmter Seltenheit existieren*/
    private void printAmountOfRarities(){
        int common = 0;
        int rare = 0;
        int epic = 0;
        int legendary = 0;

        for(Upgrade upgrade : upgrades){
            switch (upgrade.getRarity()){
                case Rarity.COMMON -> common++;
                case Rarity.RARE -> rare++;
                case Rarity.EPIC -> epic++;
                case Rarity.LEGENDARY -> legendary++;
            }
        }

        System.out.println("COMMON: " + common);
        System.out.println("RARE: " + rare);
        System.out.println("EPIC: " + epic);
        System.out.println("LEGENDARY: " + legendary);
    }

    /** Erstellt eine kleinere Liste (max. 3) von Upgrades für die Upgrade-UI*/
    public List<Upgrade> getUpgradesForMenu(){
        int[] slotRarities = new int[3];
        slotRarities[0] = FXGL.random(1, 101);
        slotRarities[1] = FXGL.random(1, 101);
        slotRarities[2] = FXGL.random(1, 101);
        List<Upgrade> upgradesForMenu = new ArrayList<>();
        for (int i = 0; i < slotRarities.length; i++) {
            Rarity rarity = Rarity.getRarityByChance(slotRarities[i]);
            Upgrade upgrade = getRandomUpgradeByRarety(rarity);
            if(upgradesForMenu.contains(upgrade)){
                i--;
                continue;
            }
            upgradesForMenu.add(upgrade);
        }
        return upgradesForMenu;

    }

    /** Holt sich zufällige Upgrades mit bestimmten Seltenheitsgrad raus*/
    private Upgrade getRandomUpgradeByRarety(Rarity rarity){
        while (true){
            Upgrade upgrade = upgrades.get(FXGL.random(0, upgrades.size() - 1));
            if(upgrade instanceof RequirementUpgrade requireUpgrade && !requireUpgrade.isCanUsed()){
                continue;
            }
            if(upgrade.getRarity() == rarity){
                return upgrade;
            }
        }
    }
    /** Getter für Liste aller Upgrades*/
    public List<Upgrade> getUpgrades() {
        return upgrades;
    }

    public void unlockRequirementUpgrades(Upgrade currentUpgrade) {
        for(Upgrade upgrade : upgrades){
            if(upgrade instanceof RequirementUpgrade requireUpgrade &&
                    requireUpgrade.getRequirementUpgrade() == currentUpgrade.getClass()){
                requireUpgrade.setCanUsed(true);
            }
        }
    }
}
