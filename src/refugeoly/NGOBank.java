/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

/**
 *
 * @author Fivos Zachareas
 */
public class NGOBank implements MoneyGiver {
    private String name;
    private int money;

    public NGOBank(String name, int initialMoney) {
        this.name = name;
        this.money = initialMoney;
    }

    @Override
    public void giveMoney(int amount, MoneyReceiver receiver) throws NoMoneyException {
        if (money < amount) {
            throw new NoMoneyException("Not enough money to give.");
        }
        money -= amount;
        receiver.receiveMoney(amount);
    }

    @Override
    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
   
}


