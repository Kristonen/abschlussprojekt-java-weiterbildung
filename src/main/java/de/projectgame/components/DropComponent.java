package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.drop.GemItem;
import de.projectgame.drop.GemType;
import de.projectgame.drop.items.Item;
import de.projectgame.register.ItemRegister;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.Random;

/**
 * Komponente, die regelt was für ein Gegenstand ein Gegner fallen lässt.s
 */
public class DropComponent extends Component {
    private Item item;
    /** Konstruktor für DropComponent*/
    public DropComponent(){
        boolean canDrop = new Random().nextBoolean();
        if(!canDrop){
            return;
        }
        int whichItem = FXGL.random(0, 100);
        if(whichItem < 91){
            int chance = FXGL.random(0, 100);
            item = new GemItem(GemType.getGemTypeByChance(chance));
        } else{
            ItemRegister register = FXGL.geto("items");
            while(item == null){
                item = register.getRandomItem();
            }
        }
    }
    /** Spawnt den zu fallen gelassenen Gegenstand an der gewünschten Position*/
    public void drop(double positionX, double positionY){
        if(item != null){
            Entity itemEntity = item.drop(positionX, positionY);
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(20), event -> {
                itemEntity.removeFromWorld();
            }));
            timeline.play();
        }
    }
}
