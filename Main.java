public class Main {

    public static void main(String[] args) {

        QuestionBank bank = new QuestionBank();
        InputHelper input = new InputHelper();

        bank.displayGoals();

        int choice = input.getValidNumber(1,5);

        System.out.println("You selected goal: " + choice);


        for(Question q : bank.getQuestions()) {

            q.displayQuestion();

            int answer =
            input.getValidNumber(1, q.getOptionCount());

            System.out.println("Your answer: " + answer);
        }
    }
}