package model;

public class Student
{
    private int completedTaskCount;

    public void completeTask(Task task){
           task.markCompleted(); //Calls the method in Task
           completedTaskCount =+ 1;
    }

    public int getCompletedTaskCount() {
        return completedTaskCount; //Needs to be used by the manager/interface
    }
}
