
package Model;

public class MCQ extends Questions {

    public MCQ(String id, String text, String[] options, String correctAnswers, int marks) {
        this.questionId = id;
        this.text = text;
        this.options = options;
        this.correctAnswers = correctAnswers;
        this.marks = marks;
    }

    public int evaluate(String responses) {
        if (responses == null || responses.isBlank())
            return 0;

        return responses.equalsIgnoreCase(correctAnswers) ? marks : 0;
    }
}