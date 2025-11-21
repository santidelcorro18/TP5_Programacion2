/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Documento {
    
    private String titulo;
    private String contenido; 
    private FirmaDigital firmadigital;
    
    public Documento(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firmadigital = new FirmaDigital("SHA-256", "06/05/2023");
       
    }
    
}
