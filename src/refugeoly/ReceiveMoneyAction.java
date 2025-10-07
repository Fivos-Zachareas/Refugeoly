/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;



/**
 *
 * @author Fivos Zachareas
 */
public class ReceiveMoneyAction extends Action {
    private int amount;
    private String refugeeName;

    public ReceiveMoneyAction(int amount, String refugeeName) {
        this.amount = amount;
        this.refugeeName = refugeeName;
    
    }

    @Override
    void act(Refugee refugee) {
        
            if (refugee.getMoney() >= amount) {
               
                refugee.receiveMoney(amount);

               
                System.out.println(refugeeName + " received " + amount + " money. Current balance: " + refugee.getMoney());
            } else {
                System.out.println(refugeeName + " doesn't have enough money to receive.");
            }
        
    }
   
}




