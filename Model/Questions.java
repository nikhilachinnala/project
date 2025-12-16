package Model;


public abstract class Questions {
	protected String questionId;
	protected String text;
	protected String[] options;
	protected String correctAnswers;
	protected int marks;
	public Questions() {}

    public String getQuestionId() {return questionId; }
    public String getText() { return text; }
    public String[] getOptions() { return options; }
    public String getCorrectAnswer() { return correctAnswers; }
    public int getMarks() { return marks; }

	public abstract int evaluate(String response);

}