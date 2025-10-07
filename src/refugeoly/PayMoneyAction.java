/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;


/**
 *
 * @author Fivos Zachareas
 */
public class PayMoneyAction extends Action {
    private int amount;
    private MoneyReceiver receiver;
    private MafiaBank mafiaBank;
    private Player player;
    
    public PayMoneyAction(int amount, MafiaBank mafiaBank) {
        this.amount = amount;
        this.mafiaBank = mafiaBank;
        this.receiver = mafiaBank; 
    }

    @Override
    void act(Refugee refugee) {
        if (mafiaBank != null && refugee.getMoney() >= amount) {
    int newRefugeeMoney = refugee.getMoney() - amount;
    refugee.receiveMoney(newRefugeeMoney); 
    mafiaBank.receiveMoney(amount);
    
    System.out.println(refugee.getName() + " paid $" + amount + " to the Mafia Bank. New balance: $" );
    System.out.println("Mafia Bank money: " + mafiaBank.getMoney());
        } else {
            System.out.println(refugee.getName() + " doesn't have enough money or Mafia Bank is null.");
        }
        
}
}
