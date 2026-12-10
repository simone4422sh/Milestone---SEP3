package model;
import java.util.Scanner;
public class Student
{
    private int completedTaskCount;

    public void completeTask(Lesson lesson, int choice)
    {
        Task task = lesson.getTasks().get(choice - 1);
        task.markCompleted();
        completedTaskCount++;
    }

    public void completeTask(Lesson lesson, Scanner scanner){
        lesson.printLesson();

        while (completedTaskCount < lesson.getTasks().size()) {
            System.out.print("Choose a task number to complete: ");
            int choice = scanner.nextInt();

            Task tasks = lesson.getTasks().get(choice - 1);
            tasks.markCompleted();
            completedTaskCount++;

            lesson.printLesson();
        }
    }

    public int getCompletedTaskCount() {
        return completedTaskCount; //Needs to be used by the manager/interface
    }
}
