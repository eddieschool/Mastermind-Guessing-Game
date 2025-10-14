import java.util.Scanner;

/**
 * The Round class is representative of a round within the game of Mastermind
 * In each round, the player will try to guess a random 5-digit number
 * The player can make many guesses unti they either guess the right number 
 * or quit. 
 * 
 * @Eddie 
 * @D-Level 
 */
public class Round
{
    // instance variables
    private int secret; 
    private int numGuesses; 
    private boolean win; 
    private boolean quit; 
    private Scanner scan; 

    /**
     * Constructor for Round class 
     * Initializes a new round with a random (secret) number & scanner 
     */
    public Round(Scanner s)
    {
        // initialise instance variables
        secret = 12345; 
        numGuesses = 0; 
        win = false; 
        quit = false; 
        scan = s; 
    }

    /**
     * Getter method for the secret number for a round 
     */
    public int getSecret() 
    {
        return secret; 
    }
    
    /**
     * Getter method for the number of guesses 
     */
    public int getNumGuesses()
    {
        return numGuesses; 
    }
    
    /**
     * Getter method for player won the round (boolean)
     */
    
    public boolean getWin() 
    {
        return win; 
    }
    
    /**
     * Getter method for if the player quits 
     */
    
    public boolean getQuit()
    {
        return quit; 
    }
    
    /**
     * Getter method for the scanner object that we will use in each round
     */
    
    public Scanner getScan()
    {
        return scan; 
    }
    
    /**
     * Private method to ask the user to make their guess or to enter
     * -1 to quit the game. 
     */
    
    private int askForGuess()
    {
        System.out.print("Guess a number or enter -1 to quit: "); 
        int guess = scan.nextInt(); 
        scan.nextLine(); 
        
        if (guess == -1) 
        {
            quit = true; 
        }
        else 
        {
            numGuesses = numGuesses + 1; 
        }
        
        return guess; 
    }
    
    /**
     * Method to check if the player's guess is a match to the secret num
     * Updates status if the guess is correct :O 
     */
    
    private void checkWin(int g) {
        if (g == secret) {
            win = true; 
        }
    }
    
    /**
     * This is the method to play a round of the game. It will continue
     * until the player enters the correct number or -1 to quit. 
     */
    public void play()
    {
        while(!win && !quit) //have to use && because BOTH are false by start
        {
            int guess = askForGuess();
            System.out.println("You guessed: " + guess); 
            checkWin(guess); //checks for win 
        }
        
        if (win) {
            System.out.println("You won the round!"); 
        }
        else {
            System.out.println("You quit the round"); 
        }
        System.out.println("Number of guesses: " + numGuesses);
    }
}
