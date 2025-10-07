/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

import java.util.Scanner;

/**
 *
 * @author Fivos Zachareas
 */


public class Player {
    private String name;
    private Refugee refugee;
      private MafiaBank mafiaBank;
    private NGOBank ngobank;
    private int money;
    
    public Player(String name, Board board) {
        this.name = name;
        this.refugee = new Refugee(name, 10000, board);
        this.refugee.moveTo(board.getStartSquare());
    }
   
     public Player(int initialMoney){
         this.money =initialMoney;
         
     }
             public int getmoney(){
                 return money;
             }
             
      public Player(String name, MafiaBank mafiaBank) {
        this.name = name;
        this.refugee = new Refugee(name, 0, mafiaBank); 
        this.mafiaBank = mafiaBank;
    }
     public Player(String name, NGOBank ngobank) {
        this.name = name;
        this.refugee = new Refugee(name, 10000, ngobank); 
        this.ngobank = ngobank;
    }
    public String getName() {
        return name;
    }

    public Square getCurrentSquare() {
        return refugee.getCurrentSquare();
    }
    
    public void takeTurn() {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Do you want to continue playing? (yes/no): ");
        String userInput = scanner.nextLine().toLowerCase();

        if (userInput.equals("no")) {
            System.out.println("Game paused by player.");
            System.exit(0); 
        }

        System.out.println("It's " + name + "'s turn.");
        RollDiceAction rollDiceAction = new RollDiceAction();
        rollDiceAction.act(refugee);
            
        Square currentSquare = refugee.getCurrentSquare();
        currentSquare.act(refugee);
    }
}



