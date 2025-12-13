package fr.univartois.butinfo.r304.pacman;

import java.io.IOException;

import fr.univartois.butinfo.r304.pacman.controller.PacmanController;
import fr.univartois.butinfo.r304.pacman.model.LevelManager;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.MapGenerator;
import fr.univartois.butinfo.r304.pacman.model.map.SimpleBorderMapGenerator;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Lance l'application Pac-Man JavaFX.
 *
 */
public final class PacmanApplication extends Application {

    private static final int GAME_WIDTH = 800;
    private static final int GAME_HEIGHT = 500;
    private static final int NB_GHOSTS = 4;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/pacman.fxml"));
        Parent viewContent = fxmlLoader.load();
        PacmanController controller = fxmlLoader.getController();
        controller.setStage(stage);
        LevelManager levelManager = new LevelManager();

        PacmanGame game = new PacmanGame(GAME_WIDTH, GAME_HEIGHT, SpriteStore.getInstance(), NB_GHOSTS,levelManager);
        controller.setGame(game);
        game.setController(controller);

        // Choix du générateur de labyrinthe (change selon le test)
        game.setMapGenerator(new MapGenerator(game.getSpriteStore()));
        // game.setMapGenerator(new SimpleBorderMapGenerator(game.getSpriteStore()));

        game.prepare();

        Scene scene = new Scene(viewContent, GAME_WIDTH, GAME_HEIGHT);
        stage.setScene(scene);
        stage.setTitle("PacmanFX");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
