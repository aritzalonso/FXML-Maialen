package eus.liburutegia;

import java.io.IOException;
import java.io.UncheckedIOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

public final class SceneManager {

    private static Scene scene;

    private SceneManager() { }

    public static void init(Scene mainScene) {
        scene = mainScene;
    }

    public static <T> T aldatu(Pantaila pantaila) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(pantaila.getFxml()));
            scene.setRoot(loader.load());
            return loader.getController();
        } catch (IOException e) {
            throw new UncheckedIOException("Ezin izan da kargatu: " + pantaila.getFxml(), e);
        }
    }
}
