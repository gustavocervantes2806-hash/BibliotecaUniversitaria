/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

public class Tesis extends MaterialBiblioteca implements Consultable {

    private String universidad;
    private String gradoAcademico;

    public Tesis(String titulo, String autor, int anio, String universidad, String gradoAcademico) {
        super(titulo, autor, anio);
        this.universidad = universidad;
        this.gradoAcademico = gradoAcademico;
    }

    public String getUniversidad() { return universidad; }
    public void setUniversidad(String universidad) { this.universidad = universidad; }
    public String getGradoAcademico() { return gradoAcademico; }
    public void setGradoAcademico(String gradoAcademico) { this.gradoAcademico = gradoAcademico; }

    @Override
    public void mostrarInfo() {
        System.out.println("--- [TESIS] ---");
        System.out.println("   Titulo      : " + getTitulo());
        System.out.println("   Autor       : " + getAutor());
        System.out.println("   Anio        : " + getAnio());
        System.out.println("   Universidad : " + universidad);
        System.out.println("   Grado       : " + gradoAcademico);
        System.out.println("   Estado      : Solo consulta en sala");
    }

    @Override
    public void consultarEnSala() {
        System.out.println("Tesis \"" + getTitulo() + "\" disponible para consulta en sala unicamente.");
    }
}