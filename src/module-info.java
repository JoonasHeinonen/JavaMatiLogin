module JavaMatiLogin {
	requires javafx.controls;
	requires javafx.graphics;
	requires javafx.fxml;
	requires javafx.base;
	requires java.desktop;
	requires java.net.http;
    requires javafx.web;
	
	opens application to javafx.graphics, javafx.fxml;
}
