
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    private ArrayList<Question> questions;
    private int score;

    public Quiz() {

        questions = new ArrayList<>();
        score = 0;

        questions.add(new Question(1,
            "Which language is platform independent?",
            "C", "Java", "Python", "C++", 2));

        questions.add(new Question(2,
            "Which keyword is used for inheritance?",
            "this", "super", "extends", "static", 3));

        questions.add(new Question(3,
            "Which data type stores true or false?",
            "int", "String", "boolean", "double", 3));

        questions.add(new Question(4,
            "Which method is the entry point of Java?",
            "start()", "main()", "run()", "execute()", 2));
    }

    public int startQuiz(Scanner sc) {

        score = 0;

        System.out.println("\n========== QUIZ STARTED ==========");

        for (Question q : questions) {

            q.displayQuestion();

            System.out.print("Enter your answer (1-4): ");

            int answer;

            try {
                answer = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid answer! No point awarded.");
                continue;
            }

            if (answer >= 1 && answer <= 4) {

                if (q.checkAnswer(answer)) {
                    System.out.println("Correct Answer!");
                    score++;
                } else {
                    System.out.println("Wrong Answer!");
                }

            } else {
                System.out.println("Invalid answer!");
            }
        }

        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Your Score: " + score + "/" + questions.size());

        System.out.println("=================================");

        return score;
    }
}
