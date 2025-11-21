/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Pasaporte {
    
    private int numero;
    private String fechaEmision;
    private Titular titular; 
    private Foto foto;
    
    public Pasaporte(int numero, String fechaEmision) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto("imagen", "Png"); 
    }
    
    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    public void setFoto(Foto foto) {
        this.foto = foto;
    }
    
    public int getNumero() {
        return numero;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public Titular getTitular() {
        return titular;
    }

    public Foto getFoto() {
        return foto;
    }
}
    

