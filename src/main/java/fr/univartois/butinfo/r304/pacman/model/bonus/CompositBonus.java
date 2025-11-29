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
import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@link CompositBonus} représente un super bonus contenant
 * plusieurs bonus à appliquer simultanément.
 * 
 * Cette implémentation du pattern Composite permet de créer des bonus complexes
 * combinant plusieurs effets. Par exemple, un super bonus peut regrouper :
 * - Un bonus de vitesse pour Pac-Man
 * - Un bonus de ralentissement des fantômes
 * - Un bonus de multiplicateur de score
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class CompositBonus extends AbstractBonus {

    /**
     * La liste des bonus contenus dans ce super bonus.
     */
    private final List<IBonus> bonuses = new ArrayList<>();

    /**
     * La durée du super bonus (la plus longue parmi les bonus contenus).
     */
    private long maxDuration = 0;

    /**
     * Crée un nouveau super bonus.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public CompositBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Ajoute un bonus à ce super bonus.
     *
     * @param bonus Le bonus à ajouter.
     */
    public void addBonus(IBonus bonus) {
        if (bonus != null) {
            bonuses.add(bonus);
            // Met à jour la durée maximale
            if (bonus.getDuration() > maxDuration) {
                maxDuration = bonus.getDuration();
            }
        }
    }

    /**
     * Applique tous les bonus contenus à Pac-Man.
     *
     * @param pacman Le Pac-Man qui reçoit les bonus.
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Applique chaque bonus contenu
        for (IBonus bonus : bonuses) {
            bonus.applyTo(pacman);
        }
    }

    /**
     * Retourne la durée du super bonus (la plus longue).
     *
     * @return La durée maximale en millisecondes.
     */
    @Override
    public long getDuration() {
        return maxDuration;
    }

    /**
     * Retourne le nom du super bonus.
     *
     * @return Le nom du super bonus.
     */
    @Override
    public String getBonusName() {
        StringBuilder sb = new StringBuilder("Super Bonus (");
        for (int i = 0; i < bonuses.size(); i++) {
            if (i > 0) {
                sb.append(" + ");
            }
            sb.append(bonuses.get(i).getBonusName());
        }
        sb.append(")");
        return sb.toString();
    }

    /**
     * Retourne le nombre de bonus contenus dans ce super bonus.
     *
     * @return Le nombre de bonus.
     */
    public int getNumberOfBonuses() {
        return bonuses.size();
    }

    /**
     * Retourne les bonus contenus dans ce super bonus.
     *
     * @return La liste des bonus contenus.
     */
    public List<IBonus> getBonuses() {
        return new ArrayList<>(bonuses);
    }
}
