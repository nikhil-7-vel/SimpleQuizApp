import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int correctAnswer; // index (0-based) of the correct option

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Question[] quiz = {
            new Question("What is the capital of France?",
                         new String[]{"Paris", "London", "Berlin", "Rome"}, 0),
            new Question("Which language runs in a web browser?",
                         new String[]{"Java", "C", "Python", "JavaScript"}, 3),
            new Question("Who developed Java?",
                         new String[]{"Guido van Rossum", "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup"}, 1)
        };

        int score = 0;
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < quiz.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + quiz[i].question);
            for (int j = 0; j < quiz[i].options.length; j++) {
                System.out.println((j + 1) + ". " + quiz[i].options[j]);
            }
            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt();
            if (answer - 1 == quiz[i].correctAnswer) {
                score++;
                System.out.println("Correct!\n");
            } else {
                System.out.println("Incorrect! The right answer is: " + quiz[i].options[quiz[i].correctAnswer] + "\n");
            }
        }
        sc.close();

        System.out.println("Quiz Complete! Your score: " + score + "/" + quiz.length);
    }
}

