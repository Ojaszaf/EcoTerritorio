package ecoterritory.modelo;

import java.time.LocalDateTime;

/**
 * Clase EvidenciaDigital.
 * Fotos, videos, coordenadas GPS adjuntas a un ReporteProblema.
 * Atributos según informe: id_evidencia, url_archivo, marca_tiempo
 * Relación: COMPOSICIÓN con ReporteProblema
 * (no tiene sentido de vida si el reporte es eliminado)
 */
public class EvidenciaDigital {

    public enum TipoEvidencia {
        FOTO, VIDEO, COORDENADAS_GPS, DOCUMENTO, AUDIO
    }

    private int idEvidencia;           // int según informe técnico
    private String urlArchivo;         // url_archivo según informe técnico
    private LocalDateTime marcaTiempo; // marca_tiempo según informe técnico
    private TipoEvidencia tipo;
    private String descripcion;

    public EvidenciaDigital(int idEvidencia, String urlArchivo,
                             TipoEvidencia tipo, String descripcion) {
        this.idEvidencia = idEvidencia;
        this.urlArchivo = urlArchivo;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.marcaTiempo = LocalDateTime.now(); // se registra automáticamente
    }

    public void mostrarEvidencia() {
        System.out.println("    → [" + tipo + "] " + urlArchivo
                           + " | " + descripcion
                           + " | Subida: " + marcaTiempo);
    }

    // Getters y Setters
    public int getIdEvidencia() { return idEvidencia; }
    public void setIdEvidencia(int idEvidencia) { this.idEvidencia = idEvidencia; }

    public String getUrlArchivo() { return urlArchivo; }
    public void setUrlArchivo(String urlArchivo) { this.urlArchivo = urlArchivo; }

    public LocalDateTime getMarcaTiempo() { return marcaTiempo; }
    public void setMarcaTiempo(LocalDateTime marcaTiempo) { this.marcaTiempo = marcaTiempo; }

    public TipoEvidencia getTipo() { return tipo; }
    public void setTipo(TipoEvidencia tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return "[Evidencia #" + idEvidencia + "] Tipo: " + tipo
               + " | URL: " + urlArchivo
               + " | Marca tiempo: " + marcaTiempo;
    }
}
