package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class DashboardView extends Application {
	public void start(Stage primaryStage) {
		try {
			FXMLLoader loader = new FXMLLoader (getClass().getResource("Dashboard.fxml"));
			AnchorPane root = (AnchorPane) loader.load ();
			
			Scene dashboardorganizer = new Scene(root, 600, 400);//scene created with root component
			dashboardorganizer.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			Stage WindowdashboardOrganizer = new Stage();
			WindowdashboardOrganizer.setTitle("by Chee Wei Liang(P2043818)");
			WindowdashboardOrganizer.initModality(Modality.APPLICATION_MODAL);
			WindowdashboardOrganizer.setScene(dashboardorganizer);
			WindowdashboardOrganizer.show();
			
			DashboardController controller2 = loader.getController();			
			controller2.setNameTypelabel(SigninController.getUserInfo()); 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}