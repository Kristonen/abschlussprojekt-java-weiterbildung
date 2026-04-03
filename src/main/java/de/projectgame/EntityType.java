package de.projectgame;
/** Entity-Typen für das Spiel (Kollision z.B.)
 * Werden beim Erstellen der Entities gegeben und z.B. im Kollisionshandler gehandhabt.
 * Siehe z.B. EnemyFactory und CollisionType*/
public enum EntityType {
    PLAYER, ENEMY, PLAYER_BULLET, ENEMY_BULLET, DROP
}
