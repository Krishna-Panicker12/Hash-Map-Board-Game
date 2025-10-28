/*
 * Name: Krishna Panicker
 * Student ID: 251442247
 * Assignment: Java game
 * Description: This file creates the board for which the game will be played. Methods in this class include
 * the making of the hashmap; string visualization of the board; determining whether a tile is computer, human, or empty;
 * and finally the ability to evaluate and determine the result of the game. The game can result in wins and draws.
 * 
 * 
 */
public class Board implements BoardADT{
    private int boardSize;
    private int emptyPositions;
    private int maxLevels;
    private char [][] theBoard;
    
    // Contrsutor intializing the instance variables of the class
    public Board(int board_size, int empty_positions, int max_levels){
        this.boardSize = board_size;
        this.emptyPositions = empty_positions;
        this.maxLevels = max_levels;
        theBoard = new char[boardSize][boardSize];
        // Creating the board to its according size
        for (int i = 0; i < boardSize; i++){
            for (int j = 0; j < boardSize; j++){
                theBoard[i][j] = 'E';
            }
        }
    }
    // Private helper method which returns a string representation of the board
    private String buildString(){
        StringBuilder s = new StringBuilder();
        // Iterate through the board and assign the accoding char for the type of tile
        for (int row = 0; row < this.boardSize; row++){
            for (int col = 0; col < this.boardSize; col++){
                if (this.isComputerTile(row, col)) s.append('R');
                else if (this.isHumanTile(row, col)) s.append('B');
                else s.append('E');
            }
        }
        // return the string
        return s.toString();
    }

    public HashDictionary makeDictionary(){
        // Dictionary size of a large prime number
        int dictSize = 9067;
        // Creare dictionary object
        HashDictionary dictionary = new HashDictionary(dictSize);
        return dictionary;
    }

    // Get score of the associated board layout 
    public int repeatedLayout(HashDictionary dict){
        String s = buildString();
        return dict.get(s);
    }

    // Store the score and layout object in a dictionary
    public void storeLayout(HashDictionary dict, int score){
        String s = buildString();
        Layout layout = new Layout(s, score);
        try{
            dict.put(layout);
        // Catch errors in a try-catch block
        } catch (DictionaryException ignored){
        }
    }

    // Method to save a tile to a specfic char
    public void saveTile(int row, int col, char symbol){
        theBoard[row][col] = symbol;
    }

    // Check if tile is empty
    public boolean positionIsEmpty(int row, int col){
        if (theBoard[row][col] == 'E') return true;
        else return false;
    }

    // Check if tile is a computer tile
    public boolean isComputerTile(int row, int col){
        if (theBoard[row][col] == 'R') return true;
        else return false;
    }

    // Chek if tile is a human tile
    public boolean isHumanTile(int row, int col){
        if(theBoard[row][col] == 'B') return true;
        return false;
    }

    // Determine the if the board has a winning pattern
    public boolean winner(char symbol){
        // Create flags for all the different types of ways to win the game
        boolean horizontalWin = false, verticalWin = false;
        boolean mainDiagnolWin = true, oppositeDiagonalWin = true;
        
        // First set of for-loops only checks for horizontal and vertical patterns
        for (int row = 0; row < this.boardSize; row++){
            horizontalWin = true;
            verticalWin = true;
            for (int col = 0; col < this.boardSize; col ++){
                if (this.theBoard[row][col] != symbol) horizontalWin = false;
                if (this.theBoard[col][row] != symbol) verticalWin = false;
            }
        }
        // Return true, if either of these si a winning pattern
        if (horizontalWin || verticalWin) return (horizontalWin || verticalWin);
        // Check for diagnol winning patterns
        for (int row = 0; row < this.boardSize; row++){
            for (int col = 0; col < this.boardSize; col ++){
                // Main diagnol: top-left to bottom-right diagnol checker
                if (row == col){
                    if (this.theBoard[row][col] != symbol) mainDiagnolWin = false;
                // Opposite diagnol: top-right to bottom-left diagnol checker
                } else if (row + col == this.boardSize -1){
                    if (this.theBoard[row][col] != symbol) oppositeDiagonalWin = false;
                }
            }
        }
        return (mainDiagnolWin || oppositeDiagonalWin);
    }

    // Checks for draws
    public boolean isDraw(char symbol, int empty_positions){
        // First check if there is a winner
        if (this.winner('R')) return false;
        if (this.winner('B')) return false;

        int emptyBoardPositions = 0;
        // Count the amount of empty positions in the board
        for (int row = 0; row < this.boardSize; row++){
            for (int col = 0; col < this.boardSize; col ++){
                if (this.positionIsEmpty(row, col)) emptyBoardPositions++;
            }
        }
        // Array that shows all possible directions to adjacent neighbours
        int[][] possibleDirections = {{-1,-1}, {-1,0}, {-1,1}, {0,-1}, {0,1}, {1,-1}, {1,0},{1,1}};
        if (empty_positions == 0){
            if (emptyBoardPositions == empty_positions) return true;
            return false;
        } else if (empty_positions > 0){
            // There is still empty space
            if (emptyBoardPositions != empty_positions) return false;
            else{
                for (int row = 0; row < this.boardSize; row++){
                    for (int col = 0; col < this.boardSize; col ++){
                        // Find empty positions on board
                        if (this.positionIsEmpty(row,col)){
                            // Account for all neighbour positions
                            for (int i = 0; i < possibleDirections.length; i++){
                                int vertical = col + possibleDirections[i][1];
                                int horizontal = row + possibleDirections[i][0];
                                // Check if in bounds of the board (edge cases)
                                if ((vertical >= 0 && vertical < this.boardSize) && (horizontal >= 0 && horizontal < this.boardSize)){
                                    // There remains space to move pieces
                                    if (this.theBoard[horizontal][vertical] == symbol) return false;
                                }
                            }
                        }


                    }
                } 
            }
            // No other moves are possible, draw.
            return true;
        } else {
            return false;
        }
    }

    // Evaluate the board position and return associated score.
    public int evaluate(char symbol, int empty_positions){
        if (this.winner('R')) return 3;
        if (this.winner('B')) return 0;
        if (this.isDraw(symbol, empty_positions)) return 2;
        else return 1;
    }

}
