public class Question {
    private final String question;
    private final String[] options;

    // stores the option number (1-based index)
    private final int correctOption;

    public Question(String question, String[] options, int correctOption) {
        this.question = question;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestion() {
        return question;
    }

    public int getCorrectOption() {
        return correctOption;
    }

    public String getAnswer() {
        // array is zero-based but option number is 1-based
        return options[correctOption - 1];
    }

    public String[] getOptions() {
        return options;
    }
}
