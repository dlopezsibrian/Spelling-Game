import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
public class SpellingGame {
    // Displays question
    public static void askQuestion(String question, String answer, String hint, Scanner input) {
        System.out.println(question);
        System.out.print("Answer: ");
        String userAnswer = input.nextLine();
        while (!userAnswer.equalsIgnoreCase(answer)) {
            System.out.println("Oh no! You got it wrong!");
            System.out.println(hint);
            System.out.print("Answer: ");
            userAnswer = input.nextLine();
        }
        System.out.println("Correct! Good Job!\n");
    }
    public static void main(String[] args) {
        System.out.println("Welcome to the Spelling Game!");
        System.out.println("Always enter in letters!\n");
        // Series of questions
        ArrayList < String > questions = new ArrayList < String > (Arrays.asList(
            "The most famous bridge in the world is...",
            "What do people wear on their feet?",
            "What food has dough, tomato sauce, cheese, and a choice of meat?",
            "What is the first number with double digits?",
            "What do you use to calculate numbers?",
            "What is 5*6?",
            "Mode of transportation in the sky is...",
            "What is the color of a banana?",
            "What color is associated with royalty?",
            "What is normally the color of jeans?",
            "What is the fruit that is also a color?",
            "What is the color of dirt?"
        ));
        // Series of answers
        ArrayList < String > answers = new ArrayList < String > (Arrays.asList(
            "golden gate bridge",
            "shoes",
            "pizza",
            "ten",
            "calculator",
            "thirty",
            "airplane",
            "yellow",
            "purple",
            "blue",
            "orange",
            "brown"
        ));
        // Series of hints
        // If they don't get it on the first try
        ArrayList < String > hints = new ArrayList < String > (Arrays.asList(
            "It's in the United States",
            "It rhymes with choose",
            "p_zz_",
            "10",
            "You use it in math and science",
            "30",
            "a_rpl_n_",
            "The first letter is Y",
            "The color of an eggplant",
            "What color is the sky?",
            "The color of a zesty fruit or the color of cheez-its",
            "The color of a tree trunk or bark"
        ));
        Scanner input = new Scanner(System.in);
        // While there is still questions
        // Removes it after it's asked
        while (questions.size() > 0) {
            // Generates a random number
            int randomNumber = (int)(Math.random() * questions.size());
            // Asks the user the question
            askQuestion(questions.get(randomNumber), answers.get(randomNumber),
                hints.get(randomNumber), input);
            // Removes the question, answer, and hint
            questions.remove(randomNumber);
            answers.remove(randomNumber);
            hints.remove(randomNumber);
        }
        System.out.println("GAME OVER!");
    }
}
