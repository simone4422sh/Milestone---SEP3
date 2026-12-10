package model;

import java.time.LocalDateTime;

public interface MilestoneModel
{
  String getReward();
  String getCourse();
  String getSubject();
  int getTaskTotal();
  int getCompletedTaskCount();
  int getProgressPercentage();
  LocalDateTime getDeadline();
  void completeTask(int choice);
  void printLesson();
  // tilføjede 2 void
}
