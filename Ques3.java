import java.util.Scanner;

public class Ques3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of semesters: ");
        int sem = sc.nextInt();

        int sub[] = new int[sem];
        int marks[][] = new int[sem][];
        for (int i = 0; i < sem; i++) {
            System.out.println("Enter no. of subjects in sem " + (i + 1) + ": ");
            sub[i] = sc.nextInt();

            marks[i] = new int[sub[i]];
        }
        for (int i = 0; i < sem; i++) {
            for (int j = 0; j < sub[i]; j++) {

                System.out.println("Enter marks of subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();

                if (marks[i][j] > 100 || marks[i][j] < 0) {
                    System.out.println("Invalid marks");
                }
            }
        }
        for (int i = 0; i < sem; i++) {

            int max = marks[i][0];

            for (int j = 1; j < sub[i]; j++) {
                if (marks[i][j] > max) {
                    max = marks[i][j];
                }
            }

            System.out.println("Maximum marks in sem " + (i + 1) + " = " + max);
        }

    }
}