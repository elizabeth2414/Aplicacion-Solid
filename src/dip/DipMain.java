/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dip;

/**
 *
 * @author USER
 */
public class DipMain {
    
     public static void main(String[] args) {
        Dispositivo luz = new Luz();
        Dispositivo ventilador = new Ventilador();

        Interruptor interruptor1 = new Interruptor(luz);
        Interruptor interruptor2 = new Interruptor(ventilador);

        interruptor1.presionar();
        interruptor2.presionar();
    }
}
