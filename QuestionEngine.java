import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class QuestionEngine {
    private List<Question> stage1Questions;
    private List<Question> stage2Questions;
    private List<Question> stage3Questions;
    private List<Element> remainingElements;
    private List<Element> allElements;

    public QuestionEngine(List<Element> allElements) {
        this.allElements = allElements;
        this.remainingElements = new ArrayList<>(allElements);
        initializeQuestions();
    }

    private void initializeQuestions() {
        stage1Questions = Arrays.asList(
            new YesNoQuestion("Is it a metal?", Element::isMetal),
            new YesNoQuestion("Is it a solid at room temperature?", Element::isSolidAtRoomTemp),
            new YesNoQuestion("Is it naturally occurring?", Element::isNaturallyOccurring),
            new YesNoQuestion("Is it radioactive?", Element::isRadioactive),
            new YesNoQuestion("Was it discovered before 1900?", Element::isDiscoveredBefore1900),
            new CategoryQuestion("Is it in the s-block?", "s"),
            new CategoryQuestion("Is it in the p-block?", "p"),
            new CategoryQuestion("Is it in the d-block?", "d")
        );

        stage2Questions = Arrays.asList(
            new YesNoQuestion("Is it magnetic?", Element::isMagnetic),
            new YesNoQuestion("Is it commonly used in electronics?", Element::isUsedInElectronics),
            new YesNoQuestion("Is it commonly used in medicine?", Element::isUsedInMedicine),
            new YesNoQuestion("Is it a Noble Gas?", Element::isNobleGas),
            new YesNoQuestion("Is it a Halogen?", Element::isHalogen),
            new YesNoQuestion("Is it an Alkali Metal?", Element::isAlkaliMetal),
            new YesNoQuestion("Is it used in construction?", Element::isUsedInConstruction)
        );

        stage3Questions = Arrays.asList(
            new NumericQuestion("Is its period greater than 3?", 3, true),
            new NumericQuestion("Is its group greater than 10?", 10, true),
            new NumericQuestion("Is its atomic number greater than 50?", 50, true),
            new NumericQuestion("Is its atomic number greater than 25?", 25, true)
        );
    }

    public List<Element> getRemainingElements() {
        return remainingElements;
    }

    public List<Integer> getRemainingAtomicNumbers() {
        return remainingElements.stream()
                .map(Element::getAtomicNumber)
                .collect(Collectors.toList());
    }

    public List<Integer> getEliminatedAtomicNumbers() {
        Set<Integer> remaining = remainingElements.stream()
                .map(Element::getAtomicNumber)
                .collect(Collectors.toSet());
        return allElements.stream()
                .map(Element::getAtomicNumber)
                .filter(atomicNum -> !remaining.contains(atomicNum))
                .collect(Collectors.toList());
    }

    public List<Element> getAllElements() {
        return new ArrayList<>(allElements);
    }

    public void eliminate(boolean answer, Question question) {
        remainingElements.removeIf(element -> question.evaluate(element) != answer);
    }

    public Question getNextQuestion() {
        if (remainingElements.isEmpty()) {
            return null;
        }
        if (remainingElements.size() == 1) {
            return null; // No more questions needed
        }

        // Stage 1: Broad category
        for (Question q : stage1Questions) {
            if (!isQuestionExhausted(q)) {
                return q;
            }
        }

        // Stage 2: Property questions
        for (Question q : stage2Questions) {
            if (!isQuestionExhausted(q)) {
                return q;
            }
        }

        // Stage 3: Numeric narrowing (only if remaining > 5)
        if (remainingElements.size() > 5) {
            for (Question q : stage3Questions) {
                if (!isQuestionExhausted(q)) {
                    return q;
                }
            }
        }

        // If all preset questions exhausted, generate dynamic
        return generateDynamicQuestion();
    }

    private boolean isQuestionExhausted(Question question) {
        // A question is exhausted if all remaining elements have the same answer
        boolean firstAnswer = question.evaluate(remainingElements.get(0));
        for (Element e : remainingElements) {
            if (question.evaluate(e) != firstAnswer) {
                return false;
            }
        }
        return true;
    }

    private Question generateDynamicQuestion() {
        // Find properties that differ
        Set<Integer> periods = new HashSet<>();
        Set<Integer> groups = new HashSet<>();
        Set<Integer> atomicNumbers = new HashSet<>();
        for (Element e : remainingElements) {
            periods.add(e.getPeriod());
            groups.add(e.getGroup());
            atomicNumbers.add(e.getAtomicNumber());
        }

        // Priority: period
        if (periods.size() > 1) {
            int mostCommonPeriod = getMostCommon(periods);
            return new DynamicQuestion("Is it in period " + mostCommonPeriod + "?", e -> e.getPeriod() == mostCommonPeriod);
        }

        // Group
        if (groups.size() > 1) {
            int mostCommonGroup = getMostCommon(groups);
            return new DynamicQuestion("Is its group number " + mostCommonGroup + "?", e -> e.getGroup() == mostCommonGroup);
        }

        // Atomic number range
        if (atomicNumbers.size() > 1) {
            List<Integer> sorted = new ArrayList<>(atomicNumbers);
            Collections.sort(sorted);
            int median = sorted.get(sorted.size() / 2);
            return new DynamicQuestion("Is its atomic number less than " + median + "?", e -> e.getAtomicNumber() < median);
        }

        // If all same, shouldn't happen
        return null;
    }

    private int getMostCommon(Set<Integer> set) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int val : set) {
            count.put(val, count.getOrDefault(val, 0) + 1);
        }
        return count.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
    }

    public void removeElement(Element element) {
        remainingElements.remove(element);
    }

    public boolean isFinished() {
        return remainingElements.size() == 1;
    }
}