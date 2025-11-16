/**
 * Ce fichier fait partie du projet projet-2025-2026.
 *
 * (c) 2025 enzo.lebas
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model.animated;


/**
 * La classe FleeingGhostState
 *
 * @author enzo.lebas
 *
 * @version 0.1.0
 */
public class FleeingGhostState extends AbstractGhostState{
    private static final long FLEE_DURATION = 3000; // 3 secondes
    private long startTime; 
    
    @Override
    public void onEnter(Fantomes ghost) {
        ghost.setSprite(ghost.getGame().getSpriteStore().getSprite("ghosts/afraid/1")); // changement de sprite pour un fantome effrayé
        ghost.setBaseSpeed(250.0); // vitesse augmente de 50
        startTime = System.currentTimeMillis(); // temps de départ
    }
    @Override
    public void onCollideWithPacman(Fantomes ghost, Pacman pacman) {
        //Pac-Man ne peut pas re-manger le fantôme dans cet état
    }
    
    @Override
    public void onLeave(Fantomes ghost) {
        if (System.currentTimeMillis() - startTime > FLEE_DURATION) { // fin du temps
            ghost.setState(new GhostInvulnerableState());
        }
        ghost.setBaseSpeed(200); // vitesse revient à la vitesse de base
    }
}

