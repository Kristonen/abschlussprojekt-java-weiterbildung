package de.projectgame.drop.items;

import com.almasb.fxgl.entity.Entity;

/**
 * Abstrakte Klasse für Items
 * Beinhaltet 2 Methoden:
 *      pickUp: Logik für das aufheben des Item (z.B: MedizinPäckchen -> Heilt den Spieler)
 *      drop: Logik bzw. Erstellung der Entity die das Item darstellt
 */
public abstract class Item {
    public abstract void pickUp(Entity player);

    public abstract Entity drop(double positionX, double positionY);

}
