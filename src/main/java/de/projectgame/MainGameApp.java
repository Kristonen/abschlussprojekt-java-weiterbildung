package de.projectgame;

import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.SpawnData;
import de.projectgame.collisions.CollisionType;
import de.projectgame.register.ItemRegister;
import de.projectgame.enemy.EnemyFactory;
import de.projectgame.player.PlayerFactory;
import de.projectgame.register.UpgradeRegister;
import javafx.scene.paint.Color;

import static com.almasb.fxgl.dsl.FXGLForKtKt.*;

/**
 * Hauptklasse des Spiels, sogesehen das Hauptfenster/Hauptszene
 */
public class MainGameApp extends GameApplication {
    /** Einstellungen für das Spiel werden vorbereitet.
     * Name und Version werden vergeben
     * Auflösung wird gesetzt (1920x1080 16:9)
     * Spiel wird auf Vollbildmodus gesetzt
     * Menü wird angemacht (beim Starten des Spiels, dass der Spieler nicht direkt in Spiel startet)*/
    @Override
    protected void initSettings(GameSettings gameSettings) {
        gameSettings.setTitle("UltimateGame");
        gameSettings.setVersion("0.1");
        gameSettings.setWidth(1920);
        gameSettings.setHeight(1080);
        gameSettings.setFullScreenAllowed(true);
        gameSettings.setFullScreenFromStart(true);
        gameSettings.setMainMenuEnabled(true);
    }
    /** Setzt alle Details für das Spiel.
     * Hintergrundfarbe wird gesetzt.
     * Factories werden erstellt und hinzugefügt.
     * Spieler wird erstellt.
     * Kamera wird bereitgemacht und auf fokussiert den Spieler.
     * UpgradeRegistier wird dem Spiel bereitgestellt.
     * */
    @Override
    protected void initGame() {
        getGameScene().setBackgroundColor(Color.DARKKHAKI);

        getGameWorld().addEntityFactory(new PlayerFactory());
        getGameWorld().addEntityFactory(new EnemyFactory());

        Entity player = spawn("player", new SpawnData(200, 200));

        FXGL.set("player", player);
        getGameScene().getViewport().bindToEntity(player,
                getAppWidth()/2.0, getAppHeight()/2.0);
        getGameScene().getViewport().setLazy(true);
        getGameScene().getViewport().setZoom(1.5);

        UpgradeRegister upgrades = new UpgradeRegister();
        upgrades.getUpgrades().forEach(upgrade -> {
            System.out.println(upgrade);
        });
        ItemRegister itemRegister = new ItemRegister();
        FXGL.set("items", itemRegister);
        FXGL.set("upgrades", upgrades);
        FXGL.loopBGM("music.mp3");
    }

    @Override
    protected void initInput() {

    }
    /** Gravitation wird auf 0 gesetzt, da es sich um einen Top-Down-Shooter handelt.
     * Alle zu behandelnden Kollisionen werden hinzugefügt.*/
    @Override
    protected void initPhysics() {
        FXGL.getPhysicsWorld().setGravity(0, 0);
        getPhysicsWorld().addCollisionHandler(CollisionType.PLAYER_ENEMY);
        getPhysicsWorld().addCollisionHandler(CollisionType.PLAYERBULLET_ENEMY);
        getPhysicsWorld().addCollisionHandler(CollisionType.PLAYER_GEM);
        getPhysicsWorld().addCollisionHandler(CollisionType.ENEMYBULLET_PLAYER);
    }
    /** Startet das Spiel*/
    public static void main(String[] args) {
        launch(args);
    }
}
