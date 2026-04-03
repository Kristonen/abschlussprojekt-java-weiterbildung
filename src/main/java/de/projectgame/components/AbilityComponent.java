package de.projectgame.components;

import com.almasb.fxgl.dsl.FXGL;
import com.almasb.fxgl.entity.Entity;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.ability.Ability;
import de.projectgame.ability.AroundAbility;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

/**
 * Komponente, die Fähigkeiten handhabt
 */
public class AbilityComponent extends Component {
    /** Liste an Fähigkeiten, die die Entity besitzt*/
    private List<Ability> abilities = new ArrayList<>();
    /** Die Entity die die Fähigkeiten ausführt*/
    private Entity caster;
    /** Konstruktor, wo der Ausführer der Fähigkeiten gesetzt wird*/
    public AbilityComponent(Entity caster){
        this.caster = caster;
    }
    /** Per Frame
     * Geht alle Fähigkeiten durch und schaut, ob diese ausgeführt werden können
     * Falls ja, wird die Fähigkeit ausgeführt, und ein Timer erstellt, wann die Fähigkeit wieder ausgeführt werden
     * kann*/
    @Override
    public void onUpdate(double tpf) {
        abilities.forEach(ability -> {
            if(ability.isCanCast()){
                ability.setCanCast(false);
                ability.cast(caster);
                Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(ability.getCooldown()), e -> {
                    ability.setCanCast(true);
                }));
                timeline.play();
            }
        });
    }
    /** Getter, für Collection von Fähigkeiten*/
    public List<Ability> getAbilities() {
        return abilities;
    }
    /** Holt sich eine Fähigkeit anhand der Klasse die übergeben wird*/
    public Ability getAbilityByClass(Class<?> abilityClass) {
        for (Ability ability : abilities) {
            if(ability.getClass() == abilityClass){
                return ability;
            }
        }
        return null;
    }
}
