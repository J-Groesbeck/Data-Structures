package game.values;

public enum Questions {
    QUESTION1("How many turns did the game last?"), // 28
    QUESTION2("How many pieces were on your board?"), // 6
    QUESTION3("What is the maximum number of pieces possible for a game?"), // 7
    QUESTION4("What is the minimum dice roll possible?"), // 1
    QUESTION5("What is the maximum dice roll possible?"), // 8
    QUESTION6("How many tiles are on your board?"), // 93
    QUESTION7("How many BONUS tiles are on your board?"), // 15
    QUESTION8("How many pieces finished the game?"), // 6
    QUESTION9("Which piece had the most coins at the end of the game?"), // Anchor
    QUESTION10("Which piece had the least coins at the end of the game?"); // Ship

    private final String question;

    private Questions(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }
}
