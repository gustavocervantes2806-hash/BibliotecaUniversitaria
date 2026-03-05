/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

public class Revista extends MaterialBiblioteca implements Prestable, Consultable {

    private int numeroEdicion;
    private String categoria;

    public Revista(String titulo, String autor, int anio, int numeroEdicion, String categoria) {
        super(titulo, autor, anio);
        this.numeroEdicion = numeroEdicion;
        this.categoria = categoria;
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) { this.numeroEdicion = numeroEdicion; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public void mostrarInfo() {
        System.out.println("--- [REVISTA] ---");
        System.out.println("   Titulo   : " + getTitulo());
        System.out.println("   Autor    : " + getAutor());
        System.out.println("   Anio     : " + getAnio());
        System.out.println("   Edicion  : " + numeroEdicion);
        System.out.println("   Categoria: " + categoria);
        System.out.println("   Estado   : " + (isDisponible() ? "Disponible" : "Prestado"));
    }

    @Override
    public void prestar(Usuario usuario) {
        if (isDisponible()) {
            setDisponible(false);
            usuario.agregarMaterialPrestado(this);
            System.out.println("Revista \"" + getTitulo() + "\" prestada a " + usuario.getNombre());
        } else {
            System.out.println("La revista \"" + getTitulo() + "\" no esta disponible.");
        }
    }

    @Override
    public void devolver(Usuario usuario) {
        if (!isDisponible()) {
            setDisponible(true);
            usuario.removerMaterialPrestado(this);
            System.out.println("Revista \"" + getTitulo() + "\" devuelta por " + usuario.getNombre());
        } else {
            System.out.println("La revista \"" + getTitulo() + "\" ya estaba disponible.");
        }
    }

    @Override
    public void consultarEnSala() {
        System.out.println("Revista \"" + getTitulo() + "\" disponible para consulta en sala.");
    }
}