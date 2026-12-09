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


      while (student.getCompletedTaskCount() != tasks.size()) {
          student.completeTask(lesson, scanner);

      }




  }
}

