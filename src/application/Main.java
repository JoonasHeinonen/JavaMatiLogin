package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;

public class Main extends Application {
	private static final String APP_NAME = "Java Mati";

    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(new StackPane(), 640, 480);

        primaryStage.setTitle(APP_NAME);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);

        showLogin(scene);

        primaryStage.show();
    }

    private void showLogin(Scene scene) {
        UserOpsForm form = new UserOpsForm(user ->
            scene.setRoot(new UserView(user, () -> showLogin(scene)).draw())
        );

        scene.setRoot(form.draw(APP_NAME));
    }

    public static void main(String[] args) {
        launch(args);
    }
}