/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Fivos Zachareas
 */
public class Board {
  private ArrayList<Square> squares;

    public Board() {
        this.squares = new ArrayList<>();
    }
    
    public void addSquare(Square square) {
        squares.add(square);
    }

    public Square getSquare(int number) {
    for (Square square : squares) {
        if (square.getNumber() == number) {
            return square;
        }
    }
    return null; 
}

    public Square getStartSquare() {
      
        if (!squares.isEmpty()) {
            return squares.get(0);
        } else {
            return null;  
        }
    }

     
    public void readSquaresFromFile(String filename) {
    try (Scanner scanner = new Scanner(new File(filename))) {
        int number = 0;
        String text = "";
        String description = "";

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            // Check if the line contains a number
            if (line.matches("\\d+")) {
                number = Integer.parseInt(line);
                text = "";
                description = "";
            } else if (!line.isEmpty()) {
                // Concatenate the lines of the description
                if (text.isEmpty()) {
                    text = line;
                } else {
                    text += ". " + line;
                }
            } else {
                // Add the square to the list when an empty line is reached
                Square square = new Square(number, text, description, this);
                addSquare(square);
            }
        }

        // Add the last square
        Square square = new Square(number, text, description, this);
        addSquare(square);
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    }
}
    
}

