package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.upgrade.UpgradeMenuCreator;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Komponente, die die Aufnahme von Drops (Gegenstände die von Gegner fallen gelassen wurde,
 *  siehe DropComponent) regelt.
 */
public class CollectComponent extends Component {
    /** Derzeitiger Wert von gesammelten Gems*/
    private int value;
    /** Wert der benötigt wird bis zum nächsten Level-Up*/
    private int nextLevel = 10;
    /** Derzeitiges Level*/
    private int level = 1;
    /** Wird das Menü angezeigt*/
    private boolean showingMenu;
    /** Multiplikator für Gems*/
    private int multiplikator = 1;
    /** Erhöht das 'value' und schaut nach, ob das nächste Level erreicht wurde.
     * Falls ja, wird das Spiel pausiert und das Upgradefenster geöffnet.
     * Falls das aktuelle Level durch 5 teilbar ist, wird auch der Schwierigkeitsgrad im Spiel erhöht.
     * Aktualisiert die UI am Ende.*/
    public void increaseValue(int value){
        this.value += value * multiplikator;
        Entity player = FXGL.geto("player");
        player.getComponent(UIAttachComponent.class).updateCollectbar(this);
        handleNewValue();
    }
    /** Überprüft, ob ein Level aufstieg vorhanden ist
     * Falls ja, wird das Level erhöht, Ziel zum nächsten Level um 20 erhöht und das Upgrade-Auswahl-Menü
     * aufgerufen.
     * Zum Schluss wird die Difficult-Komponent geholt und die Schwierigkeit aktualisiert.*/
    public void handleNewValue(){
        if(value >= nextLevel){
            Entity player = FXGL.geto("player");
            nextLevel += 20;
            value = 0;
            level += 1;
            showingMenu = true;
            FXGL.getGameController().pauseEngine();
            UpgradeMenuCreator.createBetterMenu();

            DifficultComponent difficultComponent = player.getComponent(DifficultComponent.class);
            difficultComponent.increaseDifficulty(level);
            
            ShootingComponent shootingComponent = player.getComponent(ShootingComponent.class);
            shootingComponent.setCanShoot(true);
            player.getComponent(UIAttachComponent.class).updateCollectbar(this);
        }
    }
    /** Genutzt für das Upgrade und Item zum Level aufstieg. Setzt einfach nur das Value auf den Wert
     * des nächsten Levels und ruft handleNewValue() auf.*/
    public void upgradeLevelUp(){
        value = nextLevel;
        if(showingMenu){
            Timeline time = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
                handleNewValue();
            }));
            time.play();
        } else{
            handleNewValue();
        }
    }
    /** Getter für den Multiplikator*/
    public int getMultiplikator() {
        return multiplikator;
    }
    /** Setter für den Multiplikator*/
    public void setMultiplikator(int multiplikator) {
        this.multiplikator = multiplikator;
    }

    /** Getter für das Attribute 'value'*/
    public int getValue() {
        return value;
    }
    /** Getter für das Attribute 'nextLevel'*/
    public int getNextLevel() {
        return nextLevel;
    }
    /** Getter fyr das Attribute 'level'*/
    public int getLevel() {
        return level;
    }
    /** Setter für den showingMenu*/
    public void setShowingMenu(boolean showingMenu) {
        this.showingMenu = showingMenu;
    }
}
