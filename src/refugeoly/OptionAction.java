/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;



/**
 *
 * @author Fivos Zachareas
 */
public class OptionAction extends Action {
    private Action optionA;
    private Action optionB;

    public OptionAction(Action optionA, Action optionB) {
        this.optionA = optionA;
        this.optionB = optionB;
    }

    @Override
    void act(Refugee refugee) {
   
        boolean chooseOptionA = Math.random() < 0.5; 
        if (chooseOptionA) {
            optionA.act(refugee);
           System.out.println("Option A chosen by " + refugee.getName());
        } else {
            optionB.act(refugee);
           System.out.println("Option B chosen by " + refugee.getName());
        }
    }

    
}
