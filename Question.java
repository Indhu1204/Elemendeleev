import java.util.function.Predicate;

abstract class Question {
    protected String questionText;

    public Question(String questionText) {
        this.questionText = questionText;
    }

    public abstract boolean evaluate(Element element);

    public String getQuestionText() {
        return questionText;
    }
}

class YesNoQuestion extends Question {
    private Predicate<Element> predicate;

    public YesNoQuestion(String questionText, Predicate<Element> predicate) {
        super(questionText);
        this.predicate = predicate;
    }

    @Override
    public boolean evaluate(Element element) {
        return predicate.test(element);
    }
}

class NumericQuestion extends Question {
    private int threshold;
    private boolean greaterThan;

    public NumericQuestion(String questionText, int threshold, boolean greaterThan) {
        super(questionText);
        this.threshold = threshold;
        this.greaterThan = greaterThan;
    }

    @Override
    public boolean evaluate(Element element) {
        if (greaterThan) {
            return element.getAtomicNumber() > threshold;
        } else {
            return element.getAtomicNumber() < threshold;
        }
    }
}

class CategoryQuestion extends Question {
    private String category;

    public CategoryQuestion(String questionText, String category) {
        super(questionText);
        this.category = category;
    }

    @Override
    public boolean evaluate(Element element) {
        return element.getBlock().equals(category);
    }
}

class DynamicQuestion extends Question {
    private Predicate<Element> predicate;

    public DynamicQuestion(String questionText, Predicate<Element> predicate) {
        super(questionText);
        this.predicate = predicate;
    }

    @Override
    public boolean evaluate(Element element) {
        return predicate.test(element);
    }
}