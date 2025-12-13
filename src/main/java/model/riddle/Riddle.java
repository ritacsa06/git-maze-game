package model.riddle;

public class Riddle {
    private final String question;
    private final String correctAnswer;

    public Riddle(String question, String correctAnswer) {
        this.question = question;
        this.correctAnswer = correctAnswer.toLowerCase().trim();
    }

    public String getQuestion() {
        return question;
    }

    public boolean checkAnswer(String answer) {
        if (answer == null) return false;
        return answer.toLowerCase().trim().equals(correctAnswer);
    }
}