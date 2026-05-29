package ecoterritory.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase ReporteProblema.
 * Atributos según informe: id_reporte (int), categoria, estado, evidencias
 * Métodos según informe: cambiar_estado(nuevo_estado: str): void
 * Relación: COMPOSICIÓN con EvidenciaDigital (1 a 1..*)
 *   → Un reporte DEBE tener al menos 1 evidencia para ser válido.
 *   → Si el reporte se elimina, las evidencias se destruyen con él.
 */
public class ReporteProblema {

    public enum EstadoReporte {
        PENDIENTE, EN_REVISION, EN_PROCESO, RESUELTO, RECHAZADO
    }

    // Atributos según informe técnico
    private int idReporte;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String estado;
    private String ubicacion;
    private String fechaCreacion;
    private Ciudadano ciudadanoReportante;
    private List<EvidenciaDigital> evidencias; // Composición 1..*

    public ReporteProblema(int idReporte, String titulo, String descripcion,
                            String categoria, String ubicacion,
                            Ciudadano ciudadanoReportante) {
        this.idReporte = idReporte;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.estado = EstadoReporte.PENDIENTE.name();
        this.fechaCreacion = LocalDate.now().toString();
        this.ciudadanoReportante = ciudadanoReportante;
        this.evidencias = new ArrayList<>();
    }

    /**
     * Método según informe técnico: cambiar_estado(nuevo_estado: str): void
     */
    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    /**
     * Agrega una evidencia al reporte (Composición).
     * La evidencia se crea y vive dentro del reporte.
     */
    public void agregarEvidencia(String urlArchivo,
                                  EvidenciaDigital.TipoEvidencia tipo,
                                  String descripcionEvidencia) {
        int nuevoId = evidencias.size() + 1;
        EvidenciaDigital evidencia = new EvidenciaDigital(
                nuevoId, urlArchivo, tipo, descripcionEvidencia);
        evidencias.add(evidencia);
        System.out.println("  Evidencia #" + nuevoId + " agregada al reporte '"
                           + titulo + "' (" + tipo + ")");
    }

    /**
     * Verifica que el reporte tenga al menos 1 evidencia (multiplicidad 1..*)
     */
    public boolean esValido() {
        return !evidencias.isEmpty();
    }

    /**
     * Publicar el reporte: solo procede si tiene al menos una evidencia.
     */
    public void publicar() {
        if (!esValido()) {
            System.out.println("  ✗ El reporte '" + titulo
                               + "' no puede publicarse: requiere al menos una evidencia.");
        } else {
            cambiarEstado(EstadoReporte.EN_REVISION.name());
            System.out.println("  ✓ Reporte '" + titulo
                               + "' publicado con " + evidencias.size() + " evidencia(s). Estado: " + estado);
        }
    }

    // Mostrar detalle completo
    public void mostrarDetalle() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("  REPORTE #" + idReporte + ": " + titulo);
        System.out.println("  Categoría: " + categoria);
        System.out.println("  Ubicación: " + ubicacion);
        System.out.println("  Estado: " + estado);
        System.out.println("  Fecha: " + fechaCreacion);
        System.out.println("  Reportado por: " + ciudadanoReportante.getNombre()
                           + " (" + ciudadanoReportante.getUbicacionBase() + ")");
        System.out.println("  Descripción: " + descripcion);
        System.out.println("  Evidencias (" + evidencias.size() + "):");
        if (evidencias.isEmpty()) {
            System.out.println("    [Sin evidencias — reporte inválido]");
        } else {
            for (EvidenciaDigital e : evidencias) {
                e.mostrarEvidencia();
            }
        }
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // Getters y Setters
    public int getIdReporte() { return idReporte; }
    public void setIdReporte(int idReporte) { this.idReporte = idReporte; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getFechaCreacion() { return fechaCreacion; }
    public Ciudadano getCiudadanoReportante() { return ciudadanoReportante; }
    public List<EvidenciaDigital> getEvidencias() { return evidencias; }

    @Override
    public String toString() {
        return "[Reporte #" + idReporte + "] " + titulo
               + " | Cat: " + categoria
               + " | Estado: " + estado
               + " | Evidencias: " + evidencias.size()
               + " | Válido: " + (esValido() ? "Sí" : "No");
    }
}
