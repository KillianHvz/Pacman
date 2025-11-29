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
 * La classe {@link ScoreMultiplierBonus} représente un bonus permettant
 * de multiplier temporairement les points gagnés en mangeant des gommes.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class ScoreMultiplierBonus extends AbstractBonus {

    /**
     * La durée du bonus en millisecondes (4 secondes).
     */
    private static final long DURATION = 4000L;

    /**
     * Le multiplicateur de score appliqué.
     */
    private static final double SCORE_MULTIPLIER = 2.0;

    /**
     * Crée un nouveau bonus de multiplicateur de score.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public ScoreMultiplierBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Applique le bonus de multiplicateur de score à Pac-Man.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus.
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Applique le multiplicateur au score actuel
        pacman.getScore().set((int) (pacman.getScore().get() * SCORE_MULTIPLIER));
        
        // Note: Pour une implémentation plus complète, on pourrait utiliser un système
        // de flags pour multiplier les points futurs des gommes pendant DURATION ms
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
        return "Score Multiplier x2";
    }
}
