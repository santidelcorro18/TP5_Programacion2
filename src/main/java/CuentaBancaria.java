/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class CuentaBancaria {
    
    private int cbu; 
    private int saldo;
    private Titular2 titular2; 
    private ClaveSeguridad claveseguridad;
    
    public CuentaBancaria(int cbu, int saldo) {
        this.cbu = cbu;
        this.saldo = saldo; 
        this.claveseguridad = new ClaveSeguridad("chdi86k9", "chdi900l");
    }
    
}
