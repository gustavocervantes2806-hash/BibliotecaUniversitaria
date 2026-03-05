/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package biblioteca;

public class Transaccion {

    private int id;
    private String usuarioId;
    private String materialTitulo;
    private DetalleAccion detalle;

    public Transaccion(int id, String usuarioId, String materialTitulo, String tipoAccion, String descripcion) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.materialTitulo = materialTitulo;
        this.detalle = new DetalleAccion(tipoAccion, descripcion);
    }

    public int getId() { return id; }
    public String getUsuarioId() { return usuarioId; }
    public String getMaterialTitulo() { return materialTitulo; }
    public DetalleAccion getDetalle() { return detalle; }

    public void mostrarTransaccion() {
        System.out.println("  #" + id
                + " | " + detalle.getFechaFormateada()
                + " | " + detalle.getTipoAccion()
                + " | Usuario: " + usuarioId
                + " | Material: " + materialTitulo
                + " | " + detalle.getDescripcion());
    }
}