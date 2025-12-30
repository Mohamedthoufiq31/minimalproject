import java.util.Scanner;


public class CutOffCalculator {

    // Method to get marks safely
    public static int getMark(Scanner sc, String subject) {
        int mark;
        while (true) {
            System.out.print(subject + " mark: ");
            mark = sc.nextInt();

            if (mark >= 0 && mark <= 100) {
                break;
            } else {
                System.out.println("Please enter a valid mark (0 - 100)");
            }
        }
        return mark;
    }

    // Method to calculate total
    public static int calculateTotal(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    // Method to calculate cutoff
    public static double calculateCutoff(int maths, int physics, int chemistry) {
        return maths + ((physics + chemistry) / 2.0);
    }

    // Method to calculate average
    public static double calculateAverage(int total, int subjects) {
        return total / (double) subjects;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int tamil = getMark(sc, "Tamil");
        int english = getMark(sc, "English");
        int maths = getMark(sc, "Maths");
        int physics = getMark(sc, "Physics");
        int chemistry = getMark(sc, "Chemistry");
        int computer = getMark(sc, "Computer Science/Biology");

        int[] marks = { tamil, english, maths, physics, chemistry, computer };

        int total = calculateTotal(marks);
        double cutoff = calculateCutoff(maths, physics, chemistry);
        double average = calculateAverage(total, marks.length);

        System.out.println("\n--- Result ---");
        System.out.println("Total Marks : " + total);
        System.out.println("Cut Off     : " + cutoff);
        System.out.printf("Average     : %.2f%n", average);


        sc.close();
    }
}
