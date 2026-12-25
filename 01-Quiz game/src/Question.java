public class Question {
    private String question ;
    private String[] option;
    private char answer;
    private String explanation;

   public Question(String question , String[] option , char answer , String explanation){
        this.question = question;
        this.option = option.clone();
        this.answer = answer;
        this.explanation = explanation;
    }
    String getQuestion(){
        return question;
    }
    String getOption(int option){
        if(option<=4 && option > 0) return this.option[option-1];
        else return "";
    }
    char getAnswer(){
        return answer;
    }
    String getExplanation(){
        return explanation;
    }
}
