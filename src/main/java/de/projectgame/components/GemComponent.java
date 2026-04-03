package de.projectgame.components;

import com.almasb.fxgl.entity.component.Component;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * Komponente, für Gegenstände die für das Leveln des Spielers genutzt werden.
 */
public class GemComponent extends Component {
    /** Wert des Gegenstandes*/
    private int value;
    /** Konstruktor, der den Wert für 'value' festlegt*/
    public GemComponent(int value) {
        this.value = value;
    }
    /** Getter für das Attribute 'value'*/
    public int getValue() {
        return value;
    }
}
