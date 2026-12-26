import java.util.Scanner;

public class Quiz {

private Question[] questions = new Question[10];

Scanner sc = new Scanner(System.in);

public Quiz(){
    createQuestions();
}

void createQuestions(){
   questions[0] = new Question(
    "What is the output of System.out.println(10 + 20 + \"30\");?",
    new String[]{
        "A) 102030",
        "B) 3030",
        "C) 60",
        "D) Compilation error"
    },
    'B',
    "Evaluation runs left-to-right: 10 + 20 adds to 30, then 30 + \"30\" concatenates into \"3030\"."
);

    questions[1] = new Question(
        "Which keyword is used to prevent a method from being overridden in a subclass?",
        new String[]{
            "A) static",
            "B) abstract",
            "C) final",
            "D) const"
        },
        'C',
        "The final keyword prevents a method from being overridden by subclasses."
    );

    questions[2] = new Question(
        "Which of the following is NOT one of the four main pillars of Object-Oriented Programming (OOP)?",
        new String[]{
            "A) Encapsulation",
            "B) Polymorphism",
            "C) Compilation",
            "D) Inheritance"
        },
        'C',
        "The four pillars of OOP are Encapsulation, Inheritance, Polymorphism, and Abstraction."
    );

    questions[3] = new Question(
        "What is the default value of a boolean instance variable in Java?",
        new String[]{
            "A) true",
            "B) false",
            "C) 0",
            "D) null"
        },
        'B',
        "An uninitialized boolean instance variable has the default value false."
    );

    questions[4] = new Question(
        "Which Java collection class does NOT allow duplicate elements?",
        new String[]{
            "A) ArrayList",
            "B) LinkedList",
            "C) HashSet",
            "D) Vector"
        },
        'C',
        "HashSet implements the Set interface, which does not allow duplicate elements."
    );

    questions[5] = new Question(
        "What does the == operator compare when used on two String objects?",
        new String[]{
            "A) Their character lengths",
            "B) Their alphabetical order",
            "C) Their actual text content",
            "D) Their memory references"
        },
        'D',
        "The == operator compares references for objects. Use equals() to compare String content."
    );

    questions[6] = new Question(
        "Which block of code in a try-catch-finally structure always executes, regardless of whether an exception is thrown?",
        new String[]{
            "A) try",
            "B) catch",
            "C) finally",
            "D) throw"
        },
        'C',
        "The finally block normally executes after the try and catch blocks, even if an exception occurs. It may not execute if the JVM terminates."
    );

    questions[7] = new Question(
        "Which loop in Java guarantees that its body will execute at least once?",
        new String[]{
            "A) for loop",
            "B) while loop",
            "C) do-while loop",
            "D) Enhanced for-each loop"
        },
        'C',
        "A do-while loop checks its condition after executing the body, so the body runs at least once."
    );

    questions[8] = new Question(
        "What exception is thrown when you try to access an array index that does not exist?",
        new String[]{
            "A) NullPointerException",
            "B) ArrayIndexOutOfBoundsException",
            "C) ArithmeticException",
            "D) IndexOutOfRangeException"
        },
        'B',
        "ArrayIndexOutOfBoundsException occurs when an array is accessed using a negative index or an index greater than or equal to its length."
    );

    questions[9] = new Question(
        "How does Java achieve multiple inheritance of type?",
        new String[]{
            "A) Using multiple extends keywords",
            "B) Using interfaces",
            "C) Using abstract classes only",
            "D) Using static blocks"
        },
        'B',
        "A Java class can implement multiple interfaces, although it can extend only one class."
    );
}

    boolean checkAnswer(char option , int index){
        return (option == questions[index].getAnswer()  ) ; 
    }

    boolean validateAnswer(char option){
        return option >= 'A' && option <= 'D' ;
    }

    void displayQuestion(int currentQuestion){
        System.out.println("==============================\n");
        System.out.println((currentQuestion + 1) +". "+ questions[currentQuestion].getQuestion());
        for(int i = 1 ; i <=4 ; i++){
        System.out.println( questions[currentQuestion].getOption(i));
       }
       System.out.println();
    }
    char gradeSystem(int percentage){
        if(percentage >= 90) return 'A';
        else if(percentage>=80 ) return 'B';
        else if(percentage >= 70) return 'C';
        else if(percentage >= 60) return 'D';
        return 'F';
    }
    void displayResults(String name , int correctAnswer , int wrongAnswer){


            int percentage = (int)(correctAnswer * 100 ) / 10;

            if(gradeSystem(percentage)=='F'){
            System.out.println("==============================");
            System.out.println(" sorry "+name+"! you only scored "+ correctAnswer + "/10");
            System.out.println(" wrong answers : "+wrongAnswer);
            System.out.println(" your grade : "+'F');
            System.out.println(" your percentage : "+percentage+"%");
            System.out.println(" Better Luck next time ! ");
            return;
            }
            if(correctAnswer==10){
            System.out.println("==============================");
            System.out.println(" EXCEPTIONAL "+name.toUpperCase()+"! you scored "+ correctAnswer + "/10");
            System.out.println(" wrong answers : "+wrongAnswer);
            System.out.println(" your grade : "+gradeSystem(percentage));
            System.out.println(" your percentage : "+percentage+"%");
            return;
            }
            System.out.println("==============================");
            System.out.println(" Congrats "+name+"! you scored "+ correctAnswer + "/10");
            System.out.println(" wrong answers : "+wrongAnswer);
            System.out.println(" your grade : "+gradeSystem(percentage));
            System.out.println(" your percentage : "+percentage+"%");

        }
        int correctAnswer = 0;
        int wrongAnswer = 0;
        void startQuiz(String name) {
            
            for (int i = 0; i < questions.length; i++) {
                
                displayQuestion(i);

        String input;
        char answer;

        while (true) {
            System.out.print("Choose the option: ");

            input = sc.nextLine().trim().toUpperCase();

            if (input.length() == 1 && validateAnswer(input.charAt(0))) {
                answer = input.charAt(0);
                break;
            }

            System.out.println("Invalid option! Please enter A, B, C, or D.");
        }


        if (checkAnswer(answer, i)) {
            correctAnswer++;
            System.out.println("Correct answer!");
        } else {
            wrongAnswer++;
            System.out.println("Wrong answer!");
            System.out.println("Correct answer: " + questions[i].getAnswer());
        }


        System.out.println("Explanation: " + questions[i].getExplanation());
        System.out.println();
    }

    displayResults( name , correctAnswer, wrongAnswer);

}
void displayPreviousResults(String name){
            displayResults( name , correctAnswer, wrongAnswer);
        }
}

