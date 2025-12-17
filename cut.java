import java.util.Scanner;

class cut {
    public static void main(String[] args) {
        Scanner aa = new Scanner(System.in);

        System.out.print("Tamil mark: ");
        int a = aa.nextInt();

        System.out.print("English mark: ");
        int b = aa.nextInt();

        System.out.print("Maths mark: ");
        int c = aa.nextInt();

        System.out.print("Physics mark: ");
        int d = aa.nextInt();

        System.out.print("Chemistry mark: ");
        int e = aa.nextInt();

        System.out.print("Computer Science mark: ");
        int z = aa.nextInt();

        int f = (a + b + c + d + e + z);
        System.out.println("Total is " + f);

        int k = (d + e) / 2;
        float h = (k + c);
        System.out.println("Cut off is " + h);

        int m = f / 6;
        System.out.println("Average is " + m);

        aa.close();
    }
}