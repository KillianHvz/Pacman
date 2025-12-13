module fr.univartois.butinfo.r304.pacman {
    // --- DEPENDANCES ---
    // Nécessaire pour l'interface graphique (JavaFX)
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    // Ta librairie pour les Design Patterns (dp-processor.jar)
    requires fr.univartois.dpprocessor;

    // --- OUVERTURES (Pour JavaFX) ---
    // Permet à JavaFX de charger les fichiers .fxml et d'injecter les contrôleurs
    opens fr.univartois.butinfo.r304.pacman to javafx.fxml;
    opens fr.univartois.butinfo.r304.pacman.controller to javafx.fxml;
    opens fr.univartois.butinfo.r304.pacman.view to javafx.fxml;

    // --- EXPORTS (API Publique) ---
    // Rend tes classes accessibles au reste de l'application et aux tests
    
    // 1. Racine et MVC
    exports fr.univartois.butinfo.r304.pacman;
    exports fr.univartois.butinfo.r304.pacman.controller;
    exports fr.univartois.butinfo.r304.pacman.view;
    
    // 2. Modèle principal
    exports fr.univartois.butinfo.r304.pacman.model;
    
    // 3. Sous-packages du modèle (Visibles dans tes captures)
    exports fr.univartois.butinfo.r304.pacman.model.animated;      // Pacman, Fantômes
    exports fr.univartois.butinfo.r304.pacman.model.bonus;         // Les bonus
    exports fr.univartois.butinfo.r304.pacman.model.factory;       // Les fabriques (Factory)
    exports fr.univartois.butinfo.r304.pacman.model.interfaces;    // Les interfaces (IAnimated...)
    exports fr.univartois.butinfo.r304.pacman.model.map;           // La carte et les murs
    exports fr.univartois.butinfo.r304.pacman.model.movesStrategy; // Les stratégies de déplacement
    exports fr.univartois.butinfo.r304.pacman.model.state;         // Les états (Vulnérable/Invulnérable)
}