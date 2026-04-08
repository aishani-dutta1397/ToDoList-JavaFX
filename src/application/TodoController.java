package application;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.beans.binding.Bindings;
import javafx.scene.layout.VBox; 
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class TodoController implements Initializable {
   @FXML
   private Button btnAdd;
   @FXML
   private TextField txtTask;
   @FXML
   private VBox hboxTasks; 
   @FXML
   private Label lblCount;

// Create a property to track completed tasks
IntegerProperty completedCount = new SimpleIntegerProperty(0);

@Override
public void initialize(URL url, ResourceBundle rb) {
    if (lblCount != null && hboxTasks != null) {
        // This binds the text to (CompletedCount) / (Total List Size)
        lblCount.textProperty().bind(
            completedCount.asString()
            .concat("/")
            .concat(Bindings.size(hboxTasks.getChildren()).asString())
        );
    }
}

@FXML
private void addTask(ActionEvent event) {
	hboxTasks.setMinHeight(Region.USE_COMPUTED_SIZE);
    hboxTasks.setPrefHeight(Region.USE_COMPUTED_SIZE);
    
    String taskText = txtTask.getText();
    if (taskText.isEmpty()) return;

    // 1. Outer container (to keep circle outside)
    HBox taskContainer = new HBox(10); 
    taskContainer.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
    taskContainer.setMinHeight(Region.USE_PREF_SIZE);

    // 2. The Circle (Status)
    Button btnStatus = new Button();
    btnStatus.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
    ImageView statusImg = new ImageView(new Image(getClass().getResourceAsStream("red_circle.png")));
    statusImg.setFitWidth(30); // Larger size
    statusImg.setPreserveRatio(true);
    btnStatus.setGraphic(statusImg);

    // 3. The Task "Pill"
    HBox pill = new HBox(10); // Space between text and icons inside
    pill.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

    pill.setStyle("-fx-background-color: #A193A9; " +
                 "-fx-background-radius: 100; " +
                 "-fx-border-color: #FFFFFF; " +
                 "-fx-border-radius: 100; " +
                 "-fx-padding: 0 20;"); 

    pill.setPrefWidth(390); 
    pill.setMaxWidth(390);
    pill.setPrefHeight(40); // Adjust height to match the input bar's thickness and width to match right under input bar

    // 4. Editable TextField (Instead of Label)
    TextField editableTask = new TextField(taskText);
    editableTask.setEditable(false); // Locked by default
    editableTask.setStyle("-fx-background-color: transparent; " +
            "-fx-background-insets: 0; " +
            "-fx-text-fill: white; " + 
            "-fx-font-weight: bold; " + 
            "-fx-font-size: 16;");
    HBox.setHgrow(editableTask, Priority.ALWAYS);

    // 5. Icons
    Button btnEdit = new Button();
    ImageView editIcon = new ImageView(new Image(getClass().getResourceAsStream("edit_icon.png")));
    editIcon.setFitWidth(24); 
    editIcon.setFitHeight(24); 
    btnEdit.setGraphic(editIcon);
    btnEdit.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");

    Button btnDelete = new Button();
    ImageView deleteIcon = new ImageView(new Image(getClass().getResourceAsStream("delete_icon.png")));
    deleteIcon.setFitWidth(24);
    deleteIcon.setFitHeight(24);
    btnDelete.setGraphic(deleteIcon);
    btnDelete.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");


    // Edit Logic: Toggle editability
    btnEdit.setOnAction(e -> {
        if (!editableTask.isEditable()) {
            editableTask.setEditable(true);
            editableTask.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-size: 16; -fx-font-weight: bold;");
            editableTask.requestFocus();
        } else {
            editableTask.setEditable(false);
            editableTask.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 16; -fx-font-weight: bold;");
        }
    });

    // Status Toggle
    final boolean[] isDone = {false};
    btnStatus.setOnAction(e -> {
        isDone[0] = !isDone[0];
        if (isDone[0]) {
            // 1. Change to Green Circle
            statusImg.setImage(new Image(getClass().getResourceAsStream("green_circle.png")));
            
            // 2. Dim the Pill (Grey background)
            pill.setStyle("-fx-background-color: #6A5F6E; " + // Darker grey
                         "-fx-background-radius: 100; " +
                         "-fx-border-color: #A193A9; " +      // Dimmed border
                         "-fx-border-radius: 100; " +
                         "-fx-border-width: 2; " + 
                         "-fx-padding: 0 15;");

            // 3. Dim the Text
            editableTask.setStyle("-fx-background-color: transparent; " +
                                 "-fx-background-insets: 0; " +
                                 "-fx-text-fill: #A193A9; " + // Greyish text
                                 "-fx-font-size: 16; " +
                                 "-fx-font-weight: normal;"); // Remove bold
            
            completedCount.set(completedCount.get() + 1);
        } else {
            // 1. Back to Red Circle
            statusImg.setImage(new Image(getClass().getResourceAsStream("red_circle.png")));
            
            // 2. Restore Pill (Original Purple-Grey)
            pill.setStyle("-fx-background-color: #A193A9; " +
                         "-fx-background-radius: 100; " +
                         "-fx-border-color: #FFFFFF; " +
                         "-fx-border-radius: 100; " +
                         "-fx-border-width: 2; " + 
                         "-fx-padding: 0 15;");

            // 3. Restore Text
            editableTask.setStyle("-fx-background-color: transparent; " +
                                 "-fx-background-insets: 0; " +
                                 "-fx-text-fill: white; " + 
                                 "-fx-font-weight: bold; " + 
                                 "-fx-font-size: 16;");
            
            completedCount.set(completedCount.get() - 1);
        }
    });

    // Delete Logic
    btnDelete.setOnAction(e -> {
        if (isDone[0]) completedCount.set(completedCount.get() - 1);
        hboxTasks.getChildren().remove(taskContainer);
    });

    // Assembly
    pill.getChildren().addAll(editableTask, btnEdit, btnDelete);
    taskContainer.getChildren().addAll(btnStatus, pill);
    hboxTasks.getChildren().add(taskContainer);
    
    txtTask.clear();
    
    this.hboxTasks.requestLayout();
}
}