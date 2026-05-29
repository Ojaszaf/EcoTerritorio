package ecoterritory.modelo;

/**
 * Clase abstracta base que representa a cualquier usuario del sistema EcoTerritorio.
 * Atributos según informe técnico: id_usuario, nombre, ubicacion_base
 */
public abstract class Usuario {

    private int idUsuario;
    private String nombre;
    private String correo;
    private String contrasena;
    private String ubicacionBase; // ← agregado según informe técnico

    public Usuario(int idUsuario, String nombre, String correo,
                   String contrasena, String ubicacionBase) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.ubicacionBase = ubicacionBase;
    }

    // Método abstracto: cada subclase define su rol
    public abstract void mostrarRol();

    // Método concreto compartido — retorna boolean según informe técnico
    public boolean iniciarSesion() {
        System.out.println("Usuario '" + nombre + "' ha iniciado sesión correctamente.");
        return true;
    }

    public void cerrarSesion() {
        System.out.println("Usuario '" + nombre + "' ha cerrado sesión.");
    }

    // Getters y Setters
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getUbicacionBase() { return ubicacionBase; }
    public void setUbicacionBase(String ubicacionBase) { this.ubicacionBase = ubicacionBase; }

    @Override
    public String toString() {
        return "[Usuario] ID: " + idUsuario + " | Nombre: " + nombre
               + " | Ubicación base: " + ubicacionBase;
    }
}
