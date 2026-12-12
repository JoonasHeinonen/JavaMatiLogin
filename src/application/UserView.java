package application;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class UserView {
    private final UserProfile user;

private final Runnable onLogout;

    public UserView(UserProfile user, Runnable onLogout) {
        this.user = user;
        this.onLogout = onLogout;
    }

    public VBox draw() {
		Button logoutButton = new Button("Log out");
		logoutButton.setOnAction(evt -> logout());
        VBox view = new VBox(
        		10,
        		new Label("Welcome, " + user.username()),
        		logoutButton
        );
        view.setAlignment(javafx.geometry.Pos.CENTER);
        return view;
    }
    
    private void logout() {
        onLogout.run();
    }
}