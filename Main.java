import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScoreSource source = new ScoreSource();

        // สมัคร Listener
        LiveScoreDisplay display1 = new LiveScoreDisplay();
        LiveScoreDisplay display2 = new LiveScoreDisplay();

        source.addScoreListener(display1);
        source.addScoreListener(display2);

        while (true) {
            System.out.print("Enter Score ");
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) {
                break;
            }

            System.out.println("Enter Score " + input + " <- คนป้อน");
            source.setScore(input);
        }

        scanner.close();
    }
}