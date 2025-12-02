package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.map.ILabyrinthe;
// Importe tes classes concrètes ici. Par exemple :
// import fr.univartois.butinfo.r304.pacman.model.map.SimpleLabyrinthGenerator;
// import fr.univartois.butinfo.r304.pacman.model.animated.RandomGhostMoveStrategy;
// import fr.univartois.butinfo.r304.pacman.model.bonus.FrequentBonusStrategy;

import fr.univartois.butinfo.r304.pacman.model.animated.GhostMoveStrategy;
import fr.univartois.butinfo.r304.pacman.model.bonus.IBonus;

public class EasyLevelFactory implements GameElementFactory {

    public EasyLevelFactory() {
    }

    @Override
    public ILabyrinthe createLabyrinthGenerator() {
        // En facile, on peut vouloir un labyrinthe plus simple ou standard.
        // return new SimpleLabyrinthGenerator();
        return null; // TODO: Remplace par ta classe de génération de carte
    }

    @Override
    public GhostMoveStrategy createGhostMoveStrategy() {
        // En facile, les fantômes bougent souvent au hasard.
        // return new RandomGhostMoveStrategy();
        return null; // TODO: Remplace par ta classe de déplacement aléatoire
    }

    @Override
    public IBonus createBonusStrategy() {
        // En facile, les bonus sont fréquents ou donnent plus de points/vies.
        // return new FrequentBonusStrategy();
        return null; // TODO: Remplace par ta classe de bonus
    }

    @Override
    public int getInitialGhostSpeed() {
        // Vitesse lente pour les débutants.
        return 2; 
    }

    @Override
    public int getBonusFrequency() {
        // Fréquence basse (chiffre petit) = Apparition très fréquente.
        // Par exemple, tous les 150 cycles de jeu.
        return 150; 
    }
}