package de.projectgame.register;

import de.projectgame.annotation.ItemAdder;
import de.projectgame.drop.items.Item;
import de.projectgame.upgrade.upgrades.Upgrade;
import org.reflections.Reflections;

import java.util.*;

/**
 * Register-Klasse, für alle Items
 *
 * <pre>
 *     Durch Annotation und dieser Klasse ist es möglich ganz einfach selber Items ins Spiel
 *     hinzuzufügen. Wie macht man das:
 *     1. Man erstellt im Package de.projectgame.drop.items eine neue Klasse
 *     2. Man lässt diese Klasse von Item erben
 *     3. Man implementiert die Methoden drop und pickUp
 *          drop = Was passiert beim Fallenlassen des Items?
 *          pickUp = Was passiert beim Aufheben des Items?
 *     4. Füge zur Klasse noch die Annoation @ItemAdder hinzu
 *     5. Fertig :)
 * </pre>
 */
public class ItemRegister implements Register{
    /** Collection an Klassen von items*/
    public List<Class<Item>> itemClasses = new ArrayList<>();
    /** Konstruktor der die scanAndRegister-Methode aufruft*/
    public ItemRegister(){
        scanAndRegister();
    }
    /** Holt sich ein zufälliges Item aus der Collection raus und versucht ein Objekt
     *  davon zu erstellen und gibt dies zurück
     *  Falls es nicht funktioniert, gibt es null zurück*/
    public Item getRandomItem(){
        Collections.shuffle(itemClasses);
        Class itemClass = itemClasses.get(new Random().nextInt(itemClasses.size()));
        Item returnItem = null;
        try{
            returnItem = (Item) itemClass.getDeclaredConstructor().newInstance();

        } catch (Exception exception){
            exception.printStackTrace();
        }
        return returnItem;
    }
    /** Scannt über Reflection in 'de.projectgame.drop.items' nach allen Klassen die die
     * Annotation 'ItemAdder' besitzen und fügt die Klasse in die Collection hinzu*/
    @Override
    public void scanAndRegister(){
        Reflections reflections = new Reflections("de.projectgame.drop.items");
        Set<Class<?>> annotatedClasses = reflections.getTypesAnnotatedWith(ItemAdder.class);

        for(Class<?> classy : annotatedClasses){
            if(Item.class.isAssignableFrom(classy)){
                Class<Item> itemClass = (Class<Item>)classy;
                itemClasses.add(itemClass);
            }
        }
    }
}
