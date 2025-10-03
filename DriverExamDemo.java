import java.util.Scanner;

public class DriverExamDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        final int NUM_Q = 15;  // # of questions
        char[] answers = new char[NUM_Q];  // store user answers

        System.out.println("Enter your answers for the 15 questions (A-D).");
        for (int i = 0; i < NUM_Q; i++) {
            while (true) {
                System.out.printf("Q%2d: ", i + 1);  // ask Q#
                String s = in.nextLine().trim().toUpperCase(); // get input
                if (s.length() == 1 && DriverExam.isValid(s.charAt(0))) { // check valid A-D
                    answers[i] = s.charAt(0); // save ans
                    break;
                }
                System.out.println("  Invalid input. Please enter A, B, C, or D."); // bad input
            }
        }

        DriverExam exam = new DriverExam(answers); // make exam obj

        System.out.println("\n===== RESULTS =====");
        System.out.println("Passed: " + (exam.passed() ? "Yes" : "No")); // pass?
        System.out.println("Total Correct: " + exam.totalCorrect()); // # right
        System.out.println("Total Incorrect: " + exam.totalIncorrect()); // # wrong
        System.out.printf("Score: %.1f%%%n", exam.yourScore()); // % score

        int[] missed = exam.questionsMissed(); // get missed Qs
        if (missed.length == 0) {
            System.out.println("Questions Missed: (none)"); // no misses
        } else {
            System.out.print("Questions Missed: ");
            for (int i = 0; i < missed.length; i++) {
                System.out.print(missed[i]); // print Q#
                if (i < missed.length - 1) System.out.print(", "); // sep with comma
            }
            System.out.println();
        }

        in.close(); // close scanner
    }
}
