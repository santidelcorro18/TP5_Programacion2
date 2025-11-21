/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Render {
    
    private String formato;
    private Proyecto proyecto;

    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
    }

    public void mostrarInfo() {
        System.out.println("Renderizado en formato: " + formato + " | Proyecto: " + proyecto.getNombre() + " (" + proyecto.getDuracionMin() + " min)");
    }
}
    

