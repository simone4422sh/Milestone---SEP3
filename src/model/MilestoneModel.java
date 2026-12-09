package model;

import java.time.LocalDateTime;
public interface MilestoneModel
{
  String getReward();
  String getCourse();
  String getSubject();
  int getTaskTotal();
  int getCompletedTaskCount();
  int getTaskTotal();
  int getProgressPercentage();
  LocalDateTime getDeadline();
}
