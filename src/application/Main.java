package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("ToDo.fxml"));
            
            Scene scene = new Scene(root);
            
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
            
            primaryStage.setMinWidth(650);
            primaryStage.setMaxWidth(650);
            primaryStage.setMinHeight(600);
            primaryStage.setMaxHeight(600);
            
            primaryStage.setTitle("ToDo List");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch(Exception e) {
            System.err.println("Error: Could not load ToDo.fxml. Check the filename and package.");
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}