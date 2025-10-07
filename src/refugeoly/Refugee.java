/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

/**
 *
 * @author Fivos Zachareas
 */
public class Refugee implements MoneyGiver, MoneyReceiver {
    private String name;
    private int money;
    private Board board;
    private Square currentSquare;
    private int expenses;
    private MafiaBank mafiaBank;
    private NGOBank ngobank;
    private boolean canMove = true;
    private boolean extralife=true;
    private boolean outOfGame = false;  
    private Refugee refugee;
    
    
    public Refugee(String name) {
        this.name = name;
        this.board = null; 
        this.currentSquare = null; 
        this.expenses = 0;
    }

    public Refugee(String name, int initialMoney, Board board) {
        this.name = name;
        this.money = initialMoney;
        this.board = board;
        this.currentSquare = (board != null) ? board.getStartSquare() : null;
        this.expenses = 0;
        
    }
    
   public Refugee(String name, int initialMoney, MafiaBank mafiaBank) {
    this.name = name;
    this.money = initialMoney;
    this.mafiaBank = mafiaBank;
        }

     
     public Refugee(String name, int initialMoney, NGOBank ngobank) {
        this.name = name;
        this.money = initialMoney;
      
        this.ngobank= ngobank;
    }
     public MafiaBank getMafiaBank() {
        return mafiaBank;
        }
     
      public NGOBank getNGOBank() {
        return ngobank;
        }
      
      
    @Override
    public String getName() {
        return name;
    }

    @Override
    public void receiveMoney(int amount) {
        money += amount;
    }

    @Override
    public void giveMoney(int amount, MoneyReceiver receiver) throws NoMoneyException {
        if (money < amount) {
            throw new NoMoneyException("Not enough money to give.");
        }
        this.money -= amount;
        

        receiver.receiveMoney(amount);
        expenses += amount;
    }
    
    @Override
     public int getMoney() {
        return money;
    }
     
     
     
      public int getExpenses(int amount) throws NoMoneyException {
        if (money >= amount) {
            money -= amount;
            expenses += amount;
            return amount;
        } else {
            throw new NoMoneyException("Not enough money to cover expenses.");
        }
    }

     
     
    public void moveTo(Square destinationSquare) {
        currentSquare = destinationSquare;
     }
    
   public void isGameOver() {
      System.exit(0); 
    }   
   
   
    public Square getCurrentSquare() {
        return currentSquare;
        
    }

    public void addExtraLife() {
        extralife=true;
    System.out.println(this.getName() + " gained an extra life!");
    }
    
     public void skipTurn() {
        if (canMove) {
            System.out.println(this.getName() + " stays in a location for a turn to get GPS coordinates.");
            canMove = false; 
        } else {
            System.out.println(this.getName() + " already skipped the turn and remains in the same location.");
        }
    }
     
     public void resumeTurn() {
        canMove = true;
        System.out.println(this.getName() + " resumes the journey.");
    }
     
   


     
    public void checkAndRemoveIfNoExtraLife() {
        if (!extralife) {
            System.out.println(this.getName() + " died and is out of the game.");
            setOutOfGame(true);
           
        }
    }
    
    public void setOutOfGame(boolean value) {
        outOfGame = value;
    }
    
}

