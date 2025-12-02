package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
// Assure-toi d'importer tes classes concrètes ici, par exemple :
// import fr.univartois.butinfo.r304.pacman.model.map.RandomLabyrinthGenerator;
// import fr.univartois.butinfo.r304.pacman.model.animated.TrackingGhostMoveStrategy;
// import fr.univartois.butinfo.r304.pacman.model.bonus.RareBonusStrategy;

import fr.univartois.butinfo.r304.pacman.model.animated.GhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;

public class HardLevelFactory implements GameElementFactory {

    // Constructeur vide (par défaut)
    public HardLevelFactory() {
    }

    @Override
    public ILabyrinthe createLabyrinthGenerator() {
        // Pour un niveau difficile, on peut vouloir une carte complexe ou aléatoire.
        // Remplace 'RandomLabyrinthGenerator' par ta classe concrète de génération de carte.
        // return new RandomLabyrinthGenerator(); 
        return null; // TODO: Remplace null par 'new TaClasseDeLabyrinthe()'
    }

    @Override
    public GhostMoveStrategy createGhostMoveStrategy() {
        // En difficile, les fantômes doivent chasser le joueur.
        // Utilise ici ta stratégie de "traque" (A* ou suivi de position).
        // return new TrackingGhostMoveStrategy();
        return null; // TODO: Remplace null par 'new TaStrategieIntelligente()'
    }

    @Override
    public IBonus createBonusStrategy() {
        // En difficile, les bonus sont rares ou donnent moins de points.
        // return new RareBonusStrategy();
        return null; // TODO: Remplace null par 'new TaStrategieBonus()'
    }

    @Override
    public int getInitialGhostSpeed() {
        // Vitesse élevée pour le mode difficile (par exemple 4 ou 5 pixels par frame)
        return 4; 
    }

    @Override
    public int getBonusFrequency() {
        // Fréquence basse (ou intervalle élevé) pour rendre les bonus rares.
        // Si ton système utilise un intervalle en millisecondes : 10000ms (10s)
        // Si ton système utilise une probabilité (1 sur X) : 500
        return 500; 
    }
}