import java.util.ArrayList;

public class QuestionBank {
    private ArrayList<Goal> goals;
    private ArrayList<Question> questions;
    public QuestionBank() {
        goals = new ArrayList<>();
        questions = new ArrayList<>();
        createGoals();
        createQuestions();
    }

    public void createGoals() {

        goals.add(new Goal(1, "Improve studying"));
        goals.add(new Goal(2, "Build discipline"));
        goals.add(new Goal(3, "Reduce procrastination"));
        goals.add(new Goal(4, "Manage stress"));
        goals.add(new Goal(5, "Improve confidence"));
    }
    public void createQuestions() {

        Question q1 = new Question(
        "What usually stops you from following your plan?"
        );
        q1.addOption(new Option(1,"Procrastination"));
        q1.addOption(new Option(2,"Distractions"));
        q1.addOption(new Option(3,"Lack of motivation"));

        questions.add(q1);
        Question q2 = new Question(
        "How do you usually handle difficult tasks?"
        );

        q2.addOption(new Option(1,"Avoid them"));
        q2.addOption(new Option(2,"Try step by step"));
        q2.addOption(new Option(3,"Ask for help"));

        questions.add(q2);
    }
    public void displayGoals() {

        System.out.println("Choose your goal:");

        for(Goal goal : goals) {
            goal.displayGoal();
        }
    }


    public ArrayList<Question> getQuestions() {
        return questions;
    }
}