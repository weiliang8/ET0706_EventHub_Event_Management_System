package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PaymentView extends Application {
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader = new FXMLLoader (getClass().getResource("Payment.fxml"));
			AnchorPane root = (AnchorPane) loader.load ();
			
			Scene scene = new Scene(root, 600, 400);//scene created with root component
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			Stage Window = new Stage();
			Window.setTitle("by Chee Wei Liang(P2043818)");
			Window.initModality(Modality.APPLICATION_MODAL);
			Window.setScene(scene);
			Window.show();
			
			
			PaymentController controller2 = loader.getController();			
			controller2.setEventInfo(ViewEventUserController.getEventInfo()); 
			controller2.setUserInfo(ViewEventUserController.getUserInfo());
			
			



		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}