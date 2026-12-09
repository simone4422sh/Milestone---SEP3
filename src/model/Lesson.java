package model;
import java.util.ArrayList;

public class Lesson
{
  private ArrayList<Task> tasks;
  private String title;

  public Lesson(String title)
  {
    this.title = title;
    this.tasks = new ArrayList<>();
  }
  public String getTitle()
  {
    return title;
  }

  public void addTasks(Task task)
  {
    tasks.add(task);
  }

  public int getTaskTotal()
  {
    return tasks.size();
  }

  public ArrayList<Task> getTasks()
  {
    return tasks;
  }

  public int getProgressPercentage()
  {
    int completedCount = 0;
    for (int i = 0; i < tasks.size(); i++)
    {
     if (tasks.get(i).isCompleted())
       completedCount++;
    }
    return (completedCount * 100) / tasks.size();
  }
}
