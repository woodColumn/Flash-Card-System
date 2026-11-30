# Flash-Card-System

Lets user manage and save flashcards in different sets, as well as take a test with them.

## The Problem

In high school, I used Quizlet extensively, which is a website that allows users to create flashcards and offers various ways to go through them to study. However, Quizlet has ads, and there are features locked behind a paywall, and it requires internet. I wanted to sidestep these problems while still having an easy way to create and study virtual flashcards (physical flashcards are often inconvenient when studying outside of my dorm for short periods of time), so I decided to create my own virtual flashcard system.

## How It Works

Upon starting the program, the user inputs a flash card set name. If a matching file is found, it is read. If the file is not found, the user has the option to create a new file with that name. The program uses a Java Arraylist of Card objects to keep track of cards. It allows the user to take a test where they answer these cards. They have the option to enable random order, only favorites, and the displaying of answers upon getting a question wrong. After each question they are told if they were right or not. At the end of the test they are given their score. The user is also able to display all current card information and edit, add, or remove cards. Every time the information contained by a flash card changes, the set's corresponding file is updated. Each card contains a question, answer, the number of times the user has gotten the question wrong, the number of times the user has gotten the question right, and whether or not the user has marked the card as favorite.

![System diagram](System_Diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** BufferedReader, FilefReader, BufferedWriter, FileWriter, IOException, File, ArrayList
- **External tools:** Github
- **Data storage:** csv files in Flash-Card-System folder

## Setup

- Clone repository
- Make sure to have a JVM so that java can run
- Compile FlashCard.java
- Compile main.java

```bash
git clone https://github.com/woodColumn/Flash-Card-System
cd Flash-Card-System
Javac FlashCard.java
Javac main.java
```

## Usage

To start the program, execute the main java file

```bash
java main
```

### Selecting flash card set

The first time running the program, there will be no flash card sets available, so a new set will have to be made

```bash
Flashcard System has started
Input name of flashcard set
<your flash card set name>
<your flash card set name> not found
Would you like to create a new flashcard set named <your flash card set name>?
yes
```

If you have already made a file, you should get this confirmation message

```bash
<your flash card set name> found
```

If you have already made a set and are getting the error message, you may be mispelling it. Look in the Flash-Card-System folder. Each existing flash card set has a corresponding file with the format (flash card set name).txt

After this step, you will enter the main menu. From here you can choose to enter the viewing menu, take a test, or quit the program.
To quit the program, simply type "exit". 
Data is saved to the file every time a change is made, so typing exit is not necessary to save the flash card data.

### View menu

To enter the view menu, input "view". If there are no cards yet, the message "No cards" will be displayed.

```bash
Would you like to view cards, test, or exit?
view


No cards

Would you like to add a card, edit a card, or return?
```

from the viewing menu, you can choose to add or edit cards.
To add a card, type "add"

Upon adding a flash card, you can put in the question and answer. Both must not contain commas, and cannot be empty

```bash
What is the question?
<your question>
What is the answer?
<your answer>
```

After adding a flash card, it should be displayed, along with any previous cards

```bash
#1
Question: <your question>
Answer: <your answer>
Times Correct: 0
Times Incorrect: 0
Favorite status: false
```

To edit a card, type "edit" from the view menu and then type the number that corresponds to the card you want to edit. This number is displayed above the card. For example, to edit the first card you made, type "1".
Attempting to edit when there are no cards will result in an error message

```bash
Would you like to add a card, edit a card, or return?
edit
Select flashcard number to edit
1
```

After selecting the card number, there are 6 options available. Type either "question", "answer", "favorite", "unfavorite", "delete", or "quit"
- "question" allows the question to be edited, the process is the same as choosing a question when adding a card
- "answer" allows the answer to be edited, the process is the same as choosing a question when adding a card
- "favorite" changes the favorite status of the card from false to true if the status is initially false, and does nothing if the status is already true
- "unfavorite" changes the favorite status of the card from true to false if the status is initially true, and does nothing if the status is already false
- "delete" deletes the card
- "quit" returns to the viewing menu without making any changes

To leave the viewing menu, type "return"

```bash
Would you like to add a card, edit a card, or return?
return
Would you like to view cards, test, or exit?
```

### Testing

To initiate a test, type "test" (A test cannot be initiated unless the current flash card set has at least one flash card). 
After this, you will be prompted with 2 or 3 test options that can be enabled by typing "yes" or disabled by typing "no"
- "Randomize order" asks the card questions in a random order if enabled, and in added order if disabled
- "Show answers" shows the correct answer upon an incorrect user answer if enabled, and does not if disabled
- "Only user favorited cards results in a test that only contains cards marked as favorite if enabled, and does not if disabled (this option is only available if there is at least one flash card that is marked as favorite)

```bash
Would you like to view cards, test, or exit?
test
Randomize order?
yes
Show answers?
yes
Only use favorited cards?
no
```
After this, the test will begin. Each card that is being tested on will display it's question. Type what you believe to be the answer for each one, and the program will say if it was correct or not. If Show answers is enabled, the correct answer will be displayed after an incorrect one is inputed.
In the example below, randomize order and show answers are both enabled

```bash
<card 2 question>
<user input (correct answer)>

Correct !

<card 1 question>
<user input (correct answer)>

Correct !

<card 3 question>
<user input (incorrect answer)>

Incorrect !

Correct Answer: <card 3 answer>
```
After the test has finished, the results are displayed and the user returns to the main menu

```bash
The test has concluded

Number correct: 2

Number incorrect: 1

Percent correct: 66.67%

Would you like to view cards, test, or exit?
```

## Roadmap

- [X] Ability to “favorite” certain cards and only study those
- [ ] Ability to switch flash card sets (files) within program
- [X] Randomized question display order (Ended up as part of the MVP)
- [ ] Way to organize cards based on number of times gotten incorrect/correct or ratio

## Author

Logan, [Github Account](https://github.com/woodColumn)

## Demo

https://youtu.be/LKvbQSPfYjM
