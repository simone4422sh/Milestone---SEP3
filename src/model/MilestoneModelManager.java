package model;
import java.time.LocalDateTime;

public class MilestoneModelManager implements MilestoneModel
{
  private Milestone milestone;
  private Lesson lesson;
  private Student student;

  public MilestoneModelManager()
  {
    this.student = new Student();

  }

  @Override public String getReward()
  {
    return "";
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
}
