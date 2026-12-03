import enums.State;
import models.TextRecognizer;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TextRecognizer recognizer = new TextRecognizer();

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter a string: ");
                String input = scanner.nextLine();

                State result = recognizer.process(input);

                System.out.println("Final state: " + result + "\n");
            }
        }
    }
}
