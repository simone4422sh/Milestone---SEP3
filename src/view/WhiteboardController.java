package view;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import model.MilestoneModel;

public class WhiteboardController
{
    @FXML private Label courseLabel;
    @FXML private Label completedTaskCountLabel;
    @FXML private Label rewardLabel;
    @FXML private Label subjectLabel;
    @FXML private Label taskTotalLabel;
    @FXML private Label deadlineLabel;
    @FXML private ProgressBar progressBar;

    private ViewHandler viewHandler;
    private MilestoneModel model;


    public void init(ViewHandler viewHandler, MilestoneModel model){
        this.viewHandler = viewHandler;
        this.model = model;
    }

    public void updateView(){
        rewardLabel.setText(model.getReward());// Reads the current values from the model and shows them in the window
        courseLabel.setText(model.getCourse());
        subjectLabel.setText(model.getSubject());
        completedTaskCountLabel.setText(String.valueOf(model.getCompletedTaskCount())); //numbers get converted to Strings
        taskTotalLabel.setText(String.valueOf(model.getTaskTotal()));
        progressBar.setProgress(model.getProgressPercentage()/100.0);//Makes it from an int to double, from 0.0 to 1.0
        deadlineLabel.setText(String.valueOf(model.getDeadline()));
        // jeg har ændret deadline metoden til at retunere en string i stedet for. det giver visuelt det
        // samme billede som nedtælling, men det er bare meget nemmere for os at skrive det en at bøvle med ekstra kode i main.
    }

}

