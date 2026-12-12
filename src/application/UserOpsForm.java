package application;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.CompletionException;
import java.util.function.Consumer;

import javafx.application.Platform;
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
	
	private static final URI LOGIN_URI = URI.create("http://localhost:8080/api/login");
	private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();

	private final TextField usernameInput = new TextField();
	private final PasswordField passwordInput = new PasswordField();
	private final Consumer<UserProfile> onLogin;
	private String accessToken;

	public UserOpsForm(Consumer<UserProfile> onLogin) {
		this.onLogin = Objects.requireNonNull(onLogin);
	}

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
		loginButton.setOnAction(evt -> login(
			usernameInput.getText().trim(),
			passwordInput.getText(),
			loginButton
		));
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
	private void login(String username, String password, Button loginButton) {
		if (username.isEmpty() || password.isEmpty()) {
			new Alert(Alert.AlertType.ERROR, "Please type in your user credentials!").showAndWait();
			return;
		}

		accessToken = null;
		String requestBody = "{\"username\":\"" + escapeJson(username)
			+ "\",\"password\":\"" + escapeJson(password) + "\"}";
		HttpRequest request = HttpRequest.newBuilder(LOGIN_URI)
			.header("Content-Type", "application/json")
			.POST(HttpRequest.BodyPublishers.ofString(requestBody, StandardCharsets.UTF_8))
			.build();

		loginButton.setDisable(true);
		HTTP_CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString())
			.whenComplete((response, error) -> Platform.runLater(() -> {
				loginButton.setDisable(false);
				if (error != null) {
					Throwable cause = error instanceof CompletionException && error.getCause() != null
						? error.getCause()
						: error;
					new Alert(Alert.AlertType.ERROR,
						"Could not connect to JavaMatiBackend at localhost:8080. "
							+ "Make sure the backend is running. (" + cause.getMessage() + ")"
					).showAndWait();
					return;
				}

				if (response.statusCode() >= 200 && response.statusCode() < 300) {
					String token = response.body().trim();
					if (token.isEmpty()) {
						new Alert(Alert.AlertType.ERROR,
							"JavaMatiBackend returned an empty login token."
						).showAndWait();
						return;
					}
					accessToken = token;
					onLogin.accept(new UserProfile(username));
				} else if (response.statusCode() == 401) {
					new Alert(Alert.AlertType.ERROR, "Invalid username or password.").showAndWait();
				} else {
					new Alert(Alert.AlertType.ERROR,
						"Login failed. JavaMatiBackend returned HTTP " + response.statusCode() + "."
					).showAndWait();
				}
			}));
	}

	private String escapeJson(String value) {
		StringBuilder escaped = new StringBuilder(value.length());
		for (int i = 0; i < value.length(); i++) {
			char character = value.charAt(i);
			switch (character) {
				case '"':
					escaped.append("\\\"");
					break;
				case '\\':
					escaped.append("\\\\");
					break;
				case '\b':
					escaped.append("\\b");
					break;
				case '\f':
					escaped.append("\\f");
					break;
				case '\n':
					escaped.append("\\n");
					break;
				case '\r':
					escaped.append("\\r");
					break;
				case '\t':
					escaped.append("\\t");
					break;
				default:
					if (character < 0x20) {
						escaped.append(String.format("\\u%04x", (int) character));
					} else {
						escaped.append(character);
					}
			}
		}
		return escaped.toString();
	}

	public String getAccessToken() {
		return accessToken;
	}
	
	/**
	 * Sign up, create a user account.
	 */
	private void signUp() {
		new Alert(Alert.AlertType.INFORMATION, "You can't yet sign up!").showAndWait();
	}
	
}
