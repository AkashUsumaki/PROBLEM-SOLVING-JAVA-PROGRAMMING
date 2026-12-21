// Abstract Base Class
abstract class Question {
    protected String questionText;
    // Immutable once the question is created
    final int maxMarks;

    // Constructor
    Question(String questionText, int maxMarks) {
        this.questionText = questionText;
        this.maxMarks = maxMarks;
    }

    // Standard display format - final so subclasses cannot override it
    public final void displayQuestion() {
        System.out.println("----------------------------------------");
        System.out.println("Question: " + questionText);
        System.out.println("Max Marks: " + maxMarks);
    }

    // Abstract method: Evaluation differs by question type
    public abstract double evaluate(String studentAnswer);
}

// Subclass 1: Multiple Choice Question
class MCQQuestion extends Question {
    private String correctOption;

    MCQQuestion(String questionText, int maxMarks, String correctOption) {
        super(questionText, maxMarks);
        this.correctOption = correctOption;
    }

    // Evaluation rule: Exact match (case-insensitive) gets full marks, else 0
    @Override
    public double evaluate(String studentAnswer) {
        if (studentAnswer != null && studentAnswer.trim().equalsIgnoreCase(correctOption)) {
            return maxMarks;
        }
        return 0.0;
    }
}

// Subclass 2: Descriptive Question
class DescriptiveQuestion extends Question {
    private String[] keywords;

    DescriptiveQuestion(String questionText, int maxMarks, String[] keywords) {
        super(questionText, maxMarks);
        this.keywords = keywords;
    }

    // Evaluation rule: Marks awarded proportionally based on matching keywords
    @Override
    public double evaluate(String studentAnswer) {
        if (studentAnswer == null || studentAnswer.trim().isEmpty()) {
            return 0.0;
        }

        String lowerAnswer = studentAnswer.toLowerCase();
        int matchedCount = 0;

        for (String keyword : keywords) {
            if (lowerAnswer.contains(keyword.toLowerCase())) {
                matchedCount++;
            }
        }

        return ((double) matchedCount / keywords.length) * maxMarks;
    }
}

// Driver Class
public class QuestionAnswer {
    public static void main(String[] args) {
        // Parent references demonstrating runtime polymorphism
        Question mcq = new MCQQuestion(
            "Which keyword prevents a variable from being modified in Java? (A) static (B) final (C) abstract (D) super",
            5,
            "B"
        );

        Question descriptive = new DescriptiveQuestion(
            "Explain the concept of abstraction in Java.",
            10,
            new String[]{"hiding", "implementation", "abstract", "interface"}
        );

        // Testing MCQ
        mcq.displayQuestion();
        String mcqAnswer = "B";
        System.out.println("Student Answer: " + mcqAnswer);
        System.out.println("Marks Awarded: " + mcq.evaluate(mcqAnswer) + " / " + mcq.maxMarks);

        // Testing Descriptive Question
        descriptive.displayQuestion();
        String descAnswer = "Abstraction is about hiding implementation details using an abstract class.";
        System.out.println("Student Answer: " + descAnswer);
        System.out.println("Marks Awarded: " + descriptive.evaluate(descAnswer) + " / " + descriptive.maxMarks);
    }
}