package org.rama.gestorusuariosgym.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.rama.gestorusuariosgym.Main;

import java.io.IOException;

public class SceneManager {

    private static Stage mainStage;
    private static Stage stageModality;
    private static Scene sceneModality;
    private static FXMLLoader fxmlLoader;

    public static void setStage(Stage mainStage){
        SceneManager.mainStage = mainStage;
    }

    public static void switchSceneModality(String titulo) {
        try {
            stageModality = new Stage();
            stageModality.initOwner(mainStage);
            stageModality.initModality(Modality.APPLICATION_MODAL);
            stageModality.setScene(sceneModality);
            stageModality.setTitle(titulo);
            stageModality.setResizable(false);
            stageModality.showAndWait();
        } catch (Exception e) {
            System.out.println("Error al cambiar de escena: "+e.getMessage());
        }

    }

    public static Stage getStageModality() {
        return stageModality;
    }

    public static void setFxmlLoader(String FXMLname) throws IOException {
        fxmlLoader = new FXMLLoader(Main.class.getResource("/view/"+ FXMLname));
        sceneModality = new Scene(fxmlLoader.load());
    }

    public static <T> T getController() {
        return fxmlLoader.getController();
    }
}
