# Smart Sequence
Smart Sequence is a game built with **JavaFX** version 21. It is a board game with player turns and rules to place a card in a board cell.
Connect 5 chips in a row, column or diagonal twice to win the game. Team Play is the best. Make sure to work as a team.

# About the Game
1. The game starts off with Player 1.
2. Each player belongs to a team.
3. Each team member must place a chip on a board cell that matches their selected card.
4. Connect 5 consecutive chips of the same team, either in a row, column or diagonal.
5. Connect two 5 sequences to win the game.
6. Each player is allotted 30 seconds to play their round.
7. If the player fails to make a move or fails to draw a card from the deck, the game continues without giving them a chance.
8. A player can swap their dead card once every round (a dead card is a card where both of its cells in the board are already filled and there is nowhere to place it).
9. A player is only able to place once on the board in every round, and the same goes for drawing a card from the deck.
10. Wild cards: one-eyed jacks (Spade and Heart) are used for removing an opponent's chip from a cell, and two-eyed jacks (Diamond and Club) for placing a chip anywhere on the board except cells that already have a chip and corner cells.

# Images from the live gameplay
![Main Menu](images/mainmenu.png)
![Game play](images/gameplay.png)

# Rules
1. Connect 5 chips in a row, column or diagonal.
2. You can not place a chip in corner cells.
3. You can not remove a chip from a sequence using a one-eyed jack.
4. You can not place a chip on top of another chip using a two-eyed jack.

# Prerequisites
1. Java 21 or above
2. Maven (JavaFX 21 is downloaded automatically)

# How to run the game from itch.io
1. Download the zip file from [itch.io](https://blunt444.itch.io/smart-sequence) (Windows only).
2. Right click the zip file and choose **Extract All** to unzip it.
3. Open the unzipped folder and double click **SmartSequence.exe**.

If Windows shows a "Windows protected your PC" warning, click **More info**, then **Run anyway**.

# How to run locally
1. Clone the repo:
   ```
   git clone https://github.com/Blunt444/Smart-Sequence.git
   ```
2. cd to the root folder:
   ```
   cd Smart-Sequence
   ```
3. Run the following command:
   ```
   mvn clean javafx:run
   ```
4. The game will open in fullscreen.

# Controls
1. Double click on your hand view cards to select the card for placement.
2. Triple click on your hand view cards to swap a dead card.
3. Double click on a board cell to place the selected card.
4. Double click on the deck to draw a card after placing a chip on the board.

# Zine
![Smart Sequence zine](images/SmartSequenceZine.jpeg)

The **Zine pdf** is located in the /images

# LICENSE
The code in this project is licensed under the [MIT License](LICENSE).
