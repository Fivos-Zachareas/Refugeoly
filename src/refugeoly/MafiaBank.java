/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

/**
 *
 * @author Fivos Zachareas
 */
public class MafiaBank implements MoneyReceiver {
    private String name;
    private int money;
    
    
    public MafiaBank(String name, int initialMoney) {
        this.name = name;
        this.money = initialMoney;
    }
    
     public MafiaBank(int initialMoney) {
         this.money =initialMoney;
    }
    
   
    @Override
    public void receiveMoney(int amount) {
        money += amount;
    }

    
    public String getName() {
        return name;
    }

  
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }
    
}

