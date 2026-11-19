/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package roulettegame;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author jsumma2027
 */
public class RouletteGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Defines a variable to store the users input

        Scanner input = new Scanner(System.in);

        Player player = new Player("Player", 1000);
        RouletteWheel wheel = new RouletteWheel();

        ArrayList<Integer> spinHistory = new ArrayList<>();

        System.out.println("WELCOME TO ROULETTE!");
        System.out.println("You start with $1,000.");
        System.out.println("Place a bet and win big!");
        System.out.println();

        boolean playing = true;

        while (playing && player.getBalance() > 0) {

            System.out.printf("%nYour balance: $%.2f%n",
                    player.getBalance());

            ArrayList<Bet> bets = new ArrayList<>();

            boolean placingBets = true;

            // Allow the player to place multiple bets
            while (placingBets && playing) {

                System.out.println("\nChoose your bet number:");
                System.out.println("1. Bet on a number (0-36) - Pays 35:1");
                System.out.println("2. Bet on Red or Black - Pays 1:1");
                System.out.println("3. Bet on Odd or Even - Pays 1:1");
                System.out.println("4. Spin the wheel");
                System.out.println("5. Quit Game");

                int choice = getInt(input, "Enter your choice: ");

                if (choice == 5) {
                    playing = false;
                    placingBets = false;
                }

                else if (choice == 4) {

                    if (bets.isEmpty()) {
                        System.out.println("You must place at least one bet!");
                    } else {
                        placingBets = false;
                    }
                }

                else if (choice < 1 || choice > 3) {
                    System.out.println("Invalid choice! Please select 1-5.");
                }

                else {

                    int guess = -1;
                    String prediction = "";

                    // Get the player's prediction before spinning
                    if (choice == 1) {

                        guess = getInt(input,
                                "Choose a number between 0 and 36: ");

                        if (guess < 0 || guess > 36) {
                            System.out.println("Invalid number! Try again.");
                            guess = -1;
                        }

                    } else if (choice == 2) {

                        System.out.print("Choose Red or Black: ");
                        prediction = input.next().toLowerCase();

                        if (!prediction.equals("red")
                                && !prediction.equals("black")) {
                            System.out.println("Invalid color choice! Try again.");
                            prediction = "";
                        }

                    } else if (choice == 3) {

                        System.out.print("Choose Odd or Even: ");
                        prediction = input.next().toLowerCase();

                        if (!prediction.equals("odd")
                                && !prediction.equals("even")) {
                            System.out.println("Invalid choice! Try again.");
                            prediction = "";
                        }
                    }

                    boolean validPrediction = true;

                    if (choice == 1 && guess == -1) {
                        validPrediction = false;
                    }

                    if ((choice == 2 || choice == 3) && prediction.equals("")) {
                        validPrediction = false;
                    }

                    if (validPrediction) {

                        double betAmount = getDouble(input,
                                "Enter your bet amount: $");

                        if (betAmount <= 0
                                || betAmount > player.getBalance()) {
                            System.out.println("Invalid bet! Check your balance.");
                        } else {

                            player.placeBet(betAmount);

                            // This creates and stores the new bet
                            Bet newBet = new Bet(
                                    choice, guess, prediction, betAmount);

                            bets.add(newBet);

                            System.out.printf("Bet placed! Amount: $%.2f%n",
                                    betAmount);

                            System.out.printf("Remaining balance: $%.2f%n",
                                    player.getBalance());

                            // Display all current bets
                            System.out.println("\nYour current bets:");

                            for (int i = 0; i < bets.size(); i++) {
                                System.out.println((i + 1) + ". " + bets.get(i));
                            }
                        }
                    }
                }
            }

            if (playing && !bets.isEmpty()) {

                // Spin the wheel after all bets are placed
                System.out.println("\nSpinning the wheel...");

                int winningNumber = wheel.spin();

                spinHistory.add(winningNumber);

                String color = wheel.getColor(winningNumber);

                System.out.println("\nThe winning number is: "
                        + winningNumber + " (" + color + ")");

                double totalWinnings = 0;

                // Check every bet
                System.out.println("\nBET RESULTS");

                for (int i = 0; i < bets.size(); i++) {

                    Bet currentBet = bets.get(i);

                    boolean won = false;
                    double winnings = 0;

                    if (currentBet.getChoice() == 1) {

                        if (currentBet.getGuess() == winningNumber) {
                            won = true;
                            winnings = currentBet.getAmount() * 36;
                        }

                    } else if (currentBet.getChoice() == 2) {

                        if (currentBet.getPrediction().equals(color)) {
                            won = true;
                            winnings = currentBet.getAmount() * 2;
                        }

                    } else if (currentBet.getChoice() == 3) {

                        if (winningNumber != 0
                                && ((winningNumber % 2 == 0
                                && currentBet.getPrediction().equals("even"))
                                || (winningNumber % 2 != 0
                                && currentBet.getPrediction().equals("odd")))) {

                            won = true;
                            winnings = currentBet.getAmount() * 2;
                        }
                    }

                    if (won) {

                        totalWinnings += winnings;

                        System.out.printf("Bet %d: WON! You won $%.2f%n",
                                i + 1, winnings);

                    } else {

                        System.out.printf("Bet %d: LOST! You lost $%.2f%n",
                                i + 1, currentBet.getAmount());
                    }
                }

                // Add all winnings to the player's balance (They start with $1,000)
                player.addWinnings(totalWinnings);

                System.out.printf("%nTotal winnings: $%.2f%n",
                        totalWinnings);

                System.out.printf("Current balance: $%.2f%n",
                        player.getBalance());

                System.out.println("\nSpin History: " + spinHistory);
            }
        }

        System.out.println("\nGAME OVER");

        System.out.printf("Final balance: $%.2f%n",
                player.getBalance());

        System.out.println("Thanks for playing Roulette!");

        input.close();
    }

    // Validates integer input
    public static int getInt(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {
                return input.nextInt();

            } else {
                System.out.println("Please enter a valid whole number!");
                input.next();
            }
        }
    }

    // Validates decimal input
    public static double getDouble(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextDouble()) {
                return input.nextDouble();

            } else {
                System.out.println("Please enter a valid amount!");
                input.next();
            }
        }
    }
}

// This is the Bet Class

class Bet {

    private int choice;
    private int guess;
    private String prediction;
    private double amount;

    public Bet(int choice, int guess, String prediction, double amount) {

        this.choice = choice;
        this.guess = guess;
        this.prediction = prediction;
        this.amount = amount;
    }

    public int getChoice() {
        return choice;
    }

    public void setChoice(int choice) {
        this.choice = choice;
    }

    public int getGuess() {
        return guess;
    }

    public void setGuess(int guess) {
        this.guess = guess;
    }

    public String getPrediction() {
        return prediction;
    }

    public void setPrediction(String prediction) {
        this.prediction = prediction;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {

        String betType = "";

        if (choice == 1) {
            betType = "Number: " + guess;

        } else if (choice == 2) {
            betType = "Color: " + prediction;

        } else if (choice == 3) {
            betType = "Odd/Even: " + prediction;
        }

        return betType + " - $" + String.format("%.2f", amount);
    }
}

// This is the Player Class

class Player {

    private String name;
    private double balance;

    public Player(String name, double startingBalance) {
        this.name = name;
        this.balance = startingBalance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void placeBet(double amount) {
        balance -= amount;
    }

    public void addWinnings(double amount) {
        balance += amount;
    }
}

// This is the Roulette Wheel Class

class RouletteWheel {

    private Random random = new Random();

    public int spin() {
        return random.nextInt(37);
    }

    public String getColor(int number) {

        if (number == 0) {
            return "green";
        }

        ArrayList<Integer> redNumbers = new ArrayList<>();

        redNumbers.add(1);
        redNumbers.add(3);
        redNumbers.add(5);
        redNumbers.add(7);
        redNumbers.add(9);
        redNumbers.add(12);
        redNumbers.add(14);
        redNumbers.add(16);
        redNumbers.add(18);
        redNumbers.add(19);
        redNumbers.add(21);
        redNumbers.add(23);
        redNumbers.add(25);
        redNumbers.add(27);
        redNumbers.add(30);
        redNumbers.add(32);
        redNumbers.add(34);
        redNumbers.add(36);

        for (int red : redNumbers) {

            if (number == red) {
                return "red";
            }
        }

        return "black";
    }
}
