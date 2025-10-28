/*
 * Name: Krishna Panicker
 * Student ID: 251442247
 * Assignment: Java game
 * Description: This file creates the hashmap to store the board layout and data. This is implemented
 * using a chained linked list. Each array index is a pointer to a linked list. This file implements the
 * Dictionary ADT and uses methods like put(), get() and remove().
 * 
 * 
 */

// Import linked list library
import java.util.LinkedList;

public class HashDictionary implements DictionaryADT{
    
    // Instance variables
    private int size;
    private LinkedList<Layout>[] dictLayout;

    public HashDictionary(int size){
        // Initialize variables in constructor
        this.size = size;
        this.dictLayout = (LinkedList<Layout>[]) new LinkedList[size];
        // Create linked lists for each index of array
        for (int i = 0; i < size; i++){
            this.dictLayout[i] = new LinkedList<Layout>();
        }
    }

    // Private helper method which returns unique hashmap index
    private int findHashIndex(String layString){
        int index = 0;
        for (int i = 0; i < layString.length(); i++){
            index = 71 * index + layString.charAt(i);
            index = index % this.size;
        }
        return index;
    }

    // Inserts data items into the linked lists
    public int put(Layout data) throws DictionaryException{
        String dataString = data.getBoardLayout();
        int linkIndex = findHashIndex(dataString);
        LinkedList<Layout> chain = dictLayout[linkIndex];

        // Iterate through the chain and throw error if data item is equal to any in the linked list 
        for (Layout item : chain){
            if (dataString.equals(item.getBoardLayout())){
                throw new DictionaryException();       
            }
        }
        // Record collisions
        boolean boolCollision = chain.isEmpty();
        int numCollisions = (boolCollision) ? 0 : 1;
        // Add item to the linked list
        chain.add(data);
        return numCollisions;
    }
    
    // This method removes the specified item from the linked list
    public void remove(String boardLayout) throws DictionaryException{
        int linkIndex = findHashIndex(boardLayout);
        LinkedList<Layout> chain = dictLayout[linkIndex];
        // Create flag for finding the item
        boolean found = false;

        // Iterate through the linked list and remove the item
        for (int i = 0; i < chain.size(); i++){
            Layout item = chain.get(i);
            if (boardLayout.equals(item.getBoardLayout())){
                chain.remove(i);
                found = true;
                return;
            }
        }
        // If item was not found in the linked list, then throw error
        if (!found){
            throw new DictionaryException();
        }
    }
    
    // Returns score of specified item
    public int get(String boardLayout){
        int linkIndex = findHashIndex(boardLayout);
        LinkedList<Layout> chain = dictLayout[linkIndex];
        //Check if chain is empty
        if (chain.isEmpty()) return -1;
        // Return item score
        for (Layout item : chain){
            if (boardLayout.equals(item.getBoardLayout())){
                return item.getScore();
            }
        }
        // Item was not found
        return -1;
    }
}
