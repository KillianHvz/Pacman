package fr.univartois.butinfo.r304.pacman.view;

import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

import javafx.collections.FXCollections;
import javafx.scene.image.Image;

/**
 * SpriteStore en Singleton (Static holder idiom).
 *
 * - Cache les Sprite statiques (non animés) pour éviter de recharger plusieurs fois
 * - Les sprites animés (méthode getSprite(frameRate, ids)) sont créés à la demande et
 *   ne sont pas mis en cache ici (comportement inchangé)
 *
 * Règles respectées :
 * - constructeur privé
 * - point d'accès public getInstance()
 * - initialisation lazy, threadsafe sans synchronized (via Holder)
 */
public final class SpriteStore implements ISpriteStore {

    /**
     * Cache thread-safe des sprites statiques.
     */
    private final Map<String, Sprite> spriteCache = new ConcurrentHashMap<>();

    /**
     * Taille par défaut des sprites (retournée par getSpriteSize()).
     * Adapte si besoin ou expose une méthode d'initialisation si tu veux la configurer.
     */
    private final int spriteSize;

    /**
     * Constructeur privé pour empêcher l'instanciation externe.
     */
    private SpriteStore() {
        // valeur par défaut ; si tu veux récupérer une valeur depuis une config, le faire ici
        this.spriteSize = 32;
    }

    /**
     * Holder pour initialisation lazy et thread-safe (Bill Pugh).
     */
    private static final class Holder {
        private static final SpriteStore INSTANCE = new SpriteStore();
    }

    /**
     * Point d'accès public vers l'unique instance.
     */
    public static SpriteStore getInstance() {
        return Holder.INSTANCE;
    }

    /* --------------------- Implémentation ISpriteStore --------------------- */

    @Override
    public Sprite getSprite(String identifier) {
        // Retourne depuis le cache si présent
        Sprite cached = spriteCache.get(identifier);
        if (cached != null) {
            return cached;
        }

        // Sinon charge et met en cache (compute-if-absent style)
        return spriteCache.computeIfAbsent(identifier, id -> {
            Image image = loadImage(id);
            Sprite sprite = StaticSprite.newInstance(image);
            // taille par défaut ; l'appelant peut redimensionner si besoin
            sprite.setWidth(spriteSize);
            sprite.setHeight(spriteSize);
            return sprite;
        });
    }

    @Override
    public Sprite getSprite(int frameRate, List<String> identifiers) {
        // Les sprites animés ne sont pas mis en cache ici (même comportement qu'avant)
        List<Image> images = identifiers.stream().map(this::loadImage).toList();
        return AnimatedSprite.newInstance(FXCollections.observableList(images), frameRate);
    }

    /**
     * Charge une image par son nom depuis les ressources.
     * Adapte le chemin si ta structure de ressources est différente.
     */
    private Image loadImage(String name) {
        try {
            // Essai d'un chemin absolu dans le module / package ressources (plus robuste)
            URL urlImage = getClass().getResource("/fr/univartois/butinfo/r304/pacman/view/sprites/" + name + ".png");

            // fallback sur le chemin relatif utilisé précédemment
            if (urlImage == null) {
                urlImage = getClass().getResource("sprites/" + name + ".png");
            }

            if (urlImage == null) {
                throw new NoSuchElementException("Could not find image resource for " + name);
            }

            return new Image(urlImage.toExternalForm(), getSpriteSize(), getSpriteSize(), true, true);

        } catch (NullPointerException | IllegalArgumentException e) {
            throw new NoSuchElementException("Could not load image " + name, e);
        }
    }

    /**
     * Taille standard des sprites (si ton interface ISpriteStore l'expose).
     */
    @Override
    public int getSpriteSize() {
        return spriteSize;
    }

    /**
     * Vide le cache — utile pour les tests ou pour recharger des ressources.
     */
    public void clearCache() {
        spriteCache.clear();
    }
}
