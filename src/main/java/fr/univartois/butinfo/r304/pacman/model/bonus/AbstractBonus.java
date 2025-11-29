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
import fr.univartois.butinfo.r304.pacman.model.PacGommes;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe abstraite {@link AbstractBonus} fournit une implémentation de base pour tous
 * les bonus du jeu.
 * Un bonus est un objet animé qui peut être collecté par Pac-Man et qui lui applique
 * un effet temporaire ou permanent.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public abstract class AbstractBonus extends AbstractAnimated implements IBonus {

    /**
     * Crée un nouveau bonus.
     *
     * @param game La jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public AbstractBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Lorsqu'un objet entre en collision avec ce bonus.
     *
     * @param other L'objet qui entre en collision avec ce bonus.
     */
    @Override
    public void onCollisionWith(IAnimated other) {
        other.collideWithBonus(this);
    }

    /**
     * Lorsque Pac-Man entre en collision avec ce bonus.
     *
     * @param pacman Le Pac-Man qui entre en collision avec ce bonus.
     */
    public void collideWithPacMan(Pacman pacman) {
        if (!isDestroyed()) {
            setDestroyed(true);
            applyTo(pacman);
            game.bonusEaten(this);
        }
    }

    /**
     * Lorsqu'un fantôme entre en collision avec ce bonus.
     *
     * @param fantome Le fantôme qui entre en collision avec ce bonus.
     */
    @Override
    public void collideWithFantomes(Fantomes fantome) {
        // Pas d'effet sur les fantômes
    }

    /**
     * Lorsqu'une pac-gomme entre en collision avec ce bonus.
     *
     * @param pacgomme La pac-gomme qui entre en collision avec ce bonus.
     */
    @Override
    public void collideWithPacGommes(PacGommes pacgomme) {
        // Pas d'effet avec les pac-gommes
    }

    /**
     * Lorsqu'un bonus entre en collision avec ce bonus.
     *
     * @param bonus Le bonus qui entre en collision avec ce bonus.
     */
    @Override
    public void collideWithBonus(Object bonus) {
        // Pas d'effet entre bonus
    }
}
