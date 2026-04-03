package de.projectgame.player;
import com.almasb.fxgl.entity.component.Component;
import de.projectgame.components.ShootingComponent;

/**
 * Komponente für den Spieler, die derzeit nicht viel macht, außer das Schießen handhabt
 */
public class PlayerComponent extends Component {
    /** Ruft die shoot()-Methode in der ShootingComponent auf*/
    public void shoot(){
        entity.getComponent(ShootingComponent.class).shoot(entity);
    }
}
