import java.util.*;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quiz q1 = new Quiz();

        System.out.println("===========================");
        System.out.println("          Quiz game        ");
        System.out.println("===========================");
        System.out.print(" Enter Your username : ");
        String name = sc.nextLine().trim();
        while(name.isEmpty()){
            System.out.println(" Username is Required to Enter the Quiz !!");
            System.out.print(" Enter Your Username : ");
            name = sc.nextLine().trim();
        }
        Boolean running = true ;
        int quizCount = 0;
        while(running){   
        System.out.println("===========================");
        System.out.println("1. Start the Quiz ");
        System.out.println("2. View previous Result ");
        System.out.println("3. Exit game ");
        System.out.print("Enter your Choice : ");
        String choice = sc.nextLine().trim();
        switch (choice) {
            case "1":
                if(quizCount>0){
                    System.out.println(" do you wanna start another Quiz ? \n your previous marks will be reset ! (Y/N) : ");
                    String retryStatus = sc.nextLine().toUpperCase().trim();
                    if(retryStatus.equals("N")){
                        break;
                    }
                }
                q1.correctAnswer = 0;
                q1.wrongAnswer = 0;
                  q1.startQuiz(name);
                  quizCount++;
                break;
            case "2":
                if(quizCount<1){
                    System.out.println(" you dont have any previous results ! play a game see the results ");
                    break;
                }
                q1.displayPreviousResults(name);
                break;
            case "3":

                System.out.println(" do you want to leave Quiz game? \n your previous Result will be reset ! (Y/N) : ");
                String exitStatus = sc.nextLine().toUpperCase().trim();
                if(exitStatus.equals("Y")){
                    running = false;
                }
                break;
            default:
                System.out.println(" Invalid choice , Enter 1 , 2 or 3 !");
        }
        }
    }
}