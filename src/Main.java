import javafx.application.Application;
import javafx.stage.Stage;
import model.MilestoneModel;
import model.MilestoneModelManager;
import view.ViewHandler;


public class Main extends Application
{
    @Override public void start(Stage primaryStage) throws Exception{
        MilestoneModel model = new MilestoneModelManager(); //MilestoneModelManager mangler at implement MilestoneModel
        generateMilestone(model);

        ViewHandler viewHandler = new ViewHandler(primaryStage, model);
        viewHandler.whiteboardScene();
    }
    public void generateMilestone(MilestoneModel Model){
        //Mangler at blive lavet
    }
    public static void main(String[]args){
        launch(args);
    }
}
