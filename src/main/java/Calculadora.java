/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Calculadora {
    
    public void Calculadora(Impuesto impuesto) {
        double total = impuesto.getMonto() * 1.21;
        System.out.print("Calculando impuesto " + impuesto.getMonto()); 
    }
    
}
