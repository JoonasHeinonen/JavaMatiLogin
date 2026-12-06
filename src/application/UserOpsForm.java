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
	
	/**
	 * The function to draw the elements of the user operations form.
	 *
	 * @return
	 *   results
	 */
	public VBox draw(String applicationName) {
		VBox results = new VBox(10,
			loginTitle(applicationName),
			userField("username"),
			userField("password"),
			userOpsControls(),
			forgotPasswordLink()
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
				TextField txtField = new TextField();
				txtField.setPromptText("Enter your username");
				fieldBox = new VBox(0, label, txtField);
				// fieldBox.setAlignment(Pos.CENTER);
				fieldBox.getStyleClass().add("user-ops-form-field");
				return fieldBox;
			case "password":
				PasswordField pswdField = new PasswordField();
				pswdField.setPromptText("Enter your password");
				fieldBox = new VBox(0, label, pswdField);
				// fieldBox.setAlignment(Pos.CENTER);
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
		loginButton.setOnAction(evt -> login());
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
	
	private Hyperlink forgotPasswordLink() {
	    Hyperlink link = new Hyperlink("Forgot your password?");
	    link.setOnAction(event ->
	        new Alert(Alert.AlertType.ERROR,
	            "Password reset is not available yet.").showAndWait()
	    );
	    return link;
	}
	
	private void login() {
		new Alert(Alert.AlertType.INFORMATION, "You can't yet login!").showAndWait();
	}
	
	private void signUp() {
		new Alert(Alert.AlertType.INFORMATION, "You can't yet sign up!").showAndWait();
	}
	
}
