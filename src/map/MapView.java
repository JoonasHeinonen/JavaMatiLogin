package map;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MapView {
	public void draw() {
		BorderPane root = new BorderPane();
		WebView webView = new WebView();
		root.setCenter(webView);
		WebEngine engine = webView.getEngine();

		engine.load(
			    getClass()
			        .getResource("/map/index.html")
			        .toExternalForm()
			);
	}
}
