package application;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * The class for user operations (login / sign up) form.
 */
public class UserOpsForm {
	
	private final TextField usernameInput = new TextField();
	private final PasswordField passwordInput = new PasswordField();

	/**
	 * The function to draw the elements of the user operations form.
	 *
	 * @return
	 */
	public VBox draw(String applicationName) {
		VBox results = new VBox(10,
			loginTitle(applicationName),
			userField("username"),
			userField("password"),
			userOpsControls(),
			forgotPasswordLink(),
			new Label("© 2026 Girdeux. All rights reserved.")
		);

		results.getStylesheets()
			.add(this.getClass()
				.getResource("/application/resources/css/index.css")
				.toExternalForm()
			);
		results.setAlignment(Pos.CENTER);
		results.getStyleClass().add("user-ops-form");

		return results;
	}
	
	/**
	 * Create the userfields defined by the field type.
	 * 
	 * @param lbl
	 *   The label that defines the user field type.
	 * @return
	 */
	private VBox userField(String lbl) {
		Label label = new Label(lbl.substring(0, 1).toUpperCase() + lbl.substring(1));
		label.getStyleClass().add("greeting-label");
		VBox fieldBox = null;
		
		/**
		 * Use the variable lbl to define the field type.
		 */
		switch (lbl) {
			case "username":
				usernameInput.setPromptText("Enter your username");
				fieldBox = new VBox(0, label, usernameInput);
				fieldBox.getStyleClass().add("user-ops-form-field");
				return fieldBox;
			case "password":
				passwordInput.setPromptText("Enter your password");
				fieldBox = new VBox(0, label, passwordInput);
				fieldBox.getStyleClass().add("user-ops-form-field");
				return fieldBox;
			default:
				return fieldBox;
		}
	}
	
	/**
	 * User operation controls and the buttons.
	 *
	 * @return
	 */
	private HBox userOpsControls() {
		Button loginButton = new Button("Login");
		loginButton.setOnAction(evt ->
			login(usernameInput.getText().trim(), passwordInput.getText())
		);
		Button signUpButton = new Button("Sign up");
		signUpButton.setOnAction(evt -> signUp());
		
		loginButton.getStyleClass().add("user-ops-form-button");
		signUpButton.getStyleClass().add("user-ops-form-button");

		HBox results = new HBox(5, loginButton, signUpButton);
		results.setAlignment(Pos.CENTER);
		results.getStyleClass().add("user-ops-form-buttons");

		return results;
	}

	/**
	 * Create a title for the login form.
	 *
	 * @param title
	 *   The title of the application.
	 * @return
	 */
	private Label loginTitle(String title) {
		Label name = new Label(title.toUpperCase());
		name.getStyleClass().add("user-ops-form-title");
		name.setAlignment(Pos.CENTER);
		return name;
	}
	
	/**
	 * Initialize the link to recover the password.
	 *
	 * @return
	 */
	private Hyperlink forgotPasswordLink() {
	    Hyperlink link = new Hyperlink("Forgot your password?");
	    link.setOnAction(event ->
	        new Alert(Alert.AlertType.ERROR,
	            "Password reset is not available yet.").showAndWait()
	    );
	    return link;
	}

	/**
	 * Login.
	 *
	 * @param username
	 *   Username.
	 * @param password
	 *   Password.
	 */
	private void login(String username, String password) {
		String msg =
				"You can't yet login "
				+ username
				+ ", even though your password might be correct";
		if (username.length() == 0 || password.length() == 0) {
			new Alert(Alert.AlertType.ERROR, "Please type in your user credentials!").showAndWait();
		} 
		else {
			new Alert(Alert.AlertType.INFORMATION, msg).showAndWait();
		}
	}
	
	/**
	 * Sign up, create a user account.
	 */
	private void signUp() {
		new Alert(Alert.AlertType.INFORMATION, "You can't yet sign up!").showAndWait();
	}
	
}
