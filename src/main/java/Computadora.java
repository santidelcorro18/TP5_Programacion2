/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Computadora {
    
    private String marca;
    private int numeroSerie;
    private Propietario propietario; 
    private PlacaMadre placamadre;
    
    public Computadora(String marca, int numeroSerie) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placamadre = new PlacaMadre("modelo1", "intel Z790"); 
    }
    
}
