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
 * Classe de démonstration montrant comment utiliser le système de bonus.
 * 
 * Cette classe fournit des exemples d'utilisation des différents bonus
 * et du système de super bonus.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class BonusDemo {

    /**
     * Exemple 1: Créer et appliquer un bonus simple.
     */
    public static void exemple1_BonusSimple(PacmanGame game, Pacman pacman, Sprite sprite) {
        // Créer un bonus de vitesse
        SpeedBonus speedBonus = new SpeedBonus(game, 100, 100, sprite);
        
        // Appliquer le bonus à Pac-Man
        speedBonus.applyTo(pacman);
        
        System.out.println("Bonus appliqué: " + speedBonus.getBonusName());
        System.out.println("Durée: " + speedBonus.getDuration() + " ms");
    }

    /**
     * Exemple 2: Utiliser la BonusFactory pour créer des bonus.
     */
    public static void exemple2_BonusFactory(PacmanGame game, Pacman pacman, Sprite sprite) {
        // Créer différents types de bonus
        IBonus speedBonus = BonusFactory.createBonus(
            BonusFactory.BonusType.SPEED, game, 100, 100, sprite);
        
        IBonus slowGhostBonus = BonusFactory.createBonus(
            BonusFactory.BonusType.SLOW_GHOST, game, 200, 100, sprite);
        
        IBonus invincibilityBonus = BonusFactory.createBonus(
            BonusFactory.BonusType.INVINCIBILITY, game, 300, 100, sprite);
        
        // Appliquer les bonus
        speedBonus.applyTo(pacman);
        slowGhostBonus.applyTo(pacman);
        invincibilityBonus.applyTo(pacman);
        
        System.out.println("Bonuses créés via Factory:");
        System.out.println("  - " + speedBonus.getBonusName());
        System.out.println("  - " + slowGhostBonus.getBonusName());
        System.out.println("  - " + invincibilityBonus.getBonusName());
    }

    /**
     * Exemple 3: Créer un bonus aléatoire.
     */
    public static void exemple3_BonusAleatoire(PacmanGame game, Pacman pacman, Sprite sprite) {
        // Créer 10 bonus aléatoires
        for (int i = 0; i < 10; i++) {
            IBonus randomBonus = BonusFactory.createRandomBonus(game, 100, 100, sprite);
            System.out.println("Bonus aléatoire " + (i+1) + ": " + randomBonus.getBonusName());
        }
    }

    /**
     * Exemple 4: Créer un super bonus contenant plusieurs bonus.
     */
    public static void exemple4_SuperBonus(PacmanGame game, Pacman pacman, Sprite sprite) {
        // Créer un super bonus contenant:
        // - Un bonus de vitesse
        // - Un ralentissement des fantômes
        // - L'invincibilité
        IBonus superBonus = BonusFactory.createSuperBonus(game, 100, 100, sprite,
            BonusFactory.BonusType.SPEED,
            BonusFactory.BonusType.SLOW_GHOST,
            BonusFactory.BonusType.INVINCIBILITY
        );
        
        // Appliquer le super bonus
        superBonus.applyTo(pacman);
        
        System.out.println("Super bonus appliqué: " + superBonus.getBonusName());
        System.out.println("Durée totale: " + superBonus.getDuration() + " ms");
    }

    /**
     * Exemple 5: Créer manuellement un CompositeBonus.
     */
    public static void exemple5_CompositManuel(PacmanGame game, Pacman pacman, Sprite sprite) {
        // Créer un bonus composite
        CompositBonus compositeBonus = new CompositBonus(game, 100, 100, sprite);
        
        // Ajouter des bonus individuels
        compositeBonus.addBonus(new SpeedBonus(game, 0, 0, sprite));
        compositeBonus.addBonus(new ScoreMultiplierBonus(game, 0, 0, sprite));
        
        // Appliquer le composite
        compositeBonus.applyTo(pacman);
        
        System.out.println("Composite bonus créé manuellement: " + compositeBonus.getBonusName());
        System.out.println("Nombre de bonus: " + compositeBonus.getNumberOfBonuses());
    }

    /**
     * Exemple 6: Démonstration du système complet dans PacmanGame.
     */
    public static void exemple6_IntegrationComplete(PacmanGame game, Sprite bonusSprite) {
        // Cette exemple montre comment intégrer les bonus dans le jeu
        
        // Supposons que nous sommes dans PacmanGame.createAnimated()
        // et que nous voulons ajouter des bonus aléatoires:
        
        /*
        // Probabilité de 5% d'avoir un bonus
        if (RANDOM.nextDouble() < 0.05) {
            IBonus randomBonus = BonusFactory.createRandomBonus(
                this, cellX, cellY, bonusSprite);
            
            if (randomBonus instanceof AbstractBonus) {
                addAnimated((AbstractBonus) randomBonus);
            }
        }
        
        // Ou créer des bonus particuliers à des positions spécifiques:
        IBonus superBonus = BonusFactory.createSuperBonus(
            this, specialX, specialY, specialSprite,
            BonusFactory.BonusType.SPEED,
            BonusFactory.BonusType.INVINCIBILITY
        );
        
        if (superBonus instanceof AbstractBonus) {
            addAnimated((AbstractBonus) superBonus);
        }
        */
        
        System.out.println("Intégration des bonus dans le jeu complétée.");
    }

    /**
     * Point d'entrée pour exécuter tous les exemples.
     */
    public static void main(String[] args) {
        System.out.println("=== DÉMONSTRATION DU SYSTÈME DE BONUS ===\n");
        
        // Note: Cette classe est pour la démonstration conceptuelle
        // Pour utiliser ces exemples dans le vrai jeu, il faut avoir:
        // - Une instance valide de PacmanGame
        // - Une instance valide de Pacman
        // - Des Sprite valides pour les bonus
        
        System.out.println("Voir les méthodes de cette classe pour des exemples d'utilisation.");
        System.out.println("Voir aussi BONUS_SYSTEM.md pour la documentation complète.");
    }
}
