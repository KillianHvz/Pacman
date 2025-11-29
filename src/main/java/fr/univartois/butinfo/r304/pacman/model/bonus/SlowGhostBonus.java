/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

/**
 * La classe {@link SlowGhostBonus} représente un bonus permettant aux fantômes
 * de se déplacer temporairement plus lentement.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class SlowGhostBonus extends AbstractBonus {

    /**
     * La durée du bonus en millisecondes (5 secondes).
     */
    private static final long DURATION = 5000L;

    /**
     * Le diviseur de vitesse appliqué aux fantômes.
     */
    private static final double SPEED_DIVISOR = 0.5;

    /**
     * Crée un nouveau bonus de ralentissement des fantômes.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public SlowGhostBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Applique le bonus de ralentissement à tous les fantômes.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus (non utilisé ici).
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Ralentit tous les fantômes
        for (IAnimated animated : game.getAnimatedObjects()) {
            if (animated instanceof Fantomes ghost) {
                double originalHorizontalSpeed = ghost.getHorizontalSpeed();
                double originalVerticalSpeed = ghost.getVerticalSpeed();
                
                ghost.setHorizontalSpeed(originalHorizontalSpeed * SPEED_DIVISOR);
                ghost.setVerticalSpeed(originalVerticalSpeed * SPEED_DIVISOR);
                
                // Mémoriser les vitesses originales pour les restaurer plus tard
                scheduleRevertion(() -> {
                    ghost.setHorizontalSpeed(originalHorizontalSpeed);
                    ghost.setVerticalSpeed(originalVerticalSpeed);
                });
            }
        }
    }

    /**
     * Planifie l'exécution d'une action après la durée du bonus.
     *
     * @param action L'action à exécuter.
     */
    private void scheduleRevertion(Runnable action) {
        PauseTransition pause = new PauseTransition(Duration.millis(DURATION));
        pause.setOnFinished(e -> action.run());
        pause.play();
    }

    /**
     * Retourne la durée du bonus.
     *
     * @return La durée du bonus en millisecondes.
     */
    @Override
    public long getDuration() {
        return DURATION;
    }

    /**
     * Retourne le nom du bonus.
     *
     * @return Le nom du bonus.
     */
    @Override
    public String getBonusName() {
        return "Slow Ghosts";
    }
}
