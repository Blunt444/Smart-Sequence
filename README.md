# Smart Sequence
Smart Sequence is a game built with **JavaFx** version 21. It is a board game with player turns and rules to place a card in a board cell.
Connect 5 chips in a row or diagonal twice to win the game. Team Play is the best. Make sure to work in team.

# About the Game
1. The game starts off with the Player 1.
2. Each player belongs to a team.
3. Each team member must place a card in a designated board cell.
4. Connect 5 concecutive chips must be the same team either in a row or in a diagonal.
5. Connect two 5 sequence to win the game.
6. Each player is alotted with 30seconds to play their round.
7. If the player is failed to make a move or failed to draw their card from the deck, the game continues without giving them a chance.
8. Player can swap their dead card once every round(Dead card is a card where the allotted cell in the board is already filled and nowhere to place).
9. Player only able to place once in the board in every round same goes for drawing a card from deck.
10. Wild cards: One eyed(Spade and Heart) used for removing oppnent's chip from a cell and two eyed jack(Diamond and Club) for placing the chip anywhere in the board except already placed or corner cells.

# Rules
1. Connect 5 chips in a row or in a diagonal.
2. A chip can be in a sequence of atmost 2.
3. You can not place a chip in corner cells.
4. You can not remove a chip from a sequence using one eyed jack.
5. You can not place a chip on top of another chip using two eyed jack. 

# Prerequisites
1. Java above 21
2. JavaFx above 21.

# How to run locally
1. Clone the repo.
2. Cd to the root folder.
3. run the following command
mvn clean javafx:run
4. A small window will be popped up!


