package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{
    @Override
    public void start (Stage primaryStage) throws Exception{
        // load the FXML file
        FXMLLoader loader = new FXMLLoader (getClass().getResource("/query-view.fxml"));
        Parent root = loader.load();

        //set up the scene
        Scene scene = new Scene(root, 700,400);

        // Set up the window
        primaryStage.setTitle("Database Query Tool");
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public static void main(String[] args){
        launch(args);
    }
}
