package ecoterritory.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase ComunidadTerritorial.
 * Atributos según informe: codigo_territorial, nombre_region, lideres (List<Ciudadano>)
 * Métodos según informe: registrar_afiliacion(c: Ciudadano): void
 * Multiplicidad 1..* → requiere al menos 1 ciudadano activo para ser válida.
 * Relación: AGREGACIÓN con Ciudadano y ReporteProblema
 */
public class ComunidadTerritorial {

    private String codigoTerritorial;  // codigo_territorial según informe
    private String nombreRegion;       // nombre_region según informe
    private String municipio;
    private String departamento;
    private String descripcion;
    private List<Ciudadano> lideres;           // lideres según informe (Agregación)
    private List<ReporteProblema> reportes;    // Agregación

    public ComunidadTerritorial(String codigoTerritorial, String nombreRegion,
                                 String municipio, String departamento,
                                 String descripcion) {
        this.codigoTerritorial = codigoTerritorial;
        this.nombreRegion = nombreRegion;
        this.municipio = municipio;
        this.departamento = departamento;
        this.descripcion = descripcion;
        this.lideres = new ArrayList<>();
        this.reportes = new ArrayList<>();
    }

    /**
     * Método según informe técnico: registrar_afiliacion(c: Ciudadano): void
     * Multiplicidad 1..* — la comunidad necesita al menos un ciudadano activo.
     */
    public void registrarAfiliacion(Ciudadano ciudadano) {
        lideres.add(ciudadano);
        System.out.println("Ciudadano '" + ciudadano.getNombre()
                           + "' afiliado a la comunidad '" + nombreRegion + "'");
    }

    public void registrarReporte(ReporteProblema reporte) {
        reportes.add(reporte);
        System.out.println("Reporte '" + reporte.getTitulo()
                           + "' registrado en '" + nombreRegion + "'");
    }

    /**
     * Verifica multiplicidad 1..* — al menos un ciudadano activo.
     */
    public boolean esValida() {
        return !lideres.isEmpty();
    }

    public void listarMiembros() {
        System.out.println("\n=== Miembros de: " + nombreRegion + " ===");
        if (lideres.isEmpty()) {
            System.out.println("  Sin ciudadanos afiliados — comunidad no válida aún.");
        } else {
            for (Ciudadano c : lideres) {
                System.out.println("  • " + c.getNombre()
                                   + " | Base: " + c.getUbicacionBase()
                                   + " | Puntos: " + c.getPuntosParticipacion());
            }
        }
    }

    public void listarReportes() {
        System.out.println("\n=== Reportes de: " + nombreRegion + " ===");
        if (reportes.isEmpty()) {
            System.out.println("  Sin reportes registrados.");
        } else {
            for (ReporteProblema r : reportes) {
                System.out.println("  • " + r);
            }
        }
    }

    public void mostrarResumen() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("  COMUNIDAD: " + nombreRegion);
        System.out.println("  Código territorial: " + codigoTerritorial);
        System.out.println("  Municipio: " + municipio + ", " + departamento);
        System.out.println("  Descripción: " + descripcion);
        System.out.println("  Ciudadanos afiliados: " + lideres.size());
        System.out.println("  Reportes registrados: " + reportes.size());
        System.out.println("  Estado: " + (esValida() ? "✓ Válida" : "✗ Requiere al menos 1 ciudadano"));
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // Getters y Setters
    public String getCodigoTerritorial() { return codigoTerritorial; }
    public void setCodigoTerritorial(String c) { this.codigoTerritorial = c; }

    public String getNombreRegion() { return nombreRegion; }
    public void setNombreRegion(String n) { this.nombreRegion = n; }

    public String getMunicipio() { return municipio; }
    public String getDepartamento() { return departamento; }
    public String getDescripcion() { return descripcion; }

    public List<Ciudadano> getLideres() { return lideres; }
    public List<ReporteProblema> getReportes() { return reportes; }

    @Override
    public String toString() {
        return "[Comunidad] " + nombreRegion + " (" + codigoTerritorial + ")"
               + " | " + municipio + ", " + departamento
               + " | Miembros: " + lideres.size()
               + " | Reportes: " + reportes.size();
    }
}
