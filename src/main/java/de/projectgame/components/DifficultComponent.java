package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.Spawns;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.annotation.SpawnDetails;
import de.projectgame.enemy.EnemyFactory;
import de.projectgame.enemy.SpawnerComponent;
import de.projectgame.pojo.EnemyData;
import de.projectgame.register.Register;

import java.util.*;

/**
 * Komponente, die den Schwierigkeitsgrad im Spiel handhabt.
 */
public class DifficultComponent extends Component implements Register {
    /** Map von Gegner-Namen und deren Maximum bei der Initialisierung */
    private Map<Integer, List<EnemyData>> enemies = new HashMap<>();
    /** Liste von Spawn-Komponenten*/
    private List<SpawnerComponent> spawnerComponents = new ArrayList<>();
    /** Konstruktor, der alle Spawns von Gegnern sucht und diese bereitstellt*/
    public DifficultComponent(){
        scanAndRegister();
        updateGameDifficulty(1);
    }
    /** Fügt zum Spiel einen neuen Spawner hinzu*/
    private void updateGameDifficulty(int level) {
        if(enemies.containsKey(level)){
            List<EnemyData> dataList = enemies.get(level);
            for(EnemyData data : dataList){
                Entity spawner = FXGL.spawn("spawner");
                SpawnerComponent spawnerComponent = spawner.getComponent(SpawnerComponent.class);
                spawnerComponent.setNameOfEnemy(data.getName());
                spawnerComponent.setMaximum(data.getMaximumForSpawner());
                spawnerComponent.setIncreaserPerLevel(data.getIncreasePerLevel());
                spawnerComponent.setReady(true);
                spawnerComponents.add(spawnerComponent);
            }

        }
    }
    /** Wird aufgerufen, wenn der Schwierigkeitsgrad erhöht wird
     * Alle vorhandenen Spawner, spawnen nun aller bei jeden Level 1 Gegner mehr!*/
    public void increaseDifficulty(int level){
        spawnerComponents.forEach(spawnerComponent -> {
            spawnerComponent.setMaximum(spawnerComponent.getMaximum() + spawnerComponent.getIncreaserPerLevel());
        });
        updateGameDifficulty(level);
    }
    /** Füllt die Map mit dem Level als Key und den wichtigsten Daten für den Spawner als value
     * Beispiel: {1: EnemyData[name = "Einfacher Gegner", maximum = 5]}
     * Das Beispiel sagt aus, dass bei Level 1 ein Spawner für "Einfacher Gegner" erstellt wird, der 5 von denen
     * spawnt*/
    @Override
    public void scanAndRegister(){
        Class<?> factory = EnemyFactory.class;
        var methods = factory.getDeclaredMethods();
        for(int i = 0; i < methods.length; i++){
            String value = methods[i].getAnnotation(Spawns.class).value();
            if(value.equals("spawner")){
                continue;
            }
            int level = methods[i].getAnnotation(SpawnDetails.class).level();
            int maximum = methods[i].getAnnotation(SpawnDetails.class).maximum();
            int increaserPerLevel = methods[i].getAnnotation(SpawnDetails.class).increaserPerLevel();
            EnemyData data = new EnemyData(value, maximum, increaserPerLevel);
            if(enemies.containsKey(level)){
                enemies.get(level).add(data);
            } else{
                List<EnemyData> dataList = new ArrayList<>();
                dataList.add(data);
                enemies.put(level, dataList);
            }
        }
    }

}
