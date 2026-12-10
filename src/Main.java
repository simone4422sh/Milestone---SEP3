import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import model.Milestone;
import model.MilestoneModel;
import model.MilestoneModelManager;
import view.ViewHandler;
import java.util.Scanner;


public class Main extends Application
{
    @Override public void start(Stage primaryStage) throws Exception{
        MilestoneModel model = new MilestoneModelManager();
       // dette hører sammen med det jeg har udkommenteret nedenunder -> generateMilestone(model);

        ViewHandler viewHandler = new ViewHandler(primaryStage, model);
        viewHandler.whiteboardScene();

      Thread consoleThread = new Thread(() -> {
        Scanner scanner = new Scanner(System.in);
        model.printLesson();

        while (model.getCompletedTaskCount() < model.getTaskTotal())
        {
          System.out.print("Choose a task number to complete: ");
          int choice = scanner.nextInt();

          model.completeTask(choice);
          model.printLesson();

          Platform.runLater(() -> viewHandler.refresh());
        }
      });
      consoleThread.setDaemon(true);
      consoleThread.start();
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
