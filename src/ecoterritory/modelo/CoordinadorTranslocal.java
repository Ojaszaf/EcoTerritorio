package ecoterritory.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase CoordinadorTranslocal — hereda de Usuario.
 * ONGs o entidades que gestionan soluciones cruzadas entre múltiples regiones.
 * Relación: HERENCIA con Usuario / AGREGACIÓN con ReporteProblema
 */
public class CoordinadorTranslocal extends Usuario {

    private String organizacion;
    private String region;
    private List<ReporteProblema> reportesAsignados; // Agregación

    public CoordinadorTranslocal(int idUsuario, String nombre, String correo,
                                  String contrasena, String ubicacionBase,
                                  String organizacion, String region) {
        super(idUsuario, nombre, correo, contrasena, ubicacionBase);
        this.organizacion = organizacion;
        this.region = region;
        this.reportesAsignados = new ArrayList<>();
    }

    @Override
    public void mostrarRol() {
        System.out.println("Rol: COORDINADOR TRANSLOCAL | Nombre: " + getNombre()
                           + " | Organización: " + organizacion
                           + " | Región: " + region);
    }

    // Tomar un reporte para gestionarlo entre regiones
    public void asignarReporte(ReporteProblema reporte) {
        reportesAsignados.add(reporte);
        System.out.println("Coordinador " + getNombre() + " ha tomado el reporte: '"
                           + reporte.getTitulo() + "'");
    }

    // Método para cambiar estado del reporte desde la coordinación translocal
    public void gestionarReporteTranslocal(ReporteProblema reporte, String nuevoEstado) {
        String anterior = reporte.getEstado();
        reporte.cambiarEstado(nuevoEstado); // usa el método del informe técnico
        System.out.println("[Gestión Translocal] Reporte '" + reporte.getTitulo()
                           + "': " + anterior + " → " + nuevoEstado
                           + "  (por " + getNombre() + " / " + organizacion + ")");
    }

    public void verReportesAsignados() {
        System.out.println("=== Reportes asignados a " + getNombre() + " ===");
        if (reportesAsignados.isEmpty()) {
            System.out.println("  Sin reportes asignados.");
        } else {
            for (ReporteProblema r : reportesAsignados) {
                System.out.println("  • " + r);
            }
        }
    }

    // Getters y Setters
    public String getOrganizacion() { return organizacion; }
    public void setOrganizacion(String org) { this.organizacion = org; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public List<ReporteProblema> getReportesAsignados() { return reportesAsignados; }

    @Override
    public String toString() {
        return "[CoordinadorTranslocal] " + super.toString()
               + " | Organización: " + organizacion + " | Región: " + region;
    }
}
