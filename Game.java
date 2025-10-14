import java.util.Scanner; 
/**
 * The Game class will manage the overall game using the methods/functions
 * defined in the Round class. This class will create and run rounds of the 
 * game. 
 *
 * @Eddie 
 * @D-Level 
 */
public class Game
{
    private Scanner scan; 

    /**
     * Constructor for the Game class
     * Creates a new Scanner for reading from System.in 
     */
    public Game()
    {
        scan = new Scanner(System.in); //system.in being for user input**
    }

    /**
     * Constructor for the Game class with a scanner provided 
     */
    public Game(Scanner s) 
    {
        scan = s; 
    }
    
    /**
     * Getter method for the Scanner object used by the game 
     */
    public Scanner getScan()
    {
        return scan; 
    }
    
    /**
     * Plays the game by making a new round and starting the "gameplay"
     * (user inputting)
     */
    
    public void play()
    {
        Round round = new Round(scan); 
        round.play();
    }
}
