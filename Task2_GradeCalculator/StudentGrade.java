import java.util.Scanner;

public class StudentGrade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     STUDENT GRADE CALCULATOR 📊      ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.print("\nEnter the number of subjects: ");
        int numSubjects = scanner.nextInt();

        int[] marks = new int[numSubjects];
        int total = 0;

        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int mark = scanner.nextInt();

            while (mark < 0 || mark > 100) {
                System.out.print("⚠️  Invalid! Enter marks between 0 and 100: ");
                mark = scanner.nextInt();
            }

            marks[i - 1] = mark;
            total += mark;
        }

        double average = (double) total / numSubjects;
        String grade;
        String remark;

        if (average >= 90) {
            grade = "A+";
            remark = "Outstanding! 🌟";
        } else if (average >= 80) {
            grade = "A";
            remark = "Excellent! 🎉";
        } else if (average >= 70) {
            grade = "B";
            remark = "Good Job! 👍";
        } else if (average >= 60) {
            grade = "C";
            remark = "Average. Keep it up! 💪";
        } else if (average >= 50) {
            grade = "D";
            remark = "Below Average. Work harder! 📚";
        } else {
            grade = "F";
            remark = "Failed. Don't give up! ❤️";
        }

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║              RESULTS                 ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  Total Marks    : %d / %d%n", total, numSubjects * 100);
        System.out.printf("║  Average        : %.2f%%%n", average);
        System.out.println("║  Grade          : " + grade);
        System.out.println("║  Remark         : " + remark);
        System.out.println("╚══════════════════════════════════════╝");

        scanner.close();
    }
}