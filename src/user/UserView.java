package user;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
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
		WebView map = new MapView().draw();
        VBox view = new VBox(10, map, userOperationsList(user.username()));
        view.setAlignment(Pos.CENTER);

        return view;
    }
    
    private HBox userOperationsList(String username) {
    	
		Button logoutButton = new Button("Log out");
		logoutButton.setOnAction(evt -> logout());

		// Have this to list the units in the dropdown menu.
        ObservableList<String> options = 
        	FXCollections.observableArrayList(
				"Unit 1 - Jaegers",
				"Unit 2 - Signals",
				"Unit 3 - Engineers"
    	    );

        HBox userOpsList = new HBox(
        	10,
        	new Label("Welcome, " + username + "! "),
        	new ComboBox<>(options),
        	logoutButton
        );
        userOpsList.setAlignment(Pos.CENTER);
        
        return userOpsList;
    }

    private void logout() {
        onLogout.run();
    }
}