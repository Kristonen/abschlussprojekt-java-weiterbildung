package de.projectgame.enemy.behave;

import com.almasb.fxgl.entity.Entity;
import de.projectgame.enemy.EnemyComponent;

/**
 * Interface, für die verschiedenen Verhaltensweisen von Gegner
 * <pre>
 *     Zum Beispiel:
 *          Nahkampf, Fernkampf, Charge, etc
 * </pre>
 */
public interface EnemyBehavior {
    /** Logik für das Verhalten des Gegners*/
    void behave(EnemyComponent enemy);
}
