package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
import fr.univartois.butinfo.r304.pacman.model.animated.GhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;

/**
 * Patron de conception : Fabrique Abstraite.
 * Permet de créer les familles d'objets (Carte, Stratégie fantôme, Bonus) pour chaque niveau.
 */
public interface GameElementFactory {

    /**
     * Crée le générateur de carte pour le niveau courant.
     * @return L'interface ILabyrinthe, le contrat que tous les générateurs doivent respecter.
     */
    ILabyrinthe createLabyrinthGenerator(); // <-- LE NOM DE LA MÉTHODE CORRECTE

    /**
     * Crée la stratégie de déplacement des fantômes pour le niveau courant.
     * @return La stratégie de mouvement.
     */
    GhostMoveStrategy createGhostMoveStrategy();

    /**
     * Crée la stratégie de gestion des bonus pour le niveau courant.
     * @return La stratégie de bonus.
     */
    IBonus createBonusStrategy();

    /**
     * Obtient la vitesse initiale des fantômes pour ce niveau.
     */
    int getInitialGhostSpeed();

    /**
     * Obtient la fréquence d'apparition des bonus pour ce niveau.
     */
    int getBonusFrequency();
}