/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Fivos Zachareas
 */
public class Square {
    private int number;
    private String text;
    private String description;
    private Board board;
    private ArrayList<Action> actions;
    private MafiaBank mafiaBank ;
    private NGOBank ngobank;
       
    public Square(int number, String text, String description, Board board) {
        this.number = number;
        this.text = text;
        this.description = description;
        this.board = board;
        this.actions = new ArrayList<>();
        
    }
    
      public Square( MafiaBank mafiaBank , NGOBank ngobank) {
        this.mafiaBank= mafiaBank;
        this.ngobank =ngobank;
    }
    public int getNumber() {
        return number;
    }
    
     public String getDescription() {
        return description;
    }
    public void addAction(Action action) {
        actions.add(action);
    }

    public void act(Refugee refugee) {
        System.out.println("Landed on Square " + getNumber() + ": " + getText());
        System.out.println(""+ (refugee.getMoney()) +"$");
          
        System.out.println("Actions:");
        
        Square currentSquare = board.getSquare(refugee.getCurrentSquare().getNumber());

        for (Action action : currentSquare.actions) {
            System.out.println("- " + action); 
        }
  
    switch (getNumber()) {
         case 1:
        // Food for the journey. Pay $100.
              
            PayMoneyAction payMoneyAction1 = new PayMoneyAction(100,refugee.getMafiaBank() );
            payMoneyAction1.act(refugee);
            
            System.out.println(refugee.getName() + " purchased food for the journey.");
        
        break;

    case 2:
        // Car. You get a free lift. Roll dice.
    RollDiceAction rollDiceAction1 = new RollDiceAction();
    rollDiceAction1.act(refugee);

    int diceResultCar = rollDiceAction1.getDiceResult();
    System.out.println(refugee.getName() + " got a free lift by rolling a " + diceResultCar);

   
    Square newSquareCar = refugee.getCurrentSquare().getNextSquare(diceResultCar);
    refugee.moveTo(newSquareCar);
    

    case 3:
        // CommunicationGearAction
   
            PayMoneyAction payMoneyAction2 = new PayMoneyAction(300, refugee.getMafiaBank());
            payMoneyAction2.act(refugee);
            System.out.println(refugee.getName() + " acquired a mobile phone and a sim card.");
       
        break;
        case 4:
    // Army Control. You go back to war box (0).
    System.out.println(refugee.getName() + " encountered Army Control and is sent back to the war box.");
    refugee.moveTo(board.getSquare(0)); 
    break;

case 5:
    // Border 1. Go back to war box (0).
    System.out.println(refugee.getName() + " reached a country border and is sent back to the war box.");
    refugee.moveTo(board.getSquare(0)); 
    break;

case 6:
    // Mafia. Pay $1000.

        PayMoneyAction payMoneyAction3 = new PayMoneyAction(1000, refugee.getMafiaBank());
        payMoneyAction3.act(refugee);
        System.out.println(refugee.getName() + " paid the Mafia $1000.");
 
    break;
        case 7:
    // Life Vest. You have an extra life if you land in the sea (Box 10).
    System.out.println(refugee.getName() + " bought a life vest and gained an extra life if landing in the sea.");
    refugee.addExtraLife();
    break;

case 8:
    // GPS Location. Stay for a turn.
    System.out.println(refugee.getName() + " stays in a location for a turn to get GPS coordinates.");
    refugee.skipTurn();
    refugee.resumeTurn();
    break;
    
case 9:
    // Boat. Pay $3000 to the Mafia Bank. Roll dice.
     
        PayMoneyAction payMoneyAction4 = new PayMoneyAction(3000, refugee.getMafiaBank());
        payMoneyAction4.act(refugee);

       
         RollDiceAction rollDiceAction2 = new RollDiceAction();
        rollDiceAction2.act(refugee);
      

    int diceResult = rollDiceAction2.getDiceResult();
        System.out.println(refugee.getName() + " paid $3000 and rolled a " + diceResult + " for the boat journey.");
    
        Square newSquareBoat = refugee.getCurrentSquare().getNextSquare( diceResult);
        refugee.moveTo(newSquareBoat);
      
    break;
   case 10:
    // Dead at Sea. You are dead and out of the game.
    refugee.checkAndRemoveIfNoExtraLife();
    break;
    case 11:
    // You get sick. Stay one turn.
    System.out.println(refugee.getName() + " got sick and stays for one turn.");
    refugee.skipTurn();
    break;

    case 12:
        // You reach an EU coast. Roll dice.
         RollDiceAction rollDiceAction3 = new RollDiceAction();
         rollDiceAction3.act(refugee);
       int diceResultEU =rollDiceAction3.getDiceResult();
        System.out.println(refugee.getName() + " reached an EU coast and rolled a " + diceResultEU + ".");

        Square newSquareEU = refugee.getCurrentSquare().getNextSquare(diceResultEU);
        refugee.moveTo(newSquareEU);

        break;

    case 13:
        // Tent and sleeping bag. Pay $200 to the Mafia Bank.
            PayMoneyAction payMoneyAction5 = new PayMoneyAction(200, refugee.getMafiaBank());
            payMoneyAction5.act(refugee);
            System.out.println(refugee.getName() + " paid $200 for a tent and a sleeping bag.");
      
        break;

    

    case 14:
        // Border Police. Stay one turn.
        System.out.println(refugee.getName() + " encountered Border Police and stays for one turn.");
        refugee.skipTurn();
        break;

    case 15:
        // Border Control 2. Back to Border Control 1.
        System.out.println(refugee.getName() + " encountered Border Control and is sent back to the previous border.");
        Square borderControl1 = board.getSquare(15); 
        refugee.moveTo(borderControl1);
        break;

    case 16:
        // Refugee Camp. Pay $500 to the Mafia bank to leave and roll dice.
     
            PayMoneyAction payMoneyAction6 = new PayMoneyAction(500, refugee.getMafiaBank());
            payMoneyAction6.act(refugee);
             RollDiceAction rollDiceAction4 = new RollDiceAction();
         rollDiceAction4.act(refugee);
        int diceResultCamp  =rollDiceAction4.getDiceResult();
    
            System.out.println(refugee.getName() + " paid $500 to the Mafia to leave the camp and rolled a " + diceResultCamp + ".");
        
            Square newSquareCamp = refugee.getCurrentSquare().getNextSquare(diceResultCamp);
            refugee.moveTo(newSquareCamp);
          ;
       
        break;

    case 17:
        // Train. Roll dice.
         RollDiceAction rollDiceAction5 = new RollDiceAction();
         rollDiceAction5.act(refugee);
        int diceResultTrain =rollDiceAction5.getDiceResult();
    
        System.out.println(refugee.getName() + " took a train and rolled a " + diceResultTrain + ".");
     
        Square newSquareTrain = refugee.getCurrentSquare().getNextSquare(diceResultTrain);
        refugee.moveTo(newSquareTrain);

        break;

    case 18:
        // Red Cross Shelter. Jump to river crossing box (22).
        System.out.println(refugee.getName() + " found a Red Cross Shelter and jumped to the river crossing.");
        Square riverCrossing = board.getSquare(22); 
        refugee.moveTo(riverCrossing);
        break;

   
    case 19:
        // Guard Dogs. Stay one turn.
        System.out.println(refugee.getName() + " encountered Guard Dogs and stays for one turn.");
        refugee.skipTurn();
        break;

    case 20:
        // NGO Support. You receive $1000 from NGO Bank.
        try {
        ReceiveMoneyAction receiveMoneyAction = new ReceiveMoneyAction(500, refugee.getName());
        receiveMoneyAction.act(refugee);

        receiveMoneyAction.act(refugee);

            System.out.println(refugee.getName() + " received $1000 from NGO Support.");
        } catch (Exception e) {
            System.out.println("Error in receiving money from NGO Support: " + e.getMessage());
        }
        break;

    case 21:
        // Theft. You lose $1500. Place this money in the Players Expenses box.
        try {
             int expensesCovered = refugee.getExpenses(1500);
            System.out.println(refugee.getName() + " lost $1500 due to theft.");
        } catch (NoMoneyException e) {
            System.out.println(refugee.getName() + " doesn't have enough money to lose.");
        }
        break;

    case 22:
        // River Crossing. Roll dice and go backwards by the number on the dice.
         RollDiceAction rollDiceAction6 = new RollDiceAction();
         rollDiceAction6.act(refugee);
        int diceResultRiver  =rollDiceAction6.getDiceResult();
     
        System.out.println(refugee.getName() + " attempted a river crossing, rolled a " + diceResultRiver + " and moved backward.");
       
        Square newSquareRiver = board.getSquare(rollDiceAction6.getPreviousDiceResult());
        refugee.moveTo(newSquareRiver); 
        break;

    case 23:
        // NGO Lift. Jump to family reunion box (29).
        System.out.println(refugee.getName() + " got an NGO lift and jumped to the family reunion.");
        Square familyReunion = board.getSquare(29); 
        refugee.moveTo(familyReunion);
        break;

    case 24:
        // Border Police. Stay one turn.
        System.out.println(refugee.getName() + " encountered Border Police and stays for one turn.");
        refugee.skipTurn();
        break;


    case 25:
        // Border Control 3. Back to border 2 (box 15).
        System.out.println(refugee.getName() + " encountered Border Control and is sent back to the previous border.");
         Square borderControl3 = board.getSquare(15);
        refugee.moveTo(borderControl3); 
        break;

    case 26:
        // Asylum Paperwork. Pay $1000 to Mafia Bank. Option A: Pay $1500 to Mafia Bank and roll dice. Option B: Don’t pay and stay 2 turns.
        Scanner input = new Scanner(System.in);
        System.out.println(refugee.getName() + " encountered Asylum Paperwork.");
       
        System.out.println("Options: A) Pay $1000, B) Pay $1500 and roll dice, C) Don't pay and stay 2 turns");
       
        String option = input.nextLine();
        switch (option) {
            case "A":
              
                    PayMoneyAction payMoneyAction = new PayMoneyAction(1000, refugee.getMafiaBank());
                    payMoneyAction.act(refugee);
                    System.out.println(refugee.getName() + " paid $1000 for Asylum Paperwork to the Mafia.");
                
                break;
            case "B":
                    PayMoneyAction payMoneyAction7 = new PayMoneyAction(1500, refugee.getMafiaBank());
                     payMoneyAction7.act(refugee);
                      RollDiceAction rollDiceAction7 = new RollDiceAction();
                    rollDiceAction7.act(refugee);
                    int diceResultAsylum  =rollDiceAction7.getDiceResult();
                 
                    System.out.println(refugee.getName() + " paid $1500, rolled a " + diceResultAsylum + " for Asylum Paperwork.");
                  
                    Square newSquareAsylum = refugee.getCurrentSquare().getNextSquare(diceResultAsylum);
                    refugee.moveTo(newSquareAsylum);
                  
                
                break;
            case "C":
                 System.out.println(refugee.getName() + " chose not to pay and stays for 2 turns.");
                break;
            default:
                System.out.println("Invalid option. Staying for 2 turns.");
                break;
        }
        break;

        case 27:
            // Storm. Stay one turn.
            System.out.println(refugee.getName() + " encountered a storm and stays for one turn.");
            refugee.skipTurn();
            break;

        case 28:
            // UNHCR Aid. Roll dice.
             RollDiceAction rollDiceAction8 = new RollDiceAction();
                    rollDiceAction8.act(refugee);
                     int diceResultUNHCR  =rollDiceAction8.getDiceResult();
            System.out.println(refugee.getName() + " received UNHCR Aid and rolled a " + diceResultUNHCR + ".");
            
            Square newSquareUNHCR = refugee.getCurrentSquare().getNextSquare(diceResultUNHCR);
            refugee.moveTo(newSquareUNHCR);
            break;

        case 29:
            // Family Reunion. Jump to bus box (31).
            System.out.println(refugee.getName() + " reunited with family and jumped to the bus.");
            Square busSquare = board.getSquare(31); 
            refugee.moveTo(busSquare);
            break;

        case 30:
            // Right Wing Militia. Back to Border Police box (24).
            System.out.println(refugee.getName() + " encountered Right Wing Militia and is sent back to Border Police.");
            Square borderControl11 = board.getSquare(24); 
            refugee.moveTo(borderControl11); 
            break;

        case 31:
        System.out.println(refugee.getName() + " encounters Mafia Bus. Pay 800$ to Mafia Bank. Roll dice.");
     
            PayMoneyAction payMoneyActionMafiaBus = new PayMoneyAction(800, refugee.getMafiaBank());
            payMoneyActionMafiaBus.act(refugee);
            
                RollDiceAction rollDiceAction9 = new RollDiceAction();
                    rollDiceAction9.act(refugee);
                    int diceResultMafiaBus =rollDiceAction9.getDiceResult();
            Square newSquareMafiaBus = refugee.getCurrentSquare().getNextSquare(diceResultMafiaBus);
            refugee.moveTo(newSquareMafiaBus);
         
      
        break;

        case 32:
            // Government Detention Camp. Stay one turn.
            System.out.println(refugee.getName() + " is in a Government Detention Camp and stays for one turn.");
            refugee.skipTurn();
            break;

        case 33:
            // Asylum Seeker Application rejected. Back to Train box (17) and roll dice.
            System.out.println(refugee.getName() + "'s Asylum Seeker Application is rejected.");
          
            refugee.moveTo(board.getSquare(17));
           
            RollDiceAction rollDiceAction10 = new RollDiceAction();
                    rollDiceAction10.act(refugee);
            int diceResultRejected = rollDiceAction10.getDiceResult();
            System.out.println(refugee.getName() + " rolled a " + diceResultRejected + " for the return journey.");
            
            Square newSquareRejected = refugee.getCurrentSquare().getNextSquare(diceResultRejected);
            refugee.moveTo(newSquareRejected);
            break;

        case 34:
            // Border Police. Stay one turn.
            System.out.println(refugee.getName() + " encountered Border Police and stays for one turn.");
            refugee.skipTurn();
            break;

        case 35:
            // Border Control 4. Back to Border 3 (box 25).
            System.out.println(refugee.getName() + " encountered Border Control and is sent back to the previous border.");
            Square borderControl33 = board.getSquare(25); 
            refugee.moveTo(borderControl33);
            break;

        case 36:
            // Asylum Seeker Application Approved. You win.
            System.out.println(refugee.getName() + "'s Asylum Seeker Application is approved. You win!");
            refugee.isGameOver();
            break;
            
        case 37:
            // Mafia. Pay $1000 to Mafia Bank.
                PayMoneyAction payMoneyAction = new PayMoneyAction(1000, refugee.getMafiaBank());
                payMoneyAction.act(refugee);
                System.out.println(refugee.getName() + " paid $1000 to the Mafia.");
          
            break;

        case 38:
            // Deported. You are sent back to war box (0).
            System.out.println(refugee.getName() + " is deported and sent back to the war box.");
            refugee.moveTo(board.getSquare(0)); 
            break;

        case 39:
            // New Home. You are finally accepted. You win.
            System.out.println(refugee.getName() + " is finally accepted and wins the game!");
           refugee.isGameOver();;
            break;
        default:
            // Handle invalid input
            System.out.println("Invalid option. Please choose a valid action.");
                        }
    }
    

    
    public String getText() {
        return text;
    }
    
    public Square getNextSquare(int diceResult) {
    int nextSquareNumber = (getNumber() + diceResult) % 40; 
    return board.getSquare(nextSquareNumber);
    }
       

   
   
}