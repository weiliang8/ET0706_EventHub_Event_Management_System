package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ViewEventUserView extends Application {
	public void start(Stage primaryStage) {
		try {
			
			FXMLLoader loader = new FXMLLoader (getClass().getResource("ViewEventUser.fxml"));
			AnchorPane root = (AnchorPane) loader.load ();
			
			Scene scene = new Scene(root, 740, 400);//scene created with root component
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			
			
			 
			ViewEventUserController controller2 = loader.getController();			
			controller2.setUserInfo(DashboardController.getUserInfo());
			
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