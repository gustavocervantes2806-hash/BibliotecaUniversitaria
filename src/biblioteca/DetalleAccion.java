/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DetalleAccion {

    private LocalDateTime fecha;
    private String tipoAccion;
    private String descripcion;

    public DetalleAccion(String tipoAccion, String descripcion) {
        this.fecha = LocalDateTime.now();
        this.tipoAccion = tipoAccion;
        this.descripcion = descripcion;
    }

    public LocalDateTime getFecha() { return fecha; }
    public String getTipoAccion() { return tipoAccion; }
    public String getDescripcion() { return descripcion; }

    public String getFechaFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fecha.format(formatter);
    }
}