/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class CodigoQR {
    
    private String valor;
    private Usuario3 usuario3; 
    
    public CodigoQR(String valor, Usuario3 usuario3) {
        this.valor = valor;
        this.usuario3 = usuario3; 
    }
    
    public void mostrarInfo() {
        System.out.println("Código QR generado: " + valor + " para " + usuario3.getNombre() + usuario3.getEmail());
    }
    
    
}
