import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int students;
        int[] grades;
        int grade;


        do {
            System.out.println("How many students: ");
            if (scanner.hasNextInt()) {
                students = scanner.nextInt();
                if (students < 1 || students > 10) {
                    System.out.println("Invalid number of students (must be between 1 and 10), try again.\n");
                }
            } else {
                scanner.next();
                System.out.println("That's not a number, try again !\n");
                students = 0;
            }

        } while (students < 1 || students > 10);
        grades = new int[students];

        for (int i = 0; i < students; i++) {
            do {

                System.out.println("Grade for student " + (i + 1) + " :");
                if (scanner.hasNextInt()) {
                    grade = scanner.nextInt();
                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade (must be between 0 and 100), try again.\n");
                    }
                } else {
                    scanner.next();
                    System.out.println("That's not a number, try again !\n");
                    grade = -1;
                }
            } while (grade < 0 || grade > 100);
            grades[i] = grade;
        }

        int sum = 0;
        int highest = grades[0];
        int lowest = grades[0];
        int passed = 0;

        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
            if (grades[i] > highest) {
                highest = grades[i];
            }
            if (grades[i] < lowest) {
                lowest = grades[i];
            }
            if(grades[i] >= 50){
                passed += 1;
            }
        }
        System.out.println("The sum of the student grades is: " + sum);

        double average;
        average = (double) sum / students;
        System.out.printf("The average of the student grades is: %.2f %n", average);

        System.out.println("The highest grade is: " +highest);
        System.out.println("The lowest grade is: " +lowest);
        System.out.println(passed + " out of " + students + " have passed");

        for (int i = 0; i < grades.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + grades[i] + " = " + gradeToLetter(grades[i]));
        }

        scanner.close();


    }

    public static char gradeToLetter(int letterGrade){
        if(letterGrade >= 90){
            return 'A';
        } else if (letterGrade >= 80) {
            return 'B';
        } else if (letterGrade >= 70) {
            return 'C';
        }else if (letterGrade >= 50) {
            return 'D';
        } else {
            return 'F';
        }

    }

}
