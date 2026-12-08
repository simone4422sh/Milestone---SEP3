package model;
import java.time.LocalDateTime;

public class Milestone
{
  private String course;
  private String subject;
  private String description;
  private String reward;
  private LocalDateTime deadline;


  public Milestone(String course, String subject, String description, String reward,
      LocalDateTime deadline)
  {
    this.course = course;
    this.subject = subject;
    this.description = description;
    this.reward = reward;
    this.deadline = deadline;

  }
  public String getCourse()
  {
    return course;
  }

  public String getSubject() {
    return subject;
  }

  public String getDescription()
  {
    return description;
  }

  public String getReward()
  {
    return reward;
  }

  public LocalDateTime getDeadline()
  {
    return deadline;
  }

}
