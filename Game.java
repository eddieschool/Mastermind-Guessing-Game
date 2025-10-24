import java.util.Scanner; 
/**
 * The Game class will manage the overall game using the methods/functions
 * defined in the Round class. This class will create and run rounds of the 
 * game. 
 *
 * @Eddie 
 * @A-Level 
 */
public class Game
{
    //class instance variables 
    private Scanner scan; //scanner 
    private int numGuesses; // guesses within the won rounds 
    private int numRoundsWon; //number of rounds won 
    private boolean quitGame; //checking if the player quits or not 

    /**
     * Constructor for the Game class
     * Creates a new Scanner for reading from System.in 
     */
    public Game()
    {
        scan = new Scanner(System.in); //system.in being for user input**
        numGuesses = 0; 
        numRoundsWon = 0;
        quitGame = false; 
    }

    /**
     * Constructor for the Game class with a scanner provided 
     */
    public Game(Scanner s) 
    {
        scan = s; 
        numGuesses = 0;
        numRoundsWon = 0; 
        quitGame = false; 
    }
    
    /**
     * Getter for the quitGame boolean 
     */
    public boolean getQuitGame()
    {
        return quitGame;
    }
    
    /**
     * Getter method for the number of guesses 
     */
    
    public int getNumGuesses()
    {
        return numGuesses;
    }
    
    /**
     * Getter method for the number of rounds won 
     */
    public int getNumRoundsWon()
    {
        return numRoundsWon;
    }
    
    
    
    /**
     * Getter method for the Scanner object used by the game 
     */
    public Scanner getScan()
    {
        return scan; 
    }
    
    /**
     * Private method to ask if player wants to play the game again 
     */
    private void playAgain()
    {
        System.out.print("Do you want to continue playing? Enter y or n: ");
        String response = scan.nextLine();
        
        if(response.equals("n"))
        {
            quitGame = true; 
        }
    }
    
    /**
     * abc
     */
    private double getAverage()
    {
        double avg = 0.0;
        
        if(numRoundsWon > 0)
        {
            avg = (double) numGuesses / numRoundsWon;
        }
        return avg; 
    }
    
    /**
     * Plays the game by making a new round and starting the "gameplay"
     * (user inputting)
     */
    
    public void play()
    {
        //Loops the game until player quits 
        while (!quitGame)
        {
            //Create and play new round (same as before):
            Round round = new Round(scan); 
            round.play();
            
            if(round.getWin())
            {
                numGuesses = numGuesses + round.getNumGuesses();
                numRoundsWon = numRoundsWon + 1; 
            }
            playAgain(); //prompts player to play again 
        }
        //Display summary 
        System.out.println("You quit the game"); 
        System.out.println("Number of rounds won: " + numRoundsWon + " Average # of guesses: " + getAverage());
        
    }
}
