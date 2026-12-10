package view;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.MilestoneModel;

import java.io.IOException;
public class ViewHandler {
    private Stage primaryStage;

    private Scene scene;
    private WhiteboardController controller;

    //Loads the FXML file, gives the controller the model and creates the scene
    public ViewHandler(Stage primaryStage, MilestoneModel model) throws IOException {
        this.primaryStage = primaryStage;

        FXMLLoader loader = new FXMLLoader(getClass().getResource("WhiteboardMilestone.fxml"));
        Parent root = loader.load(); //loader reads FXML file, builds layout and creates the controller
        controller = loader.getController(); //gets the controller
        controller.init(this, model);//this ViewHandler and the model is given to the controller
        controller.updateView();
        scene = new Scene(root);
    }
    public void whiteboardScene() {
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public void refresh() {
        controller.updateView();
    }
}
