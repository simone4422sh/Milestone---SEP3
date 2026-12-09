package model;

import java.time.LocalDateTime;
public interface MilestoneModel
{
  String getReward();
  String getCourse();
  String getSubject();
  int getCompletedTaskCount();
  int getProgressPercentage();
  LocalDateTime getDeadline();
}
