package de.projectgame.enemy;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.SpawnData;
import com.almasb.fxgl.entity.component.Component;
import javafx.geometry.Point2D;

/**
 * Komponente, die das Spawnen von Gegner handhaben soll
 */
public class SpawnerComponent extends Component {
    /** Maximale Anzahl an Gegnern*/
    private int maximum;
    /** Zurzeitige Anzahl*/
    private int current;
    /** Name des Gegners*/
    private String nameOfEnemy;
    /** Erhöht die Anzahl an Einheiten pro Level*/
    private int increaserPerLevel;
    /** Entscheidet, ob der Spawner überhaupt Spawnen darf*/
    private boolean ready;
    /** Konstruktor, der den Namen und die Anzahl festlegt*/
    public SpawnerComponent(String nameOfEnemy, int maximum){
        this.nameOfEnemy = nameOfEnemy;
        this.maximum = maximum;
        ready = false;
    }
    /** Per Frame, schaut ob Gegner gespawnt werden können und spawnt diese dann*/
    @Override
    public void onUpdate(double tpf) {
        if(current < maximum && ready){
            current++;
            Point2D position = createPosition();
            Entity enemy = FXGL.spawn(nameOfEnemy, new SpawnData(position));
            enemy.getComponent(EnemyComponent.class).setSpawner(this);
        }
    }
    /** Verringert die Anzahl von Gegner von diesen Spawner (wird vom Gegner beim Sterben aufgerufen)*/
    public void decreaseCount(){
        current--;
    }
    /** Erstellt eine zufällige Position für den Gegner, die Position ist außerhalb des Sichtfelds
     * und das immer 50 Pixel weg*/
    private Point2D createPosition(){
        double camX = FXGL.getGameScene().getViewport().getX();
        double camY = FXGL.getGameScene().getViewport().getY();
        double camWidth = FXGL.getGameScene().getViewport().getWidth();
        double camHeight = FXGL.getGameScene().getViewport().getHeight();
        double margin = 50;

        int side = FXGL.random(1, 4);
        double positionX = 0;
        double positionY = 0;
        switch(side){
            //Top
            case 1 -> {
                positionX = FXGL.random(camX, camX + camWidth);
                positionY = camY - margin;
            }
            //Bottom
            case 2 -> {
                positionX = FXGL.random(camX, camX + camWidth);
                positionY = camY + camHeight + margin;
            }
            //Right
            case 3 -> {
                positionX = camX + camWidth + margin;
                positionY = FXGL.random(camY, camY + camHeight);
            }
            //Left
            case 4 -> {
                positionX = camX - margin;
                positionY = FXGL.random(camY, camY + camHeight);
            }
        }

        return new Point2D(positionX, positionY);
    }
    /** Setter, für den Namen von Gegner bzw. der Spawns-Annotation (siehe EnemyFactory)*/
    public void setNameOfEnemy(String nameOfEnemy) {
        this.nameOfEnemy = nameOfEnemy;
    }
    /** Getter, für die Anzahl an neuen Gegner die per Level dazu kommen*/
    public int getIncreaserPerLevel() {
        return increaserPerLevel;
    }
    /** Setter, für die Anzahl an neuen Gegner die per Level dazu kommen*/
    public void setIncreaserPerLevel(int increaserPerLevel) {
        this.increaserPerLevel = increaserPerLevel;
    }
    /** Setter, ob der Spawner bereit ist zum Spawnen*/
    public void setReady(boolean ready) {
        this.ready = ready;
    }
    /** Getter, wie viel maximal gespawnt werden darf*/
    public int getMaximum() {
        return maximum;
    }
    /** Setter, wie viel maximal gespawnt werden darf*/
    public void setMaximum(int maximum) {
        this.maximum = maximum;
    }
}
