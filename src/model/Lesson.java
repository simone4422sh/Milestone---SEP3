package model;
import java.util.ArrayList;

public class Lesson {
  private ArrayList<Task> tasks;
  private String title;


  public Lesson(String title) {
    this.title = title;
    this.tasks = new ArrayList<>();
  }

  public String getTitle() {
    return title;
  }

  public void addTasks(Task task) {
    tasks.add(task);
  }

  public int getTaskTotal() {
    return tasks.size();
  }

  public ArrayList<Task> getTasks() {
    return tasks;
  }

  public int getProgressPercentage() {
    int completedCount = 0;
    for (int i = 0; i < tasks.size(); i++) {
      if (tasks.get(i).isCompleted())
        completedCount++;
    }
    return (completedCount * 100) / tasks.size();
  }

  public void printLesson() {

    System.out.println("\n" + title);
    for (int i = 0; i < tasks.size(); i++) {
      Task task = tasks.get(i);
      System.out.print((i + 1) + ". " + task.getTitle());
      if (task.isCompleted()) {
        System.out.println(" ✓");
      } else {
        System.out.println(" ");
      }
    }
  }
}
