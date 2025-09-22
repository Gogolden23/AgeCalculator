import java.util.Scanner;
import java.time.Year;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the 100-Year Calculator!");
        System.out.println("Let's find out something cool about your age...\n");

        System.out.print("What is your name? ");
        String name = scanner.nextLine();

        System.out.print("And how old are you, " + name + "? ");
        int age = scanner.nextInt();

        System.out.println("\nHey " + name + "! Nice to meet you!");

        int currentYear = Year.now().getValue();
        int yearTurning100 = currentYear + (100 - age);

        System.out.println("You will turn 100 years old in the year " + yearTurning100 + "!");

        String funFact;
        if (age < 10) {
            funFact = "You're just getting started! Your brain is forming connections fast.";
        } else if (age < 20) {
            funFact = "Teen power! Your brain is learning rapidly.";
        } else if (age < 30) {
            funFact = "Your 20s are a golden era of discovery!";
        } else if (age < 50) {
            funFact = "You’re rocking experience and energy!";
        } else {
            funFact = "Wisdom and peace! Studies show you're likely happier now!";
        }

        System.out.println("\nFun Fact: " + funFact);
        System.out.println("\nThanks for using the 100-Year Calculator, " + name + "! Stay awesome!");
        scanner.close();
    }
}

