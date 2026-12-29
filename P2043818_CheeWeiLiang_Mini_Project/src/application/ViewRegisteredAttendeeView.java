package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ViewRegisteredAttendeeView extends Application {
	public void start(Stage primaryStage) {
		try {
			
			FXMLLoader loader = new FXMLLoader (getClass().getResource("ViewRegisteredAttendee.fxml"));
			AnchorPane root = (AnchorPane) loader.load ();
			
			Scene scene = new Scene(root, 740, 400);//scene created with root component
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			
			
			 
			ViewRegisteredAttendeeController controller2 = loader.getController();			
			controller2.setUserInfo(ViewEventController.getUserInfo());
			controller2.setEventInfo(ViewEventController.getEventInfo());

			Stage Window = new Stage();
			Window.initModality(Modality.APPLICATION_MODAL);
			Window.setTitle("by Chee Wei Liang(P2043818)");
			Window.setScene(scene);
			Window.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}