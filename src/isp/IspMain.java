/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package isp;

/**
 *
 * @author USER
 */
public class IspMain {
    
    public static void main(String[] args) {
        Humano humano = new Humano();
        Robot robot = new Robot();

        System.out.println(humano.trabajar());
        System.out.println(humano.comer());

        System.out.println(robot.trabajar());
    }
}
