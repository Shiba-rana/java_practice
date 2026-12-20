package QuizConsoleApp;

import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String[] selection =  new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "Which language is founded in 1996.", "Python", "Cpp", "Java", "C", "Java");
        questions[1] = new Question(2, "What does \"CPU\" stand for?", "Central Processing Unit", "Computer Personal Unit", "Central Program Utility", "Control Processing Unit", "Central Processing Unit");
        questions[2] = new Question(3, "In programming, what is a \"boolean\" data type?", "A whole number without decimals", "A sequence of text characters", "A value that can only be true or false", "A list of multiple items", "A value that can only be true or false");
        questions[3] = new Question(4, "What does HTTP stand for in a website address?", "HyperText Transfer Protocol", "High-Tech Transmission Process", "Hyperlink Text Tracking Protocol", "Host Transfer Text Protocol", "HyperText Transfer Protocol");
        questions[4] = new Question(5, "Which data structure follows the Last-In, First-Out (LIFO) principle?", "Queue", "Array", "Linked List", "Stack", "Stack");
    }
    public void playQuiz()
    {
        int i = 0;
        Scanner sc = new Scanner(System.in);
        for(Question q : questions) {
            System.out.println("Question: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());

            selection[i] = sc.nextLine();
            i++;
        }

        //
        int score = 0;
        for(i = 0; i < questions.length; i++) {
            String selectedAnswer = selection[i].trim();
            if(selectedAnswer.equalsIgnoreCase(questions[i].getAnswer().trim())) {
                System.out.println("Correct");
                score++;
            } else {
                System.out.println("Incorrect");
            }
        }

        System.out.println("Score: " + score + "/" + questions.length);
    }
}

