package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

/**
 * Interface exposant les fonctionnalités du jeu nécessaires aux objets animés.
 * Cela permet de briser la dépendance cyclique entre 'model' et 'model.animated'.
 */
public interface IGame {

    // --- Gestion de la carte et des dimensions (utilisé par AbstractAnimated) ---
    
    /**
     * Récupère la largeur du jeu en pixels.
     * @return La largeur.
     */
    int getWidth();

    /**
     * Récupère la hauteur du jeu en pixels.
     * @return La hauteur.
     */
    int getHeight();

    /**
     * Récupère la case de la carte aux coordonnées données.
     * @param x La position x.
     * @param y La position y.
     * @return La case correspondante (contenant les murs éventuels).
     */
    Cell getCellAt(int x, int y);


    // --- Gestion des Entités (utilisé par Fantomes et Stratégies) ---

    /**
     * Récupère le joueur (Pacman).
     * Note : On retourne IAnimated ou une interface IPacman pour éviter 
     * de dépendre de la classe concrète "Pacman" ici.
     */
    IAnimated getPlayer();

    /**
     * Ajoute un objet animé au jeu (ex: respawn d'un fantôme).
     * @param animated L'objet à ajouter.
     */
    void addAnimated(IAnimated animated);

    /**
     * Supprime un objet animé du jeu (ex: fantôme mangé).
     * @param animated L'objet à supprimer.
     */
    void removeAnimated(IAnimated animated);


    // --- Logique de Jeu (utilisé par Pacman lors des collisions) ---

    /**
     * Notifie le jeu qu'une pac-gomme a été mangée.
     * @param gommes La gomme mangée.
     */
    void pacGumEaten(IAnimated gommes);

    /**
     * Notifie le jeu qu'une méga pac-gomme a été mangée.
     * @param gommes La méga-gomme mangée.
     */
    void megaPacGumEaten(IAnimated gommes);

    /**
     * Notifie le jeu que le joueur a perdu une vie et qu'il faut relancer le round.
     */
    void resetRound();

    /**
     * Notifie le jeu que le joueur n'a plus de vies (Game Over).
     */
    void playerIsDead();


    // --- Ressources (Dette technique : Idéalement la Vue gère ça) ---

    /**
     * Récupère le gestionnaire de sprites.
     * @return Le SpriteStore.
     */
    ISpriteStore getSpriteStore();
}