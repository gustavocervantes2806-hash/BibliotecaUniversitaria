/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

import java.util.ArrayList;

public class Usuario {

    private String nombre;
    private String id;
    private String correo;
    private ArrayList<MaterialBiblioteca> materialesPrestados;

    public Usuario(String nombre, String id, String correo) {
        this.nombre = nombre;
        this.id = id;
        this.correo = correo;
        this.materialesPrestados = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public ArrayList<MaterialBiblioteca> getMaterialesPrestados() { return materialesPrestados; }

    public void agregarMaterialPrestado(MaterialBiblioteca material) {
        materialesPrestados.add(material);
    }

    public void removerMaterialPrestado(MaterialBiblioteca material) {
        materialesPrestados.remove(material);
    }

    public void mostrarInfo() {
        System.out.println("[USUARIO]");
        System.out.println("   Nombre  : " + nombre);
        System.out.println("   ID      : " + id);
        System.out.println("   Correo  : " + correo);
        System.out.println("   Prestamos activos: " + materialesPrestados.size());
    }

    public void mostrarMaterialesPrestados() {
        if (materialesPrestados.isEmpty()) {
            System.out.println("   Sin prestamos activos.");
        } else {
            for (MaterialBiblioteca m : materialesPrestados) {
                System.out.println("   - " + m.getTitulo());
            }
        }
    }
}