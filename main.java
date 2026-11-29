import java.io.BufferedReader;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;

/**
 *  Flash Card System Main
 *
 * Flash card system. Allows users to view flash cards or test. After viewing cards, allows users to add, edit, and delete cards.
 * Flash card data is saved to a file in csv format, and can be read upon starting the program if an existing flash card set is inputted.
 *
 * @author Logan Gierahn
 * @version November 29, 2026
 *
 */

public class main {

    void main () throws IOException {

        String fileName;                                        // This String will hold the file name without the ".txt" ending
        String userAnswer;                                      // This String will hold user inputs
        ArrayList<FlashCard> cards = new ArrayList<>();         // This arraylist will hold each flash card in the current set

    BufferedReader input;


    IO.println("Flashcard System has started");

        while (true) {                                          // While loop that runs until either a user's inputed flashcard
                                                                // set is found or a new file is successfully created
            IO.println("Input name of flashcard set");

            fileName = IO.readln();

            try {                                                                   // Try to set up buffered reader using the file user inputed
                                                                                    // Actual name of file = fileName + ".txt"
                input = new BufferedReader(new FileReader(fileName + ".txt"));

                IO.println(fileName + " found");                                    // If BufferedReader is successfully created, the file must exist
                                                                                    // Inform the user and break out of the loop
                break;

            } catch (IOException e) {                                               // If BufferedReader is not successfully created, the file could not be found
                                                                                    // Inform the user and ask if they would like to create a new flashcard set
                IO.println(fileName + " not found");
                IO.println("Would you like to create a new flashcard set named " + fileName + "?");

                userAnswer = IO.readln();

                while (userAnswer == null || !(userAnswer.equals("yes") || userAnswer.equals("no"))) {      // Repeatedly ask for user input until
                                                                                                            // it is either "yes" or "no"
                    IO.println("Invalid response, please input \"yes\" or \"no\"");
                    userAnswer = IO.readln();
                }


                if (userAnswer.equals("yes")) {                             // If user answers "yes" try to create a new file using the inputed flashcard set name.
                                                                            // If the file is successfully created, break out of the loop.
                    try {                                                   // If the user answers "no", the while loop continues and
                                                                            // the user is once again asked to input a file name
                        File cardFile = new File(fileName + ".txt");
                        cardFile.createNewFile();

                        input = new BufferedReader(new FileReader(fileName + ".txt"));

                        break;

                    } catch (Exception IOException) {                       // If the file is not successfully created, indicated
                        IO.println("Error creating file");                  // by "new BufferedReader()" causing an error,
                    }                                                       // inform the user and continue the while loop, once
                                                                            // again asking the user to input a file name
                }

            }
        }

        String flashCardData;       // String to contain one line of the flash card set file
                                    // File format: (question),(answer),(number of times user got correct),(number of times user got incorrect),(favorite status)
        try {                       // A csv file format was chosen over an object file format because csv files are human
                                    // readable/writeable, which makes them much easier to test/debug with
            flashCardData = input.readLine();

        } catch (IOException e) {
            throw new IOException();
        }

        while (!(flashCardData == null)) {                              // While there is still data in the file, use .split to make an array containing
                                                                        // each flash card's data, then use this data to create a new Flash card
            String[] flashCardDataArray = flashCardData.split(",");     // and add it to the cards arraylist
            FlashCard flashCard = new FlashCard(flashCardDataArray[0], flashCardDataArray[1], Integer.parseInt(flashCardDataArray[2]),
                    Integer.parseInt(flashCardDataArray[3]), Boolean.parseBoolean(flashCardDataArray[4]));

            cards.add(flashCard);
            flashCardData = input.readLine();
        }

        input.close();

        while (true) {                  // Main menu loop. Asks user if they want to view cards, test, or exit
                                        // Loop continues until user types "exit", in which case the program terminates
            IO.println("Would you like to view cards, test, or exit?");
            userAnswer = IO.readln();

            while (userAnswer == null || !(userAnswer.equals("view") || userAnswer.equals("test") || userAnswer.equals("exit"))) {

                IO.println("Invalid response, please input \"view\", \"test\", or \"exit\"");
                userAnswer = IO.readln();
            }

            if (userAnswer.equals("exit")) {
                return;
            }

            if (userAnswer.equals("view")) {

                viewCards(cards, fileName);

            }

            if (userAnswer.equals("test")) {

                if (cards.size() == 0) {                            // Prevents user from testing when they have no cards
                    IO.println("\nNo cards to test with\n");
                } else {
                    testCards(cards, fileName);
                }
            }

        }


    }

	
    public void viewCards(ArrayList<FlashCard> cards, String fileName) throws IOException {     // Function that displays cards, and allows
                                                                                                // for the adding and editing of cards
        IO.println();

        String userAnswer;

        while (true) {              // View menu loop. Displays cards, allows user to edit/add, then displays again
                                    // Loop ends when user decides to "return", which returns the user to the main menu loop
            displayCards(cards);

            IO.println("Would you like to add a card, edit a card, or return?");
            userAnswer = IO.readln();

            while (userAnswer == null || !(userAnswer.equals("add") || userAnswer.equals("edit") || userAnswer.equals("return"))) { // Asks user what action
                                                                                                                                    // to take from the viewing
                IO.println("Invalid response, please input \"add\", \"edit\", or \"return\"");                                      // menu until valid input
                userAnswer = IO.readln();
            }

            if (userAnswer.equals("add")) {             // If user selects add, ask for the question and answer until valid inputs
                                                        // A valid input cannot have a comma (messes up file) or an empty string (messes up reading file)
                IO.println("What is the question?");    // A valid input cannot be null, as this causes .equals() to throw an error
                String question = IO.readln();          // After the question and answer are gotten, create a new flashcard and update the file

                while (true) {

                    if (question == null || question.equals("")) {
                        IO.println("What is the question?");
                    } else if (question.indexOf(",") != -1) {
                        IO.println("Question cannot contain commas. Try again");
                    } else {
                        break;
                    }

                    question = IO.readln();
                }

                IO.println("What is the answer?");
                String answer = IO.readln();

                while (true) {

                    if (answer == null || answer.equals("")) {
                        IO.println("What is the answer?");
                    } else if (answer.indexOf(",") != -1) {
                        IO.println("Answer cannot contain commas. Try again");
                    } else {
                        break;
                    }

                    answer = IO.readln();
                }

                cards.add(new FlashCard(question, answer));
                updateFile(cards, fileName);

            } else if (userAnswer.equals("edit")) {     // If user selects edit, and there are no cards, continue view menu loop,
                                                        // which will display that there are no cards when displayCards() is called
                int cardNumber;                         // If there are cards, ask user to enter card number until valid

                if (cards.size() != 0) {

                    IO.println("Select flashcard number to edit");

                    while (true) {          // Loop that continually prompts user for card number until they put in a valid one
                                            // try-catch catches answers that are not integers and the if block catches
                        try {               // answers that do not correspond to an real card

                            cardNumber = Integer.parseInt(IO.readln());

                            if (cardNumber < 1 || cardNumber > cards.size()) {

                                IO.println("Card #" + cardNumber + " does not exist. Please select from one of the following cards");
                                displayCards(cards);

                            } else {
                                break;
                            }

                        } catch (Exception e) {

                            IO.println("Type a whole number");

                        }

                    }


                    IO.print("Would you like to change the question, change the answer, ");     // Asks user how they would like to edit
                    if (cards.get(cardNumber - 1).getFavoriteStatus()) {                        // the card until valid input
                        IO.print("unfavorite");                                                 // Display either "favorite" or "unfavorite"
                    } else {                                                                    // as options based on the current favorite
                        IO.print("favorite");                                                   // status of the selected card
                    }
                    IO.println(", delete, or quit?");
                    userAnswer = IO.readln();

                    while (userAnswer == null || !(userAnswer.equals("question") || userAnswer.equals("answer") || userAnswer.equals("unfavorite") || userAnswer.equals("favorite")
                            || userAnswer.equals("delete") || userAnswer.equals("quit"))) {

                        IO.print("Invalid response, please input \"question\", \"answer\", ");
                        if (cards.get(cardNumber - 1).getFavoriteStatus()) {
                            IO.print("\"unfavorite\"");
                        } else {
                            IO.print("\"favorite\"");
                        }
                        IO.println(", \"delete\", or \"quit\"");

                        userAnswer = IO.readln();
                    }

                    if (userAnswer.equals("question")) {        // If user selects question, prompt them for the new question until it is valid.
                                                                // A valid question cannot have a comma (messes up file) or an empty string (messes up reading file)
                        IO.println("What is the question?");    // A valid question cannot be null, as this causes .equals() to throw an error
                        String question = IO.readln();          // Once the question is valid, change the selected card's question and update the file

                        while (true) {

                            if (question == null || question.equals("")) {
                                IO.println("What is the question?");
                            } else if (question.indexOf(",") != -1) {
                                IO.println("Question cannot contain commas. Try again");
                            } else {
                                break;
                            }

                            question = IO.readln();
                        }

                        cards.get(cardNumber - 1).setQuestion(question);
                        updateFile(cards, fileName);

                    } else if (userAnswer.equals("answer")) {   // If user selects answer, prompt them for the new answer until it is valid.
                                                                // A valid answer cannot have a comma (messes up file) or an empty string (messes up reading file)
                        IO.println("What is the answer?");      // A valid answer cannot be null, as this causes .equals() to throw an error
                        String answer = IO.readln();            // Once the answer is valid, change the selected card's answer and update the file

                        while (true) {

                            if (answer == null || answer.equals("")) {
                                IO.println("What is the answer?");
                            } else if (answer.indexOf(",") != -1) {
                                IO.println("Answer cannot contain commas. Try again");
                            } else {
                                break;
                            }

                            answer = IO.readln();
                        }

                        cards.get(cardNumber - 1).setAnswer(answer);
                        updateFile(cards, fileName);

                    } else if (userAnswer.equals("delete")) {           // If user answers delete, remove the selected
                                                                        // from the arraylist and update the file
                        cards.remove(cardNumber - 1);
                        updateFile(cards, fileName);

                    } else if (userAnswer.equals("unfavorite")) {               // If user answers unfavorite and the card is
                                                                                // already not favorited, tell the user.
                        if (cards.get(cardNumber - 1).getFavoriteStatus()) {    // If the card is favorited, toggle the favorite
                            cards.get(cardNumber - 1).toggleFavorite();         // status and update the file
                            updateFile(cards, fileName);
                        } else {
                            IO.println("\nThis card is already not favorited");
                        }

                    } else if (userAnswer.equals("favorite")) {                 // If user answers favorite and the card is
                                                                                // already not favorited, tell the user.
                        if (cards.get(cardNumber - 1).getFavoriteStatus()) {    // If the card is favorited, toggle the favorite
                            IO.println("\nThis card is already favorited");     // status and update the file
                        } else {
                            cards.get(cardNumber - 1).toggleFavorite();
                            updateFile(cards, fileName);
                        }
                    }

                }

            } else {        // If the user didn't type either "add", "edit", "unfavorite", or "favorite",
                return;     // they must've typed return. In this case, exit the viewing loop and return to the main menu loop
            }
        }
    }

    public void testCards(ArrayList<FlashCard> cards, String fileName) throws IOException {

        boolean showAnswers = false;                    // If true, show the correct answer when user gives incorrect answer
        boolean random = false;                         // If true, display questions in a random order
        boolean onlyFavorite = false;                   // If true, only test the user on cards they have marked as favorite
        String userAnswer;
        int testCorrectNum = 0;                         // Keeps track of how many questions the user got correct for a single test


        IO.println("Randomize order?");

        userAnswer = IO.readln();
        while (userAnswer == null || !(userAnswer.equals("yes") || userAnswer.equals("no"))) {          // Repeatedly ask for user input until
                                                                                                        // it is either "yes" or "no"
            IO.println("Invalid response, please input \"yes\" or \"no\"");
            userAnswer = IO.readln();
        }

        if (userAnswer.equals("yes")) {             // If user selects yes, flag random order as true
            random = true;
        }


        IO.println("Show answers?");

        userAnswer = IO.readln();
        while (userAnswer == null || !(userAnswer.equals("yes") || userAnswer.equals("no"))) {          // Repeatedly ask for user input until
                                                                                                        // it is either "yes" or "no"
            IO.println("Invalid response, please input \"yes\" or \"no\"");
            userAnswer = IO.readln();
        }

        if (userAnswer.equals("yes")) {             // If user selects yes, flag show answers as true
            showAnswers = true;
        }

        if (checkFavoriteExists(cards)) {

            IO.println("Only use favorited cards?");

            userAnswer = IO.readln();
            while (userAnswer == null || !(userAnswer.equals("yes") || userAnswer.equals("no"))) {          // Repeatedly ask for user input until
                                                                                                            // it is either "yes" or "no"
                IO.println("Invalid response, please input \"yes\" or \"no\"");
                userAnswer = IO.readln();
            }

            if (userAnswer.equals("yes")) {             // If user selects yes, flag only favorite as true
                onlyFavorite = true;
            }
        }


        ArrayList<FlashCard> testCards;             // Arraylist of cards that will be used for the test

        if (onlyFavorite) {

            if (random) {                                               // If user had chosen to randomize and use favorites,
                testCards = randomizeOrder(getOnlyFavorites(cards));    // set test cards equal to a randomized order of favorite cards
            } else {                                                    // from the main cards arraylist
                testCards = getOnlyFavorites(cards);                    // If user had chosen not to randomize but to use favorites,
            }                                                           // set test cards equal to the favorite cards from the main cards arrayList

        } else {

            if (random) {                               // If user had chosen to randomize but not use favorites,
                testCards = randomizeOrder(cards);      // set test cards equal to a randomized order of the main cards arrayList
            } else {
                testCards = cards;                      // If user had chosen not to randomize or use favorites,
            }                                           // set test cards equal to the main cards arrayList

        }

        for (int i = 0; i < testCards.size(); i++) {        // For each card in the test arraylist, display the question, get user answer,
                                                            // and respond accordingly
            IO.println(testCards.get(i).getQuestion());
            String answer = IO.readln();
            IO.println();

            while (answer == null) {                            // Prevents user from entering null as there answer.
                                                                // Null previously resulted in an incorrect answer, but through
                IO.println(testCards.get(i).getQuestion());     // testing I found that when control + C was pressed to reset
                answer = IO.readln();                           // terminal, null would be entered, then updateFile() would be called
                IO.println();                                   // and a fileWriter would open, but then be forcibly closed before
                                                                // the file could be updated, resulting in corrupted data
            }

            if (answer.equals(testCards.get(i).getAnswer())) {  // If user answer is correct, inform them and update the amount correct

                IO.println("Correct !\n");

                testCards.get(i).addCorrect();

                testCorrectNum++;

            } else {                                            // If user answer is not correct, inform them and update the amount incorrect

                IO.println("Incorrect !\n");

                testCards.get(i).addIncorrect();

                if (showAnswers) {                                                      // If user had selected to show answers, show the answer
                    IO.println("Correct Answer: " + testCards.get(i).getAnswer());
                    IO.println();
                }
            }

            updateFile(cards, fileName);        // Update the file to contain the new numCorrect/numIncorrect
        }

        IO.println("The test has concluded");                   // Display test results
        IO.println();
        IO.println("Number correct: " + testCorrectNum);
        IO.println();
        IO.println("Number incorrect: " + (testCards.size() - testCorrectNum));
        IO.println();
        IO.println("Percent correct: " + String.format("%.2f", ((double)testCorrectNum / testCards.size()) * 100) + "%");
        IO.println();
    }


    public void updateFile(ArrayList<FlashCard> cards, String fileName) throws IOException {    // Rewrites the flash card set csv file
                                                                                                // using the current card array
        BufferedWriter output = new BufferedWriter(new FileWriter(fileName + ".txt"));

        for (int i = 0; i < cards.size(); i++) {

            output.write(cards.get(i).getQuestion() + "," + cards.get(i).getAnswer() + "," + cards.get(i).getNumCorrect()
                    + "," + cards.get(i).getNumIncorrect() + "," + cards.get(i).getFavoriteStatus() + "\n");
        }

        output.close();
    }


    public void displayCards(ArrayList<FlashCard> cards) {                      // Method to display current card information

        IO.println();

        if (cards.size() == 0) {                                                // If there are no cards, display unique message

            IO.println("No cards");
            IO.println();
        }

        for (int i = 0; i < cards.size(); i++) {                                // Display card information for
            IO.println("#" + (i + 1));                                          // each card in the arraylist
            IO.println("Question: " + cards.get(i).getQuestion());
            IO.println("Answer: " + cards.get(i).getAnswer());
            IO.println("Times Correct: " + cards.get(i).getNumCorrect());
            IO.println("Times Incorrect: " + cards.get(i).getNumIncorrect());
            IO.println("Favorite status: " + cards.get(i).getFavoriteStatus());
            IO.println();
        }
    }


    public ArrayList<FlashCard> randomizeOrder(ArrayList<FlashCard> cards) {            // Function that returns a copy of the
                                                                                        // flash card array in random order
        ArrayList<FlashCard> cardsCopy = new ArrayList<FlashCard>();        // Array that holds original cards, which will be removed one by one
        ArrayList<FlashCard> randomizedCards = new ArrayList<FlashCard>();  // Array that will hold original cards, in a randomized order

        for (int i = 0; i < cards.size(); i++) {                                        // Add each flash card from the original arraylist into
            cardsCopy.add(cards.get(i));                                                // a temporary copy
        }

        for (int i = 0; i < cards.size(); i++) {    // Add each card from the copy array to the randomized array in a random order
            int targetIndex = (int)Math.floor(Math.random() * cardsCopy.size());        // Select a random index that exists in the temporary arraylist copy
            randomizedCards.add(cardsCopy.get(targetIndex));                            // Add the flash card at the selected index to a randomized array
            cardsCopy.remove(targetIndex);                                              // Remove that same card from the copy array
        }

        return randomizedCards;
    }


    public ArrayList<FlashCard> getOnlyFavorites(ArrayList<FlashCard> cards) {      // Returns an arraylist containing all the cards
                                                                                    // marked as "favorite" in the given arraylist
        ArrayList<FlashCard> favoriteCards = new ArrayList<FlashCard>();

        for (int i = 0; i < cards.size(); i++) {                // Check if each card in the given cards arraylist is favorited
                                                                // and add it to the favorites arraylist if it is favorited
            if (cards.get(i).getFavoriteStatus()) {
                favoriteCards.add(cards.get(i));
            }
        }

        return favoriteCards;
    }


    public boolean checkFavoriteExists(ArrayList<FlashCard> cards) {        // Returns true if at least one card in the given
                                                                            // arraylist is marked as favorite
        for (int i = 0; i < cards.size(); i++) {

            if (cards.get(i).getFavoriteStatus()) {
                return true;
            }

        }

        return false;
    }

}