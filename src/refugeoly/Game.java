/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Fivos Zachareas
 */
public class Game implements Serializable {
     private Board board;
    private ArrayList<Player> players;
    private Scanner scanner;
    private int numberOfPlayers;
    
    public Game(int numberOfPlayers) {
        this.board = new Board(); 
        this.players = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.numberOfPlayers = numberOfPlayers;

        initializeBoard();
        setupPlayers();
    }


    
    public void initializeBoard() {
        // Assuming you have a method to read squares from a file, call it here.
        board.readSquaresFromFile("refugeoly-squares-win.txt");

  
    }
    
    
    
      public void setupPlayers() {
        for (int i = 0; i <numberOfPlayers; i++) {
            System.out.print("Enter name for player " +(i+1) + ": ");
            String playerName = scanner.nextLine();
            Player player = new Player(playerName, board);
            players.add(player);
            
        }
         
    }

    public void startRound() {
        while (!isGameOver()) {
            for (Player player : players) {
                player.takeTurn();
            }
        }
        System.out.println("Game Over!");
    }

    private boolean isGameOver() {
    // Implement the check for the winning condition based on your rules
    for (Player player : players) {
        Square currentSquare = player.getCurrentSquare();
        if (currentSquare.getNumber() == 36 || currentSquare.getNumber() == 39) {
            String filename = "dice_results.txt";
        File file = new File(filename);

        try {
            if (file.exists()) {
                // Delete the file
                file.delete();
                System.out.println("Log file cleaned.");
            } else {
                System.out.println("Log file does not exist.");
            }
        } catch (SecurityException e) {
            e.printStackTrace();
        }
            System.exit(0); 
        }
    }
    return false;
}



    public static Game loadGame(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            Game loadedGame = (Game) ois.readObject();
            System.out.println("Game loaded successfully.");
            return loadedGame;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
   
}
