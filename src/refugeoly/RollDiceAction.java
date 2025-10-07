/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


/**
 *
 * @author Fivos Zachareas
 */

public class RollDiceAction extends Action {
    private int diceResult;
    private int previousDiceResult;
     private MafiaBank mafiaBank;
    private NGOBank ngobank;
    public RollDiceAction() {
        this.previousDiceResult = 0;
    }

    @Override
    public void act(Refugee refugee) {
       
        this.previousDiceResult = this.diceResult;
        this.diceResult = rollDice();
        System.out.println(refugee.getName() + " rolled a " + this.diceResult);
        
      
        Square newSquare = refugee.getCurrentSquare().getNextSquare(this.diceResult);
        refugee.moveTo(newSquare);

       
        logDiceResult(this.diceResult, refugee.getName());
        
         
                
    }

    private int rollDice() {
       
        return (int) (Math.random() * 6) + 1;
    }

    private void logDiceResult(int result, String playerName) {
        String filename = "dice_results.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(result + ": " + playerName + "\n");
        } catch (IOException e) {
        }
    }

    public int getPreviousDiceResult() {
        return previousDiceResult;
    }

    public int getDiceResult() {
        return diceResult;
    }
}



