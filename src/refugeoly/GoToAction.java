/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refugeoly;

/**
 *
 * @author Fivos Zachareas
 */
public class GoToAction extends Action {
    private Square destinationSquare;

    public GoToAction(Square destinationSquare) {
        this.destinationSquare = destinationSquare;
    }

    @Override
    void act(Refugee refugee) {
        
        refugee.moveTo(destinationSquare);
    }
}
