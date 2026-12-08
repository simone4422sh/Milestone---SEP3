package model;

public class Task
{
    private String title;
    private boolean isCompleted;

    public Task(String title){
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void markCompleted(){
        this.isCompleted = true; //Marks the task as complete
    }

    public boolean isCompleted(){
        return isCompleted; //returns true or false. This will be used by Lesson to check the status of the specific Task.
    }
    //Is it confusing that both the attribute and method has the same name?
}
