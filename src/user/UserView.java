package user;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import map.MapView;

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

		WebView map = new MapView().draw();

        VBox view = new VBox(10, new Label("Welcome, " + user.username()), map, logoutButton);
        view.setAlignment(Pos.CENTER);

        return view;
    }

    private void logout() {
        onLogout.run();
    }
}