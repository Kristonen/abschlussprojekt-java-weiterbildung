package de.projectgame.pojo;

/**
 * DTO - Für die Erstellung unterschiedlicher Projektile damit nicht mehr einfach handisch dies
 * geschieht
 * <pre>
 *      Idee dahinter: Spieler, Fähigkeiten und Gegner (mit Fernkampf-Verhalten) sollen ein Objekt
 *      dieser Klasse in einer Komponente haben (z.B. ShootingComponent) und beim erstellen eines
 *      Projektils holt sich die Komponente einfach das Aussehen des Projektils aus dieser Klasse
 *
 *      <h2>WICHTIG</h2>
 *      <b>Diese Klasse wird nicht im Projekt verwendet</b>
 *
 * </pre>
 *
 * @param <T>
 */
public class BulletData<T> {
    private T bulletShape;
    public BulletData(T bulletShape){
        this.bulletShape = bulletShape;
    }

    private T getBulletShape(){
        return bulletShape;
    }
}
