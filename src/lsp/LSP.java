/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lsp;

/**
 *
 * @author USER
 */
public class LSP {

    public static void hacerSonar(Animal animal) {
        System.out.println(animal.hacerSonido());
    }

    public static void main(String[] args) {
        Animal perro = new Perro();
        Animal gato = new Gato();

        hacerSonar(perro);
        hacerSonar(gato);
    }
    
}
