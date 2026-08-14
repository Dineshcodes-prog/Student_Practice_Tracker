
import java.util.Scanner;

class Student {

    String name;
    String courseName;
    int completedTopics;
    int questionsSolved;

    void setDetails(String name, String courseName) {
        this.name = name;
        this.courseName = courseName;

    }

    void setProgress(int completedTopics, int questionsSolved) {
        this.completedTopics = completedTopics;
        this.questionsSolved = questionsSolved;

    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Course Name: " + courseName);

    }

    void displayProgress() {
        System.out.println("Completed Topics: " + completedTopics);
        System.out.println("Questions Solved: " + questionsSolved);

    }

    int addTopics(int newCompletedTopics) {
        return completedTopics += newCompletedTopics;
    }

    int addQuestions(int newCompletedQuestion) {
        return questionsSolved += newCompletedQuestion;

    }

}

public class StudentApp {

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("         STUDENT PRACTICE TRACKER          ");
        System.out.println("============================================");
        Scanner scanner = new Scanner(System.in);
        Student st = new Student();
        System.out.print("Enter the Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter the Course Name: ");
        String courseName = scanner.nextLine();
        System.out.print("Enter the Completed Topics: ");
        int completedTopics = scanner.nextInt();
        System.out.println("Enter the Questions Solved: ");
        int questionsSolved = scanner.nextInt();

        st.setDetails(name, courseName);
        st.setProgress(completedTopics, questionsSolved);
        int choice;
        do {
            System.out.println("");
            System.out.println("============================================");
            System.out.println("                   MENU                     ");
            System.out.println("============================================");
            System.out.println("");
            System.out.println("1.view Student Details");
            System.out.println("2.view Progress");
            System.out.println("3.Add Completed Topics");
            System.out.println("4.Add Solved Questions");
            System.out.println("5.Exit");
            System.out.println("");
            System.out.print("Enter the Choice: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    st.displayDetails();
                    break;
                case 2:
                    st.displayProgress();
                    break;
                case 3:
                    System.out.println("How many new Topics did you Completed");
                    System.out.print("Enter the New Completed Topics: ");
                    int newCompletedTopics = scanner.nextInt();
                    System.out.println("Topics Updated Successfully");
                    System.out.println("Total Completed Topics: " + st.addTopics(newCompletedTopics));
                    break;

                case 4:
                    System.out.println("How many new Questions did you Solved");
                    System.out.print("Enter the New Completed Questions: ");
                    int newCompletedQuestion = scanner.nextInt();
                    System.out.println("Questions Updated Successfully");
                    System.out.println("Total Questions Solved: " + st.addQuestions(newCompletedQuestion));
                    break;

                case 5:
                    System.out.println("Thank You for using Student Practice Tracker.");
                    System.out.println("Keep Practicing!");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    System.out.println("Please Select Choice Between 1 to 5");
            }
        } while (choice != 5);
        scanner.close();
    }
}
