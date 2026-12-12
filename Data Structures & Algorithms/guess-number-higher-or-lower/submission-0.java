/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int l = 1;
        int h = n;
        while (l <= h){
            int guessNo = l + (h - l)/2;
            if(guess(guessNo) == 0){
                // we guessed correct number;
                return guessNo;
            }
            else if(guess(guessNo) == -1){
                // guessed the higher number
                h = guessNo - 1;
            }
            else{
                // we guessed lower number
                l = guessNo + 1;
            }
        }
        return -1;
    }
}