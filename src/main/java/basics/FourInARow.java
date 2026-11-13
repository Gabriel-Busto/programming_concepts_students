package basics;


/**
 * A class that represents a game of Four in a Row.
 * The game is played on a 6x7 board.
 * A player wins when he has 4 pieces in a row, column or diagonal.
 *
 * FourInARow is a two-player connection rack game, in which the players choose a color and
 * then take turns dropping colored tokens into a six-row, seven-column vertically suspended grid.
 * The pieces fall straight down, occupying the lowest available space within the column.
 *
 * The objective of the game is to be the first to form a horizontal,
 * vertical, or diagonal line of four of one's own tokens.
 *
 * Your tasks are to model the game and implement the method hasWon(char player) that returns true.
 * if the player has won the game.
 * We advise you to model the state of the game with an internal 2D array of char.
 */
public class FourInARow {
    private static final int ROWS = 6;
    private static final int COLUMNS = 7;

    private static final char EMPTY = '-';
    private static final char[] PLAYERS = {'X', 'O'};

     // add your own instance variables here
    private final char[][] grid = new char [ROWS][COLUMNS];

    public FourInARow() {
         // add your own code here
        for (int i = 0; i < ROWS; i++){
            for (int j = 0; j < COLUMNS; j++){
                grid[i][j] = EMPTY;
            }
        }
    }
    private boolean isPlayer(char player) {
        for (char p : PLAYERS) {
            if (player == p) {return true;}
        }
        return false;
    }
    /**
     * Play a piece in column j for the given player.
     * @param j the column index
     * @param player the player (X or O)
     * @throws IllegalArgumentException if j is not a valid column index or if the column is full or if the player is not X or O
     */
    public void play(int j, char player) {
        if ( j < 0 || COLUMNS <= j) {
            throw new IllegalArgumentException("Cette position n'est pas valide.");
        }
        if (grid[0][j] != EMPTY){
           throw new IllegalArgumentException("Cette colonne est déjà pleine.");
        }
        if (! isPlayer(player)) {
            throw new IllegalArgumentException("Ce joueur n'est pas valide.");
        }
        for (int i = ROWS - 1; i >= 0; i--) {
            if (grid[i][j] == EMPTY) {
                grid[i][j] = player;
                return;
            }
        }
    }


    /**
     * Returns true if the player has won the game.
     * @param player the player (X or O)
     * @return true if the player has won the game
     * @throws IllegalArgumentException if the player is not X or O
     */
    public boolean hasWon(char player) {
        if (! isPlayer(player)) {
            throw new IllegalArgumentException("Ce joueur n'est pas valide.");
        }
        for (int i = 0; i < ROWS; i ++) {
            for (int j = 0; j < COLUMNS - 3; j++) {
                char current = grid[i][j];
                if (current == player) {
                    if (current == grid[i][j + 1]) {
                        if (current == grid[i][j + 2]) {
                            if (current == grid[i][j + 3]) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < ROWS - 3; i ++) {
            for (int j = 0; j < COLUMNS; j++) {
                char current = grid[i][j];
                if (current == player) {
                    if (current == grid[i+1][j]) {
                        if (current == grid[i+2][j]) {
                            if (current == grid[i+3][j]) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < ROWS - 3; i++) {
            for (int j = 0; j < COLUMNS - 3; j++) {
                char current = grid[i][j];
                if (current == player) {
                    if (current == grid[i+1][j+1]) {
                        if (current == grid[i+2][j+2]) {
                            if (current == grid[i+3][j+3]) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        for (int i = ROWS - 4; i >= 0; i--) {
            for (int j = 3; j < COLUMNS; j++) {
                char current = grid[i][j];
                if (current == player) {
                    if (current == grid[i+1][j-1]) {
                        if (current == grid[i+2][j-2]) {
                            if (current == grid[i+3][j-3]) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
