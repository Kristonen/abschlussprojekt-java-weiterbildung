package de.projectgame.upgrade;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import de.projectgame.components.CollectComponent;
import de.projectgame.register.UpgradeRegister;
import de.projectgame.upgrade.upgrades.Upgrade;
import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.util.List;

/**
 * Klasse, die eine UI für die Upgrades erstellt und anzeigt.
 * TODO REFACTOR nicht statisch + mehr aufteilen auf weitere Methoden
 */
public class UpgradeMenuCreator {
    /** Anzeige für die Upgrades*/
    private static StackPane overlay;
    /** Erstellt eine UI für die Upgrades und pausiert das Spiel*/
    public static void createBetterMenu(){
        overlay = new StackPane();
        overlay.setPrefSize(FXGL.getAppWidth(), FXGL.getAppHeight());
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.75);");

        FadeTransition fadeIn = new FadeTransition(Duration.millis(500), overlay);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();


        Text title = new Text("Wähle ein Upgrade!");
        title.setFont(Font.font(50));
        title.setFill(Color.WHITE);

        HBox upgradesBox = new HBox(30);
        upgradesBox.setAlignment(Pos.CENTER);

//        for(int i = 1; i < 4; i++){
//            Rarity rarity = Rarity.values()[i];
//            upgradesBox.getChildren().add(creatingUpgradeSlot(rarity));
//        }
        UpgradeRegister register = FXGL.geto("upgrades");
        List<Upgrade> upgrades = register.getUpgradesForMenu();

        upgrades.forEach(upgrade -> {
            StackPane slot = creatingUpgradeSlot(upgrade, register);
            upgradesBox.getChildren().add(slot);
        });

//        for (int i = 0; i < 3; i++) {
//            upgradesBox.getChildren().add(creatingUpgradeSlot(upgrades.get(i)));
//        }

        VBox box = new VBox(40, title, upgradesBox);
        box.setAlignment(Pos.CENTER);

        overlay.getChildren().add(box);
        FXGL.addUINode(overlay);
    }
    /** Erstellt ein Slot für ein Upgrade*/
    private static StackPane creatingUpgradeSlot(Upgrade upgrade, UpgradeRegister register){
        Rarity rarity = upgrade.getRarity();
        Color borderColor = getRarityColor(rarity, 1.0);
        Color innerColor = getRarityColor(rarity, 0.25);

        Rectangle background = new Rectangle(300, 400);
        background.setArcWidth(25);
        background.setArcHeight(25);
        background.setFill(Color.web("#2B2B2B"));
//        background.setFill(innerColor);
        background.setStroke(Color.LIGHTGRAY);
//        background.setStroke(borderColor);
        background.setStrokeWidth(2);
        background.setEffect(new DropShadow(10, borderColor));


        if(rarity == Rarity.RARE){
            addGlowEffect(background, rarity, 5, 20);
        }

        if(rarity == Rarity.EPIC){
            addGlowEffect(background, rarity, 10, 30);
        }

        if(rarity == Rarity.LEGENDARY){
            addGlowEffect(background, rarity, 15, 50);
        }

        var image = FXGL.image(upgrade.getIcon());
        ImageView icon = new ImageView(image);
        icon.setFitWidth(64);
        icon.setFitHeight(64);
        icon.setSmooth(true);
        icon.setPreserveRatio(true);

        Label name = new Label(upgrade.getName());
        name.setTextFill(Color.WHITE);
        name.setFont(Font.font(20));

        Label description = new Label(upgrade.getDescription());
        description.setTextFill(Color.LIGHTGRAY);
        description.setWrapText(true);
        description.setMaxWidth(250);
        description.setAlignment(Pos.CENTER);
        description.setFont(Font.font(12));

//        Rarity rarity = Rarity.RARE;
        Label rarityLabel = new Label(rarity.name());
        rarityLabel.setTextFill(getRarityColor(rarity, 1.0));
        rarityLabel.setFont(Font.font(30));


        VBox content = new VBox(50, icon, name, description, rarityLabel);
        content.setAlignment(Pos.CENTER);
        UpgradeSlot slot = new UpgradeSlot(upgrade, background, content);

        slot.setOnMouseEntered(e -> background.setFill(Color.web("#3A3A3A")));
        slot.setOnMouseExited(e -> background.setFill(Color.web("#2B2B2B")));

//        slot.setOnMouseEntered(e -> background.setStroke(getRarityColor(rarity, 1.0).brighter()));
//        slot.setOnMouseExited(e -> background.setStroke(borderColor));

        slot.setOnMouseClicked(e -> {
            selectUpgrade(slot);
            slot.getUpgrade().upgrade();
            if(slot.getUpgrade().isOnlyUseOnce()){
                register.getUpgrades().remove(slot.getUpgrade());
            }
            register.unlockRequirementUpgrades(upgrade);
        });
        return slot;
    }
    /** Animation die ausgeführt wird, wenn ein Upgrade ausgewählt wurde*/
    private static void selectUpgrade(StackPane card){
        ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
        scale.setFromX(1);
        scale.setFromY(1);
        scale.setToX(1.1);
        scale.setToY(1.1);
        scale.setAutoReverse(true);
        scale.setCycleCount(2);
        scale.setOnFinished(event -> {
            fadeOutAndResume();
        });
        scale.play();
        FXGL.play("upgrade.wav");
    }
    /** Animation die auftaucht, wenn das Spiel wieder fortgesetzt wird*/
    private static void fadeOutAndResume(){
        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), overlay);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> {
            FXGL.removeUINode(overlay);
            FXGL.getGameController().resumeEngine();
            Entity player = FXGL.geto("player");
            CollectComponent collector = player.getComponent(CollectComponent.class);
            collector.setShowingMenu(false);
        });
        fadeOut.play();
    }
    /** Erstellt Glüheffekte mit unterschiedlicher Stärke und Seltenheit*/
    private static void addGlowEffect(Rectangle background, Rarity rarity, int start, int stop){
        Color base = getRarityColor(rarity, 1.0);

        DropShadow glow = new DropShadow(20, getRarityColor(rarity, 1.0));
        background.setEffect(glow);

        Timeline pulse = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(glow.radiusProperty(), start)),
                new KeyFrame(Duration.seconds(1.0), new KeyValue(glow.radiusProperty(), stop))
        );

        pulse.setAutoReverse(true);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();
    }
    /** Gibt einen die Farbe für Seltenheit mit jeweiligen Alpha-Wert (oder Transparenz)*/
    private static Color getRarityColor(Rarity rarity, double opacity){
        Color color = Color.web(Rarity.COMMON.getColor(), opacity);
        switch (rarity){
            case COMMON -> color = Color.web(Rarity.COMMON.getColor(), opacity);
            case RARE -> color = Color.web(Rarity.RARE.getColor(), opacity);
            case EPIC -> color = Color.web(Rarity.EPIC.getColor(), opacity);
            default -> color = Color.web(Rarity.LEGENDARY.getColor(), opacity);
        }
        return color;
    }
}

