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

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe {@link SpeedBonus} représente un bonus permettant à Pac-Man
 * de se déplacer temporairement plus vite.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class SpeedBonus extends AbstractBonus {

    /**
     * La durée du bonus en millisecondes (5 secondes).
     */
    private static final long DURATION = 5000L;

    /**
     * Le multiplicateur de vitesse appliqué à Pac-Man.
     */
    private static final double SPEED_MULTIPLIER = 1.5;

    /**
     * Crée un nouveau bonus de vitesse.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public SpeedBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Applique le bonus de vitesse à Pac-Man.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus.
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Sauvegarde la vitesse actuelle
        double originalSpeed = pacman.getHorizontalSpeed();
        
        // Augmente la vitesse
        pacman.setHorizontalSpeed(originalSpeed * SPEED_MULTIPLIER);
        pacman.setVerticalSpeed(pacman.getVerticalSpeed() * SPEED_MULTIPLIER);
        
        // Programmation de la fin du bonus après DURATION ms
        scheduleRevertion(() -> {
            pacman.setHorizontalSpeed(originalSpeed);
            pacman.setVerticalSpeed(originalSpeed);
        });
    }

    /**
     * Planifie l'exécution d'une action après la durée du bonus.
     *
     * @param action L'action à exécuter.
     */
    private void scheduleRevertion(Runnable action) {
        javafx.animation.PauseTransition pause = new javafx.animation.PauseTransition(
                javafx.util.Duration.millis(DURATION));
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
        return "Speed Boost";
    }
}
