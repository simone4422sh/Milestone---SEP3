package model;

public interface MilestoneModel
{
  String getReward();
  String getCourse();
  String getSubject();
  int getTaskTotal();
  int getCompletedTaskCount();
  int getProgressPercentage();
  String getDeadline();
}
