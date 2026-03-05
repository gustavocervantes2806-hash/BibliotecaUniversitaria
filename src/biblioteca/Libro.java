/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

public class Libro extends MaterialBiblioteca implements Prestable {

    private String isbn;
    private String editorial;

    public Libro(String titulo, String autor, int anio, String isbn, String editorial) {
        super(titulo, autor, anio);
        this.isbn = isbn;
        this.editorial = editorial;
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    @Override
    public void mostrarInfo() {
        System.out.println("--- [LIBRO] ---");
        System.out.println("   Titulo    : " + getTitulo());
        System.out.println("   Autor     : " + getAutor());
        System.out.println("   Anio      : " + getAnio());
        System.out.println("   ISBN      : " + isbn);
        System.out.println("   Editorial : " + editorial);
        System.out.println("   Estado    : " + (isDisponible() ? "Disponible" : "Prestado"));
    }

    @Override
    public void prestar(Usuario usuario) {
        if (isDisponible()) {
            setDisponible(false);
            usuario.agregarMaterialPrestado(this);
            System.out.println("Libro \"" + getTitulo() + "\" prestado a " + usuario.getNombre());
        } else {
            System.out.println("El libro \"" + getTitulo() + "\" no esta disponible.");
        }
    }

    @Override
    public void devolver(Usuario usuario) {
        if (!isDisponible()) {
            setDisponible(true);
            usuario.removerMaterialPrestado(this);
            System.out.println("Libro \"" + getTitulo() + "\" devuelto por " + usuario.getNombre());
        } else {
            System.out.println("El libro \"" + getTitulo() + "\" ya estaba disponible.");
        }
    }
}