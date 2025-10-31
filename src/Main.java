public class Main {
    public static void main(String[] args) {

        // --- Create Quiz App ---
        QuizApp quizApp = new QuizApp();

        // add some questions
        quizApp.addQuestion(new Question(
                "What is the size of int in Java?",
                new String[]{"16 bits", "32 bits", "64 bits", "Depends on OS"},
                2));

        quizApp.addQuestion(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"super", "extends", "this", "implements"},
                2));

        quizApp.addQuestion(new Question(
                "Which collection does not allow duplicate elements?",
                new String[]{"List", "Set", "Map", "Queue"},
                2));

        quizApp.addQuestion(new Question(
                "Which method is the entry point of a Java program?",
                new String[]{"main()", "start()", "run()", "execute()"},
                1));

        quizApp.addQuestion(new Question(
                "Which of the following is not a Java keyword?",
                new String[]{"final", "static", "void", "include"},
                4));

        quizApp.addQuestion(new Question(
                "Which of these is used to handle exceptions in Java?",
                new String[]{"try-catch", "throwing", "throw-catch", "handle"},
                1));

        quizApp.addQuestion(new Question(
                "Which of the following is a wrapper class for int?",
                new String[]{"Integer", "Int", "Number", "Float"},
                1));

        quizApp.addQuestion(new Question(
                "Which operator is used to allocate memory for an object?",
                new String[]{"alloc", "malloc", "new", "create"},
                3));

        quizApp.addQuestion(new Question(
                "Which package contains the Scanner class?",
                new String[]{"java.util", "java.io", "java.net", "java.lang"},
                1));

        quizApp.addQuestion(new Question(
                "Which statement is true about constructors in Java?",
                new String[]{
                        "They can have any return type",
                        "They are called automatically when an object is created",
                        "They must always be private",
                        "They can be called manually only"
                },
                2));

        quizApp.addQuestion(new Question(
                "What does JVM stand for?",
                new String[]{
                        "Java Variable Machine",
                        "Java Virtual Machine",
                        "Java Verified Module",
                        "Joint Virtual Model"
                },
                2));

        quizApp.addQuestion(new Question(
                "Which keyword is used to define a constant variable?",
                new String[]{"const", "static", "final", "constant"},
                3));

        quizApp.addQuestion(new Question(
                "Which method is used to start a thread in Java?",
                new String[]{"start()", "run()", "execute()", "init()"},
                1));

        quizApp.addQuestion(new Question(
                "Which of the following is a marker interface?",
                new String[]{"Serializable", "Runnable", "Comparable", "Iterable"},
                1));

        quizApp.addQuestion(new Question(
                "Which data type is used to store a single character in Java?",
                new String[]{"String", "char", "Character", "byte"},
                2));


        // start the app
        quizApp.start();
    }
}
