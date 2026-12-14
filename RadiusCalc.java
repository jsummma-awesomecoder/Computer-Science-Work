/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package radiuscalc;

/**
 *
 * @author jsumma2027
 */

import java.util.Scanner;


public class RadiusCalc {

    // Calculates measurements for different round objects
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("This program calculates round item measurements such as \n" +
                "1 - Area of a circle (pi r^2)\n" +
                "2 - Volume of a sphere (4/3 pi r^3)\n" +
                "3 - Volume of a cone (pi r^2 h/3)\n" +
                "4 - Volume of a column (pi r^2 h)");

        System.out.println("Type the number for which one you want to calculate");
        int i = s.nextInt();

        // Passes the Scanner into each method so they can use user input
        if (i == 1) {
            cCalc(s);
        } else if (i == 2) {
            sCalc(s);
        } else if (i == 3) {
            cCalc2(s);
        } else if (i == 4) {
            cCalc3(s);
        } else {
            System.out.println("Invalid selection.");
        }

        s.close();
    }

    public static void cCalc3(Scanner s) {
        System.out.println("Enter the radius, then the height of your column");

        int r = s.nextInt();
        int h = s.nextInt();

        // Fixed missing height variable and added correct output
        double result = Math.PI * Math.pow(r, 2) * h;
        System.out.println("Column volume: " + result);
    }

    public static void cCalc2(Scanner s) {
        System.out.println("Enter the radius, then the height of your cone");

        int r = s.nextInt();
        int h = s.nextInt();

        // Dividing by 3 gives the correct cone volume
        double result = (Math.PI * Math.pow(r, 2) * h) / 3;
        System.out.println("Cone volume: " + result);
    }

    public static void cCalc(Scanner s) {
        System.out.println("Enter the radius of your circle");

        int r = s.nextInt();

        double result = Math.PI * Math.pow(r, 2);
        System.out.println("Circle area: " + result);
    }

    public static void sCalc(Scanner s) {
        System.out.println("Enter the radius of your sphere");

        int r = s.nextInt();

        // Changed 4/3 to 4.0/3 so Java does decimal division
        double result = (4.0 / 3) * Math.PI * Math.pow(r, 3);
        System.out.println("Sphere volume: " + result);
    }
}
