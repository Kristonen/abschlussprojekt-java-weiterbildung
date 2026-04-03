package de.projectgame.drop;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.texture.Texture;
import javafx.scene.paint.Color;

/**
 * Edelstein-Typen als Enum, beinhaltet verschiedenste Typen die ihre eigenen Werte habe
 */
public enum GemType {
    MURKY(5, Color.GREENYELLOW, 10, "murkyGem.png"),
    MILKY(10, Color.GHOSTWHITE, 10, "milkyGem.png"),
    PALE(20, Color.BLUEVIOLET, 10, "paleGem.png"),
    FLAWLESS(50, Color.FORESTGREEN, 10, "flawlessGem.png");
    /** Wert des Edelsteins*/
    private int value;
    /** Farbe des Edelsteins (veraltet)*/
    private Color color;
    /** Größe des Edelsteins (nicht richtig implementiert)*/
    private int size;
    /** Name des Bilds was genutzt wird für den Edelstein (soll color ersetzen)*/
    private String textureName;
    /** Konstruktor, der alle Attribute von dem Edelstein-Typen setzt*/
    GemType(int value, Color color, int size, String nameOfPNG){
        this.value = value;
        this.color = color;
        this.size = size;
        this.textureName = nameOfPNG;
    }
    /** Getter für den Wert des Edelsteins*/
    public int getValue() {
        return value;
    }
    /** Getter für die Farbe des Edelsteins*/
    public Color getColor() {
        return color;
    }
    /** Getter für die Größe des Edelsteins*/
    public int getSize() {
        return size;
    }
    /** Getter fyr den Namen des Bildes vom Edelstein*/
    public String getTextureName() {
        return textureName;
    }
    /** Gibt deinen bestimmten Edelstein-Typen zurück, anhand der Chance.
     * Chance sollte dabei am besten zwischen 0 - 100 sein*/
    public static GemType getGemTypeByChance(int chance){
        if(chance < 5){
            return FLAWLESS;
        } else if(chance < 15){
            return PALE;
        } else if(chance < 30){
            return MILKY;
        }
        return MURKY;
    }
}
