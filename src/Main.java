import javafx.application.Application;
import javafx.stage.Stage;
import model.Milestone;
import model.MilestoneModel;
import model.MilestoneModelManager;
import view.ViewHandler;


public class Main extends Application
{
    @Override public void start(Stage primaryStage) throws Exception{
        MilestoneModel model = new MilestoneModelManager();
       // dette hører sammen med det jeg har udkommenteret nedenunder -> generateMilestone(model);

        ViewHandler viewHandler = new ViewHandler(primaryStage, model);
        viewHandler.whiteboardScene();
    }
   /* public void generateMilestone(MilestoneModel model)
    {
        Milestone milestone = new Milestone("SW-Pro1","Inheritance","In Java, it is possible to inherit attributes and methods from one class to another.","Reward","7 dage");
        if (model instanceof MilestoneModelManager manager)
        {
            manager.setMilestone(milestone);
        }
    }
    Jeg har valgt at fjerne generateMilestone metoden, da vores constructor nu opretter milestone,lesson og student objekterne
    */
    public static void main(String[]args){
        launch(args);
    }
}
