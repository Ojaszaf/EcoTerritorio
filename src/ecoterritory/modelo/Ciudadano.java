package ecoterritory.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Ciudadano — hereda de Usuario.
 * Actor local que reporta problemáticas desde el territorio.
 * Atributos según informe: puntos_participacion
 * Métodos según informe: crear_reporte(titulo, descripcion): void
 * Relación: HERENCIA con Usuario / AGREGACIÓN con ReporteProblema
 */
public class Ciudadano extends Usuario {

    private String telefono;
    private int puntosParticipacion;              // ← nuevo según informe técnico
    private List<ReporteProblema> reportesEnviados; // Agregación

    public Ciudadano(int idUsuario, String nombre, String correo,
                     String contrasena, String ubicacionBase, String telefono) {
        super(idUsuario, nombre, correo, contrasena, ubicacionBase);
        this.telefono = telefono;
        this.puntosParticipacion = 0;
        this.reportesEnviados = new ArrayList<>();
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: CIUDADANO | Nombre: " + getNombre()
                           + " | Ubicación: " + getUbicacionBase()
                           + " | Puntos: " + puntosParticipacion);
    }

    /**
     * Crea un reporte de problema — firma según informe técnico.
     * Lanza excepción si se intenta publicar sin evidencias luego.
     */
    public ReporteProblema crearReporte(String titulo, String descripcion,
                                         String categoria, String ubicacion) {
        int nuevoId = reportesEnviados.size() + 1;
        ReporteProblema reporte = new ReporteProblema(
                nuevoId, titulo, descripcion, categoria, ubicacion, this);
        reportesEnviados.add(reporte);
        puntosParticipacion += 10; // cada reporte suma puntos de participación
        System.out.println("Reporte '" + titulo + "' creado por " + getNombre()
                           + " (+10 puntos de participación)");
        return reporte;
    }

    public void verMisReportes() {
        if (reportesEnviados.isEmpty()) {
            System.out.println(getNombre() + " no tiene reportes enviados.");
        } else {
            System.out.println("=== Reportes de " + getNombre() + " ===");
            for (ReporteProblema r : reportesEnviados) {
                System.out.println("  • " + r);
            }
        }
    }

    // Getters y Setters
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public int getPuntosParticipacion() { return puntosParticipacion; }
    public void setPuntosParticipacion(int puntosParticipacion) {
        this.puntosParticipacion = puntosParticipacion;
    }

    public List<ReporteProblema> getReportesEnviados() { return reportesEnviados; }

    @Override
    public String toString() {
        return "[Ciudadano] " + super.toString()
               + " | Teléfono: " + telefono
               + " | Puntos participación: " + puntosParticipacion;
    }
}
