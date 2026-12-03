package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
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
		Label name = new Label(applicationName);
		VBox results = new VBox(10, name, userField("username"), userField("password"), userOpsControls());
		return results;
	}
	
	/**
	 * Create the userfields defined by the field type.
	 * 
	 * @param lbl
	 *   The label that defines the user field type.
	 * @return
	 */
	private HBox userField(String lbl) {
		Label label = new Label(lbl.substring(0, 1).toUpperCase() + lbl.substring(1));
		HBox fieldBox = null;
		
		/**
		 * Use the variable lbl to define the field type.
		 */
		switch (lbl) {
			case "username":
				TextField txtField = new TextField();
				fieldBox = new HBox(10, label, txtField);
				fieldBox.setAlignment(Pos.CENTER);
				return fieldBox;
			case "password":
				PasswordField pswdField = new PasswordField();
				fieldBox = new HBox(10, label, pswdField);
				fieldBox.setAlignment(Pos.CENTER);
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

		HBox results = new HBox(10, loginButton, signUpButton);
		results.setAlignment(Pos.CENTER);

		return results;
	}
	
	private void login() {
		System.out.println("Logging in");
	}
	
	private void signUp() {
		System.out.println("Signing up");
	}
	
}
