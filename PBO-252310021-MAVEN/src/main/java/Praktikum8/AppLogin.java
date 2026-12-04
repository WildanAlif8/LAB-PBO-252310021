package Praktikum8;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLogin extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Sesuaikan "login.fxml" dengan nama file .fxml yang baru saja Anda simpan
        Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
        
        primaryStage.setTitle("Form Login");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
