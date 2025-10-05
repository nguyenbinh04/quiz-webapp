package model;

public class Question {
    private int id;
    private String questionText;
    private String option1, option2, option3;
    private int correctOption;

    public Question(int id, String questionText, String option1, String option2, String option3, int correctOption) {
        this.id = id;
        this.questionText = questionText;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.correctOption = correctOption;
    }

    public int getId() { return id; }
    public String getQuestionText() { return questionText; }
    public String getOption1() { return option1; }
    public String getOption2() { return option2; }
    public String getOption3() { return option3; }
    public int getCorrectOption() { return correctOption; }
}
