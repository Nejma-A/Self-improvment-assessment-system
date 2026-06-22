import java.util.ArrayList;

public class Question {
    private String questionText;
    private ArrayList<Option> options;
    public Question(String questionText) {
        this.questionText = questionText;
        options = new ArrayList<>();
    }

    public void addOption(Option option) {
        options.add(option);
    }

    public String getQuestionText() {
        return questionText;
    }

    public void displayQuestion() {
        System.out.println(questionText);

        for (Option option : options) {
            option.displayOption();
        }
    }

    public int getOptionCount() {
        return options.size();
    }
}