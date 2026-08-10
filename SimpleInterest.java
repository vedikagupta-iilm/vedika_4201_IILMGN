import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal, rate, time, SI;

        System.out.print("Enter Principal Amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rate = sc.nextDouble();

        System.out.print("Enter Time (Years): ");
        time = sc.nextDouble();

        SI = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + SI);

        sc.close();
    }
}
