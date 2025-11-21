/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Reproductor {
    
    public void reproducir(Cancion cancion) {
        System.out.print("Reproduciendo: " + cancion.getTitulo() + " de " + cancion.getArtista().getNombre());
    }
    
}
