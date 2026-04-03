package de.projectgame.components;

import com.almasb.fxgl.entity.component.Component;
import de.projectgame.drop.items.Item;

public class PickUpComponent extends Component {
    /** Item was die Fähigkeit zum Aufnehmen hat*/
    private Item item;
    /** Konstruktor der das Item setzt*/
    public PickUpComponent(Item item){
        this.item = item;
    }
    /** Getter für das Item*/
    public Item getItem() {
        return item;
    }
}
