/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package refugeoly;

import java.util.Scanner;

/**
 *
 * @author Fivos Zachareas
 */
public class Refugeoly {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      Scanner scanner = new Scanner(System.in);
    
        int numberOfPlayers = 0;
        while (numberOfPlayers < 1 || numberOfPlayers > 4) {
            System.out.print("Enter the number of players (1-4): ");
            try {
                numberOfPlayers = Integer.parseInt(scanner.nextLine());
                if (numberOfPlayers < 1 || numberOfPlayers > 4) {
                    System.out.println("Please enter a number between 1 and 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        startGame(numberOfPlayers);

        scanner.close();
    }

    public static void startGame(int numberOfPlayers) {
        Game game = new Game(numberOfPlayers);

        game.initializeBoard();
        game.setupPlayers();
        game.startRound();
    }
}