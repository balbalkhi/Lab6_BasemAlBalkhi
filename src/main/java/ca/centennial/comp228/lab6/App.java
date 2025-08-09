package ca.centennial.comp228.lab6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Layout
        GridPane root = new GridPane();
        root.setPadding(new Insets(16));
        root.setHgap(10);
        root.setVgap(10);

        // Title
        Label title = new Label("COMP228 - Lab 6 Lotto Game - Basem Al Balkhi");
        root.add(title, 0, 0, 2, 1);

        // Buttons
        Button btnRun = new Button("Run Lotto");
        Button btnExit = new Button("Exit");
        root.add(btnRun, 0, 1);
        root.add(btnExit, 1, 1);

        btnExit.setOnAction(e -> stage.close());

        // Scene
        Scene scene = new Scene(root, 500, 250);
        stage.setTitle("Lab 6 - Lotto Game");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
