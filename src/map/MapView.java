package map;

import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MapView {
	public WebView draw() {
		WebView webView = new WebView();
		webView.setPrefSize(800, 500);
		WebEngine engine = webView.getEngine();

		engine.load(
			getClass()
				.getResource("/map/index.html")
				.toExternalForm()
		);

		return webView;
	}
}
