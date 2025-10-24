
/**
 * The Guess class will provide some utility functions for checking the users guesses. 
 * It checks if guesses and looks at how many digits are correct.
 *
 * @Eddie
 * @B-Level
 */

public class Guess 
{
    /**
     * Check if a guess is valid (5 digits or -1) 
     * Prints a message if the guess is not valid 
     */
    
    public static boolean checkGuess(int g) 
    {
        //check if g is -1 to quit first
        if (g == -1)
        {
            return true; 
        }
        if (g < 10000 || g > 99999) //check if g is 5 digits 
        {
            System.out.println("Error - guess must be 5 digits");
            return false; 
        }
        if (!hasUniqueDigits(g))
        {
            System.out.println("Error - guess must have unique digits");
            return false; 
        }
        return true; 
    }
    
    /**
     * Checks if the number has unique digits (no repitition) 
     */
    public static boolean hasUniqueDigits(int num) 
    {
        String numStr = Integer.toString(num); //conver to string 
        
        //check each digit 
        for(int i = 0; i < numStr.length(); i++)
        {
            String currentDigit = numStr.substring(i, i + 1); 
            
            //check if digit appears anywhere else in the number 
            for (int j = i + 1; j < numStr.length(); j++)
            {
                String compareDigit = numStr.substring(j, j + 1); 
                
                if (currentDigit.equals(compareDigit))
                {
                    return false; //this means a duplicate was found 
                }
            }
        }
        return true; 
    }
    /**
     * Counts the nmber of digits that are correct within the guess 
     */
    public static int countApples(int guess, int secret)
    {
        int apples = 0; 
        
        String guessStr = Integer.toString(guess);
        String secretStr = Integer.toString(secret); 
        
        //compare the positons 
        for (int i = 0; i < 5; i++)
        {
            String guessDigit = guessStr.substring(i, i + 1 ); 
            String secretDigit = secretStr.substring(i, i + 1); 
            
            if (guessDigit.equals(secretDigit))
            {
                apples = apples + 1; 
            }
        }
        return apples; 
    }
    
    /**
     * Counts the number of correct numbers in the wrong place (oranges) 
     */
    public static int countOranges(int guess, int secret)
    {
        int oranges = 0; 
        
        //same as apples we will convert to strings 
        String guessStr = Integer.toString(guess);
        String secretStr = Integer.toString(secret); 
        
        //for each digit in guess 
        for (int i = 0; i < 5; i++)
        {
            String guessDigit = guessStr.substring(i, i + 1); 
            String secretDigit = secretStr.substring(i, i + 1); 
            
            if( !guessDigit.equals(secretDigit))
            {
                //check if this guess appears in the secret
                if(secretStr.contains(guessDigit))
                {
                    oranges = oranges + 1; 
                }
            }
        }
        return oranges; 
    }
}