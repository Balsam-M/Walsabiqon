package com.example.bb;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        try{
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/bb/Beginnings.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            //stage.setMaximized(true);
            stage.show();
        }
        catch (Exception e) {
            System.out.println("⚠️ Error loading FXML!");
            e.printStackTrace(); // يطبع الخطأ كله
        }
    }

    public static void main(String[] args) {
        launch();
    }
}

