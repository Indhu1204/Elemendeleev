import java.util.List;
import java.util.Scanner;

public class GameSession {
    enum GameState { START, ASKING, GUESSING, GAME_OVER }

    private QuestionEngine engine;
    private Scanner scanner;
    private List<Element> allElements;
    private GameState state = GameState.START;

    public void startGame() {
        while (state != GameState.GAME_OVER) {
            switch (state) {
                case START:
                    printHeader();
                    System.out.println("Think of an element from the s, d, or p block of the periodic table.");
                    System.out.println("I'll try to guess it by asking yes/no questions.");
                    System.out.println("Answer with 'yes' or 'no' (or 'y'/'n').");
                    System.out.println("Press Enter to start...");
                    scanner.nextLine();
                    state = GameState.ASKING;
                    break;

                case ASKING:
                    while (!engine.isFinished()) {
                        Question question = engine.getNextQuestion();
                        if (question == null) {
                            state = GameState.GUESSING;
                            break;
                        }
                        System.out.println("\n" + question.getQuestionText());
                        String answer = getYesNoAnswer();
                        boolean boolAnswer = answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y");
                        engine.eliminate(boolAnswer, question);
                        System.out.println("Elements remaining: " + engine.getRemainingElements().size());
                        if (engine.getRemainingElements().size() == 0) {
                            System.out.println("Something went wrong, no elements left.");
                            state = GameState.GAME_OVER;
                            break;
                        }
                    }
                    if (state != GameState.GAME_OVER) {
                        state = GameState.GUESSING;
                    }
                    break;

                case GUESSING:
                    makeFinalGuess();
                    break;

                case GAME_OVER:
                    // Should not reach here
                    break;
            }
        }

        // After game over, ask to play again
        System.out.println("Do you want to play again? (yes/no)");
        String again = getYesNoAnswer();
        if (again.equalsIgnoreCase("yes") || again.equalsIgnoreCase("y")) {
            // Reset game
            allElements = ElementDatabase.getElements();
            engine = new QuestionEngine(allElements);
            state = GameState.START;
            startGame(); // Recursive call to restart
        } else {
            System.exit(0);
        }
    }

    private void makeFinalGuess() {
        Element guess = engine.getRemainingElements().get(0);
        System.out.println("\nI think it's: " + guess.getName() + "!");
        System.out.println("Is that correct? (yes/no)");
        String confirm = getYesNoAnswer();
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            System.out.println("Great! I guessed it!");
            System.out.println("Symbol: " + guess.getSymbol());
            System.out.println("Atomic Number: " + guess.getAtomicNumber());
            System.out.println("Fun Fact: " + guess.getFunFact());
            state = GameState.GAME_OVER;
        } else {
            System.out.println("Hmm let me think more...");
            engine.removeElement(guess);
            if (engine.getRemainingElements().size() == 0) {
                System.out.println("No more possible elements. The element you're thinking of might not be in my database.");
                state = GameState.GAME_OVER;
            } else {
                state = GameState.ASKING; // Continue asking questions
            }
        }
    }

    private String getYesNoAnswer() {
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("y") || input.equals("no") || input.equals("n")) {
                return input;
            }
            System.out.println("Please answer 'yes' or 'no' (or 'y'/'n').");
        }
    }

    private void printHeader() {
        System.out.println("=========================================");
        System.out.println("          ELEMENDELEEV");
        System.out.println("=========================================");
        System.out.println("   _____     _ _           _   _");
        System.out.println("  | ____|___| | | ___  ___| |_(_)");
        System.out.println("  |  _| / _ \\ | |/ _ \\/ __| __| |");
        System.out.println("  | |__|  __/ | |  __/\\__ \\ |_| |");
        System.out.println("  |_____\\___|_|_|\\___||___/\\__|_|");
        System.out.println("=========================================");
    }
}