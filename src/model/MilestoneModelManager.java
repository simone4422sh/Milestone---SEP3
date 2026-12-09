package model;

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
        "7 days");
    this.lesson = new Lesson("Lesson 1 ");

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

  @Override public String getDeadline()
  {
    return milestone.getDeadline();
  }
}
