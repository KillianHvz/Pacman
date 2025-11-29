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
import fr.univartois.butinfo.r304.pacman.model.animated.PacmanInvulnerable;
import fr.univartois.butinfo.r304.pacman.model.animated.PacmanVulnerable;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe {@link InvincibilityBonus} représente un bonus permettant
 * à Pac-Man d'être temporairement invincible face aux fantômes.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class InvincibilityBonus extends AbstractBonus {

    /**
     * La durée du bonus en millisecondes (6 secondes).
     */
    private static final long DURATION = 6000L;

    /**
     * Crée un nouveau bonus d'invincibilité.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public InvincibilityBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Applique le bonus d'invincibilité à Pac-Man.
     * Pac-Man devient temporairement invincible.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus.
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Change l'état de Pac-Man pour le rendre invincible
        pacman.setEtat(new PacmanInvulnerable());
        
        // Reprogramme un retour à l'état vulnérable après DURATION ms
        javafx.animation.PauseTransition pause = 
            new javafx.animation.PauseTransition(javafx.util.Duration.millis(DURATION));
        pause.setOnFinished(e -> pacman.setEtat(new PacmanVulnerable()));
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
        return "Invincibility Shield";
    }
}
