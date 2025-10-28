/*
 * Name: Krishna Panicker
 * Student ID: 251442247
 * Assignment: Java game
 * Description: This file creates the Layout object and stores the attributes of the board information like the
 * string layout and the score.
 * 
 * 
 */


public class Layout {
    // Instance variables
    private String boardLayout;
    private int score;
    // Constructor to intialize layout object instance variables
    public Layout (String boardLayout, int score){
        this.boardLayout = boardLayout;
        this.score = score;
    }

    // Get method for the board layout
    public String getBoardLayout(){
        return this.boardLayout;
    }

    // Get method for the score of the layout
    public int getScore(){
        return this.score;
    }
}
