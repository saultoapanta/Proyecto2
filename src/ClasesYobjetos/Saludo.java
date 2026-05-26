/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ClasesYobjetos;

public class Saludo {
    //atributos
    String idioma;
    String mensaje;
   
    //metodo
    public void mostrarSaludo() {
        System.out.println("idioma: " + idioma);
        System.out.println("mensaje: " + mensaje);
    }
    public static void main(String[] args) {   
        //objeto 1
        Saludo saludo1 = new Saludo();
        saludo1.idioma = "espanol";
        saludo1.mensaje = "como te va chaval";
        saludo1.mostrarSaludo();
        
        //objeto 2
        Saludo saludo2 = new Saludo();
        saludo2.idioma = "ingles";
        saludo2.mensaje = "hello world";
        saludo2.mostrarSaludo();
        
    }
    
}
