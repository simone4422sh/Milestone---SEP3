package model;
import java.time.LocalDateTime;
import java.util.Scanner;

public class MilestoneModelManager implements MilestoneModel
{
  private Milestone milestone;
  private Lesson lesson;
  private Student student;

  public MilestoneModelManager()
  {
    this.student = new Student();
    this.milestone = new Milestone("SW-Pro1",
        "Inheritance",
        "In Java, it is possible to inherit attributes and methods from one class to another.",
        "Rundbold",
        LocalDateTime.now().plusDays(7));
    this.lesson = new Lesson("Lesson 1 ");
    lesson.addTasks(new Task("Task1"));
    lesson.addTasks(new Task("Task2"));
    lesson.addTasks(new Task("Task3"));
  }


  @Override public String getReward()
  {
    return milestone.getReward();
  }

  @Override public String getCourse()
  {
    return milestone.getCourse();
  }

  @Override public String getSubject()
  {
    return milestone.getSubject();
  }

  @Override public int getTaskTotal()
  {
    return lesson.getTaskTotal();
  }

  @Override public int getCompletedTaskCount()
  {
    return student.getCompletedTaskCount();
  }

  @Override public int getProgressPercentage()
  {
    return lesson.getProgressPercentage();
  }

  @Override public LocalDateTime getDeadline()
  {
    return milestone.getDeadline();
  }
  @Override public void completeTask(int choice)
  {
    student.completeTask(lesson, choice);
  }

  @Override public void printLesson()
  {
    lesson.printLesson();
  }
}
