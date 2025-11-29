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
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe {@link DoorBonus} représente un bonus permettant d'ouvrir une porte
 * dans un mur du labyrinthe pendant une courte durée.
 * Cette porte offre une route d'échappage temporaire pour Pac-Man.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class DoorBonus extends AbstractBonus {

    /**
     * La durée du bonus en millisecondes (3 secondes).
     * Pendant cette durée, la porte reste ouverte.
     */
    private static final long DURATION = 3000L;

    /**
     * Crée un nouveau bonus de porte.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     */
    public DoorBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    /**
     * Applique le bonus de porte à Pac-Man.
     * Cette implémentation crée une ouverture temporaire dans le mur.
     *
     * @param pacman Le Pac-Man qui reçoit le bonus.
     */
    @Override
    public void applyTo(Pacman pacman) {
        // Récupère la carte du jeu
        GameMap gameMap = game.getGameMap();
        
        if (gameMap != null) {
            // Crée une porte en supprimant temporairement un mur aléatoire
            createTemporaryDoor(gameMap);
        }
    }

    /**
     * Crée une porte temporaire dans le labyrinthe.
     * Cette méthode sélectionne un mur aléatoire et le retire du jeu
     * pendant la durée du bonus.
     *
     * @param gameMap La carte du jeu.
     */
    private void createTemporaryDoor(GameMap gameMap) {
        // Implémentation simple : cette fonction est un placeholder pour la logique réelle
        // Une implémentation complète nécessiterait de modifier la structure de GameMap
        // pour permettre le retrait/ajout temporaire de murs
        
        // Pour une implémentation réelle, on pourrait :
        // 1. Récupérer une liste de murs disponibles
        // 2. Sélectionner un mur aléatoire
        // 3. Le marquer comme "invisible" pour DURATION ms
        // 4. Restaurer le mur après la durée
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
        return "Door Opening";
    }
}
