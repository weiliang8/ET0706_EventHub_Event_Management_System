package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class UpdateOrganizerView extends Application {
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader = new FXMLLoader (getClass().getResource("UpdateOrganizer.fxml"));
			AnchorPane root = (AnchorPane) loader.load ();
			
			Scene dashboardorganizer = new Scene(root, 600, 400);//scene created with root component
			dashboardorganizer.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			Stage WindowdashboardOrganizer = new Stage();
			WindowdashboardOrganizer.setTitle("by Chee Wei Liang(P2043818)");
			WindowdashboardOrganizer.initModality(Modality.APPLICATION_MODAL);
			WindowdashboardOrganizer.setScene(dashboardorganizer);
			WindowdashboardOrganizer.show();
			
			UpdateOrganizerController controller2 = loader.getController();			
			controller2.setUserInfo(DashboardController.getUserInfo()); 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}