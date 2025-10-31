import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class QuizApp {
    // list to store all questions
    private List<Question> questions;

    public QuizApp() {
        // using LinkedList here since random access is not needed
        questions = new LinkedList<>();
    }

    /**
     * Adds a question to the list
     *
     * @param question
     */
    public void addQuestion(Question question) {
        questions.add(question);
    }

    /**
     * Starts the quiz
     *
     */
    public void start() {
        int score = 0;
        System.out.println("Welcome to Quiz App!\n");

        Scanner input = new Scanner(System.in);

        // iterate over all questions
        for (int i = 0; i < questions.size(); i++) {

            Question question = questions.get(i);

            // print the question along with its number
            System.out.println(i + 1 + ". " + question.getQuestion() + "\n");

            // get options and print them with numbers
            String[] options = question.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println(j + 1 + ". " + options[j]);
            }

            System.out.print("Please enter your choice: ");
            int choice = input.nextInt();
            System.out.println();

            // correct choice
            if (question.getCorrectOption() == choice) {
                System.out.println("Correct!");
                score++;
            } else { // wrong choice
                System.out.println("Wrong!");
                // print the correct answer
                System.out.print("The correct answer is: " + question.getAnswer() + "\n");
                System.out.println();
            }
        }
        // print the final score
        System.out.println("The score is " + score);
    }
}
