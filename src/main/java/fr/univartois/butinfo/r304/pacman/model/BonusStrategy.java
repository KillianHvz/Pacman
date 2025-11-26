package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.GameMap;

/**
 * Interface pour la stratégie de gestion des bonus (Patron Strategy).
 * Cette interface permet de définir différents comportements pour l'apparition
 * des bonus selon le niveau du jeu.
 */
public interface BonusStrategy {

    /**
     * Gère l'apparition éventuelle d'un bonus sur la carte.
     * Cette méthode doit déterminer si un bonus doit apparaître (selon une fréquence)
     * et l'ajouter à un emplacement libre de la carte.
     *
     * @param map La carte du jeu sur laquelle placer le bonus.
     */
    void handleBonusAppearance(GameMap map); 
}