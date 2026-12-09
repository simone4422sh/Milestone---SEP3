package model;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskStudentLessonTest
{
  public static void main(String[] args)
  {
    Lesson lesson = new Lesson("Lesson 1");
    Scanner scanner = new Scanner(System.in);

    Task t1 = new Task("Write synopsis");
    Task t2 = new Task("Write a conclusion");
    Task t3 = new Task("Fuck off");

    lesson.addTasks(t1);
    lesson.addTasks(t2);
    lesson.addTasks(t3);

    Student student = new Student();

    ArrayList<Task> tasks = lesson.getTasks();



    while (true) {
      System.out.println("Total task: " + lesson.getTaskTotal());

      System.out.println("Complted Tasks: " + student.getCompletedTaskCount());
      System.out.println("\n" + lesson.getTitle());
      for (int i = 0; i < tasks.size(); i++)
      {
        String check = tasks.get(i).isCompleted() ? " ✓" : "";
        System.out.println((i + 1) + ". " + tasks.get(i).getTitle() + check);

      }

      if (student.getCompletedTaskCount() == tasks.size()) {
        break;
      }

      System.out.print("Choose a task number to complete: ");
      int choice = scanner.nextInt();
      student.completeTask(tasks.get(choice - 1));


    }


  }
}

