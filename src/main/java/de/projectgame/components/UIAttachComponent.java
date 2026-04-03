package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.dsl.components.HealthDoubleComponent;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import com.almasb.fxgl.ui.ProgressBar;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Komponente, die das erstellen/updaten von UI-Elementen regelt, die auf den Spieler bezogen sind.
 */
public class UIAttachComponent extends Component {
    /** Lebensbalken des Spielers*/
    private ProgressBar healthBar;
    /** Wert der gesammelten Gems*/
    private ProgressBar collectBar;
    /** Label, was das Level des Spielers anzeigt*/
    private Label level;
    /** Vertikaler Behälter für collectBar und level*/
    private VBox box;
    /** Konstruktor, der Methoden zur Initialisierung von Lebensbalken und Gembalken aufruft*/
    public UIAttachComponent(HealthDoubleComponent health, CollectComponent collector){
        initHealthbar(health);
        initUpgradeBar(collector);
    }
    /** Initalisiert den Lebensbalken für den Spieler*/
    private void initHealthbar(HealthDoubleComponent health){
        healthBar = new ProgressBar();
        healthBar.setWidth(200);
        healthBar.setHeight(15);
        healthBar.setFill(Color.RED);
        healthBar.setBackgroundFill(Color.BLACK);
        healthBar.setLabelVisible(true);
        healthBar.setCurrentValue(health.getValue());
        healthBar.setMaxValue(health.getMaxValue());

        FXGL.addUINode(healthBar, 20, 20);
    }
    /** Initalisiert den Wertebalken der Gems für den Spieler*/
    private void initUpgradeBar(CollectComponent collector){
        collectBar = new ProgressBar();
        collectBar.setWidth(200);
        collectBar.setHeight(15);
        collectBar.setFill(Color.CYAN);
        collectBar.setBackgroundFill(Color.BLACK);
        collectBar.setLabelVisible(true);
        collectBar.setCurrentValue(collector.getValue());
        collectBar.setMaxValue(collector.getNextLevel());
        int positionX = ((int)FXGL.getGameScene().getViewport().getWidth()) - 300 - 20;
        int positionY = 20;
        initLevelLabel();
        box = new VBox(20, collectBar, level);
//        box.setAlignment(Pos.TOP_RIGHT);
        box.setPadding(new Insets(20));
        box.setBackground(new Background(new BackgroundFill(
                Color.rgb(0, 0, 0, 0.35),
                new CornerRadii(12),
                Insets.EMPTY
        )));
        box.setEffect(new DropShadow(15, Color.rgb(0, 0,0, 0.6)));

        FXGL.addUINode(box, positionX, positionY);
    }
    /** Initialisiert das Label für das aktuelle Level des Spielers*/
    private void initLevelLabel(){
        level = new Label("Level: 1");
        level.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        level.setTextFill(Color.WHITE);
        level.setEffect(new DropShadow(10, Color.BLACK));
    }
    /** Updatet den Lebensbalken*/
    public void updateHealthbar(HealthDoubleComponent health){
        healthBar.setCurrentValue(health.getValue());
        healthBar.setMaxValue(health.getMaxValue());
    }
    /** Updatet den Wertebalken der Gems*/
    public void updateCollectbar(CollectComponent collector) {
        collectBar.setMaxValue(collector.getNextLevel());
        collectBar.setCurrentValue(collector.getValue());
        updateLevelLabel(collector);
    }
    /** Updatet das Level-Label des Spielers*/
    public void updateLevelLabel(CollectComponent collector){
        level.setText("Level: " + collector.getLevel());
    }
}
