package fr.clutchtime;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {
	@Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new Label("ClutchTime"), 400, 250));
        stage.setTitle("ClutchTime");
        stage.show();
    }

	public static void main(String[] args) {
		launch(args);

	}

}
