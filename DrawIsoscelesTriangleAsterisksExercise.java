
package Lec5_Loop;

import java.util.Scanner;
public class DrawIsoscelesTriangleAsterisksExercise {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        System.out.print("- Nhap h: ");
        int h = kb.nextInt();
        
        for (int i = 1; i<=h; i++) {
            for (int j = 1; j<=h - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k<=(2 * i)-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
