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
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe {@link BonusFactory} fournit une méthode factory pour créer
 * les différents types de bonus de manière centralisée.
 *
 * Cette classe est utile pour générer aléatoirement des bonus dans le jeu
 * ou pour créer des bonus spécifiques selon les besoins.
 *
 * @author Romain Wallon
 * @version 0.1.0
 */
public class BonusFactory {

    /**
     * Types de bonus disponibles.
     */
    public enum BonusType {
        SPEED,
        SLOW_GHOST,
        SCORE_MULTIPLIER,
        INVINCIBILITY,
        DOOR
    }

    /**
     * Crée un bonus du type spécifié.
     *
     * @param type Le type de bonus à créer.
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     * @return Un nouveau bonus du type spécifié.
     */
    public static IBonus createBonus(BonusType type, PacmanGame game, 
                                    double xPosition, double yPosition, Sprite sprite) {
        switch (type) {
            case SPEED:
                return new SpeedBonus(game, xPosition, yPosition, sprite);
            case SLOW_GHOST:
                return new SlowGhostBonus(game, xPosition, yPosition, sprite);
            case SCORE_MULTIPLIER:
                return new ScoreMultiplierBonus(game, xPosition, yPosition, sprite);
            case INVINCIBILITY:
                return new InvincibilityBonus(game, xPosition, yPosition, sprite);
            case DOOR:
                return new DoorBonus(game, xPosition, yPosition, sprite);
            default:
                throw new IllegalArgumentException("Type de bonus inconnu: " + type);
        }
    }

    /**
     * Crée un bonus aléatoire parmi tous les types disponibles.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     * @return Un nouveau bonus aléatoire.
     */
    public static IBonus createRandomBonus(PacmanGame game, 
                                          double xPosition, double yPosition, Sprite sprite) {
        BonusType[] types = BonusType.values();
        BonusType randomType = types[PacmanGame.RANDOM.nextInt(types.length)];
        return createBonus(randomType, game, xPosition, yPosition, sprite);
    }

    /**
     * Crée un super bonus contenant plusieurs bonus.
     *
     * @param game Le jeu dans lequel le bonus évolue.
     * @param xPosition La position en x du bonus.
     * @param yPosition La position en y du bonus.
     * @param sprite Le sprite représentant le bonus.
     * @param types Les types de bonus à inclure dans le super bonus.
     * @return Un nouveau super bonus.
     */
    public static IBonus createSuperBonus(PacmanGame game, 
                                         double xPosition, double yPosition, Sprite sprite,
                                         BonusType... types) {
        CompositBonus superBonus = new CompositBonus(game, xPosition, yPosition, sprite);
        
        // Crée des bonus temporaires juste pour récupérer leur configuration
        // On utilise null comme sprite car on ne les affiche pas individuellement
        for (BonusType type : types) {
            IBonus bonus = createBonus(type, game, 0, 0, sprite);
            superBonus.addBonus(bonus);
        }
        
        return superBonus;
    }
}
