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

import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;

/**
 * L'interface {@link IBonus} définit le contrat pour tous les bonus que Pac-Man peut 
 * récupérer dans le jeu.
 *
 * @author Léo Monsterleet
 * @version 0.1.0
 */
public interface IBonus {

    /**
     * Applique le bonus à Pac-Man.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus.
     */
    void applyTo(Pacman pacman);

    /**
     * Retourne la durée du bonus en millisecondes.
     * Si le bonus est permanent, retourne -1.
     *
     * @return La durée du bonus en ms, ou -1 si permanent.
     */
    long getDuration();

    /**
     * Retourne le nom/type du bonus pour l'affichage ou le logging.
     *
     * @return Le nom du bonus.
     */
    String getBonusName();
}
