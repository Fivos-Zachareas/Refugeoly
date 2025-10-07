/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

/**
 *
 * @author Fivos Zachareas
 */
public interface MoneyGiver {
    int getMoney();
    void giveMoney(int amount, MoneyReceiver receiver) throws NoMoneyException;
    String getName();
}


