
package Lec5_Loop;

import java.util.*;
public class RollDoublesExercise {
    public static void main(String[] args) {
        Random rand = new Random();
        int tries = 0;
        int roll1 = 0;
        int roll2 = 0;
        do{
            roll1 = rand.nextInt(6) + 1;
            roll2 = rand.nextInt(6) + 1;
            System.out.println(roll1 + " + " + roll2);
            tries++;
        }while(roll1!=roll2);
        System.out.println("-> You rolled double after " + tries + " tries!");
    }
}
