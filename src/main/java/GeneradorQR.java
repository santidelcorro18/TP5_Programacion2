/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class GeneradorQR {
    
    public void generar(String valor, Usuario3 usuario) {
        CodigoQR codigo = new CodigoQR(valor, usuario); 
        codigo.mostrarInfo();
    }
    
}
