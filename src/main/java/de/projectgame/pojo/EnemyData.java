package de.projectgame.pojo;
/**
 * DTO - Beinhaltet alle nötigen Information für die Erstellung eines neuen Spawners
 * Kann man in record umwandeln
 * */
public class EnemyData {
    /** Name des Spawns (siehe EnemyFactory)*/
    private final String name;
    /** Maximum an Gegner die gespawnt werden soll*/
    private final int maximumForSpawner;
    /** Anzahl zur Erhöhung des Maximums pro Level*/
    private final int increasePerLevel;
    /** Konstruktor der alle Attribute setzt*/
    public EnemyData(String name, int maximumForSpawner, int increasePerLevel) {
        this.name = name;
        this.maximumForSpawner = maximumForSpawner;
        this.increasePerLevel = increasePerLevel;
    }
    /** Getter für den Namen des Spawns*/
    public String getName() {
        return name;
    }
    /** Getter für die maximale Anzahl an Gegner die gespawnt werden*/
    public int getMaximumForSpawner() {
        return maximumForSpawner;
    }
    /** Getter für die Anzahl der Erhöhung des Maximums pro Level*/
    public int getIncreasePerLevel() {
        return increasePerLevel;
    }
}
