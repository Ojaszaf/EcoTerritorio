package ecoterritory.main;

import ecoterritory.modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Listas globales del sistema
    static List<Ciudadano> ciudadanos = new ArrayList<>();
    static List<CoordinadorTranslocal> coordinadores = new ArrayList<>();
    static List<ComunidadTerritorial> comunidades = new ArrayList<>();
    static List<ReporteProblema> reportes = new ArrayList<>();

    static int contadorUsuarios = 1;
    static int contadorReportes = 1;

    public static void main(String[] args) {
        int opcion = -1;
        do {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║          SISTEMA ECOTERRITORИО           ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1. Registrar Ciudadano                  ║");
            System.out.println("║  2. Registrar Coordinador Translocal     ║");
            System.out.println("║  3. Crear Comunidad Territorial          ║");
            System.out.println("║  4. Afiliar Ciudadano a Comunidad        ║");
            System.out.println("║  5. Crear Reporte de Problema            ║");
            System.out.println("║  6. Agregar Evidencia a Reporte          ║");
            System.out.println("║  7. Publicar Reporte                     ║");
            System.out.println("║  8. Asignar Reporte a Coordinador        ║");
            System.out.println("║  9. Actualizar Estado de Reporte         ║");
            System.out.println("║ 10. Ver todos los Reportes               ║");
            System.out.println("║ 11. Ver todas las Comunidades            ║");
            System.out.println("║ 12. Ver todos los Ciudadanos             ║");
            System.out.println("║  0. Salir                                ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("  Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1  -> registrarCiudadano();
                case 2  -> registrarCoordinador();
                case 3  -> crearComunidad();
                case 4  -> afiliarCiudadano();
                case 5  -> crearReporte();
                case 6  -> agregarEvidencia();
                case 7  -> publicarReporte();
                case 8  -> asignarReporte();
                case 9  -> actualizarEstado();
                case 10 -> verReportes();
                case 11 -> verComunidades();
                case 12 -> verCiudadanos();
                case 0  -> System.out.println("\n  ¡Hasta luego! Sistema cerrado.\n");
                default -> System.out.println("  ✗ Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 0);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 1. REGISTRAR CIUDADANO
    // ─────────────────────────────────────────────────────────────────────────
    static void registrarCiudadano() {
        System.out.println("\n── REGISTRAR CIUDADANO ──");
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Correo electrónico: ");
        String correo = sc.nextLine().trim();
        System.out.print("Contraseña: ");
        String contrasena = sc.nextLine().trim();
        System.out.print("Ubicación base (vereda/barrio/municipio): ");
        String ubicacion = sc.nextLine().trim();
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine().trim();

        Ciudadano c = new Ciudadano(contadorUsuarios++, nombre, correo,
                                    contrasena, ubicacion, telefono);
        ciudadanos.add(c);
        System.out.println("  ✓ Ciudadano registrado con ID: " + c.getIdUsuario());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 2. REGISTRAR COORDINADOR TRANSLOCAL
    // ─────────────────────────────────────────────────────────────────────────
    static void registrarCoordinador() {
        System.out.println("\n── REGISTRAR COORDINADOR TRANSLOCAL ──");
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Correo electrónico: ");
        String correo = sc.nextLine().trim();
        System.out.print("Contraseña: ");
        String contrasena = sc.nextLine().trim();
        System.out.print("Ubicación base: ");
        String ubicacion = sc.nextLine().trim();
        System.out.print("Nombre de la organización/ONG: ");
        String org = sc.nextLine().trim();
        System.out.print("Región que cubre: ");
        String region = sc.nextLine().trim();

        CoordinadorTranslocal coord = new CoordinadorTranslocal(
                contadorUsuarios++, nombre, correo, contrasena,
                ubicacion, org, region);
        coordinadores.add(coord);
        System.out.println("  ✓ Coordinador registrado con ID: " + coord.getIdUsuario());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 3. CREAR COMUNIDAD TERRITORIAL
    // ─────────────────────────────────────────────────────────────────────────
    static void crearComunidad() {
        System.out.println("\n── CREAR COMUNIDAD TERRITORIAL ──");
        System.out.print("Código territorial (ej. CUN-SIL-001): ");
        String codigo = sc.nextLine().trim();
        System.out.print("Nombre de la región/vereda/comunidad: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Municipio: ");
        String municipio = sc.nextLine().trim();
        System.out.print("Departamento: ");
        String depto = sc.nextLine().trim();
        System.out.print("Descripción breve: ");
        String desc = sc.nextLine().trim();

        ComunidadTerritorial com = new ComunidadTerritorial(
                codigo, nombre, municipio, depto, desc);
        comunidades.add(com);
        System.out.println("  ✓ Comunidad '" + nombre + "' creada.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 4. AFILIAR CIUDADANO A COMUNIDAD
    // ─────────────────────────────────────────────────────────────────────────
    static void afiliarCiudadano() {
        System.out.println("\n── AFILIAR CIUDADANO A COMUNIDAD ──");

        if (ciudadanos.isEmpty()) { System.out.println("  ✗ No hay ciudadanos registrados."); return; }
        if (comunidades.isEmpty()) { System.out.println("  ✗ No hay comunidades creadas."); return; }

        System.out.println("  Ciudadanos disponibles:");
        for (Ciudadano c : ciudadanos)
            System.out.println("    [" + c.getIdUsuario() + "] " + c.getNombre());
        System.out.print("  ID del ciudadano: ");
        int idC = leerInt();

        System.out.println("  Comunidades disponibles:");
        for (int i = 0; i < comunidades.size(); i++)
            System.out.println("    [" + i + "] " + comunidades.get(i).getNombreRegion());
        System.out.print("  Número de comunidad: ");
        int idCom = leerInt();

        Ciudadano ciudadano = buscarCiudadano(idC);
        if (ciudadano == null) { System.out.println("  ✗ Ciudadano no encontrado."); return; }
        if (idCom < 0 || idCom >= comunidades.size()) { System.out.println("  ✗ Comunidad no válida."); return; }

        comunidades.get(idCom).registrarAfiliacion(ciudadano);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 5. CREAR REPORTE DE PROBLEMA
    // ─────────────────────────────────────────────────────────────────────────
    static void crearReporte() {
        System.out.println("\n── CREAR REPORTE DE PROBLEMA ──");

        if (ciudadanos.isEmpty()) { System.out.println("  ✗ Primero registra un ciudadano."); return; }

        System.out.println("  Ciudadanos registrados:");
        for (Ciudadano c : ciudadanos)
            System.out.println("    [" + c.getIdUsuario() + "] " + c.getNombre());
        System.out.print("  ID del ciudadano que reporta: ");
        int idC = leerInt();

        Ciudadano ciudadano = buscarCiudadano(idC);
        if (ciudadano == null) { System.out.println("  ✗ Ciudadano no encontrado."); return; }

        System.out.print("Título del reporte: ");
        String titulo = sc.nextLine().trim();
        System.out.print("Descripción del problema: ");
        String desc = sc.nextLine().trim();

        System.out.println("  Categorías disponibles:");
        System.out.println("    1. AMBIENTAL");
        System.out.println("    2. INFRAESTRUCTURA");
        System.out.println("    3. SERVICIOS_PUBLICOS");
        System.out.println("    4. SEGURIDAD");
        System.out.println("    5. OTRO");
        System.out.print("  Seleccione categoría (1-5): ");
        int catOp = leerInt();
        String[] categorias = {"AMBIENTAL","INFRAESTRUCTURA","SERVICIOS_PUBLICOS","SEGURIDAD","OTRO"};
        String categoria = (catOp >= 1 && catOp <= 5) ? categorias[catOp - 1] : "OTRO";

        System.out.print("Ubicación exacta del problema: ");
        String ubicacion = sc.nextLine().trim();

        ReporteProblema reporte = ciudadano.crearReporte(titulo, desc, categoria, ubicacion);
        reporte.setIdReporte(contadorReportes++);
        reportes.add(reporte);

        // Registrar reporte en comunidad si el ciudadano pertenece a alguna
        for (ComunidadTerritorial com : comunidades) {
            if (com.getLideres().contains(ciudadano)) {
                com.registrarReporte(reporte);
                break;
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 6. AGREGAR EVIDENCIA A REPORTE
    // ─────────────────────────────────────────────────────────────────────────
    static void agregarEvidencia() {
        System.out.println("\n── AGREGAR EVIDENCIA A REPORTE ──");

        if (reportes.isEmpty()) { System.out.println("  ✗ No hay reportes creados."); return; }

        System.out.println("  Reportes disponibles:");
        for (ReporteProblema r : reportes)
            System.out.println("    [" + r.getIdReporte() + "] " + r.getTitulo()
                               + " — " + r.getEvidencias().size() + " evidencia(s)");
        System.out.print("  ID del reporte: ");
        int idR = leerInt();

        ReporteProblema reporte = buscarReporte(idR);
        if (reporte == null) { System.out.println("  ✗ Reporte no encontrado."); return; }

        System.out.println("  Tipo de evidencia:");
        System.out.println("    1. FOTO");
        System.out.println("    2. VIDEO");
        System.out.println("    3. COORDENADAS_GPS");
        System.out.println("    4. DOCUMENTO");
        System.out.println("    5. AUDIO");
        System.out.print("  Seleccione tipo (1-5): ");
        int tipoOp = leerInt();
        EvidenciaDigital.TipoEvidencia[] tipos = EvidenciaDigital.TipoEvidencia.values();
        EvidenciaDigital.TipoEvidencia tipo = (tipoOp >= 1 && tipoOp <= 5)
                ? tipos[tipoOp - 1] : EvidenciaDigital.TipoEvidencia.FOTO;

        System.out.print("URL o nombre del archivo (ej. foto_rio.jpg): ");
        String url = sc.nextLine().trim();
        System.out.print("Descripción de la evidencia: ");
        String descEv = sc.nextLine().trim();

        reporte.agregarEvidencia(url, tipo, descEv);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 7. PUBLICAR REPORTE
    // ─────────────────────────────────────────────────────────────────────────
    static void publicarReporte() {
        System.out.println("\n── PUBLICAR REPORTE ──");

        if (reportes.isEmpty()) { System.out.println("  ✗ No hay reportes creados."); return; }

        System.out.println("  Reportes disponibles:");
        for (ReporteProblema r : reportes)
            System.out.println("    [" + r.getIdReporte() + "] " + r.getTitulo()
                               + " | Estado: " + r.getEstado()
                               + " | Evidencias: " + r.getEvidencias().size());
        System.out.print("  ID del reporte a publicar: ");
        int idR = leerInt();

        ReporteProblema reporte = buscarReporte(idR);
        if (reporte == null) { System.out.println("  ✗ Reporte no encontrado."); return; }

        reporte.publicar();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 8. ASIGNAR REPORTE A COORDINADOR
    // ─────────────────────────────────────────────────────────────────────────
    static void asignarReporte() {
        System.out.println("\n── ASIGNAR REPORTE A COORDINADOR ──");

        if (coordinadores.isEmpty()) { System.out.println("  ✗ No hay coordinadores registrados."); return; }
        if (reportes.isEmpty()) { System.out.println("  ✗ No hay reportes creados."); return; }

        System.out.println("  Coordinadores disponibles:");
        for (CoordinadorTranslocal coord : coordinadores)
            System.out.println("    [" + coord.getIdUsuario() + "] "
                               + coord.getNombre() + " — " + coord.getOrganizacion());
        System.out.print("  ID del coordinador: ");
        int idCoord = leerInt();

        System.out.println("  Reportes disponibles:");
        for (ReporteProblema r : reportes)
            System.out.println("    [" + r.getIdReporte() + "] " + r.getTitulo()
                               + " | Estado: " + r.getEstado());
        System.out.print("  ID del reporte: ");
        int idR = leerInt();

        CoordinadorTranslocal coord = buscarCoordinador(idCoord);
        ReporteProblema reporte = buscarReporte(idR);

        if (coord == null) { System.out.println("  ✗ Coordinador no encontrado."); return; }
        if (reporte == null) { System.out.println("  ✗ Reporte no encontrado."); return; }

        coord.asignarReporte(reporte);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 9. ACTUALIZAR ESTADO DE REPORTE
    // ─────────────────────────────────────────────────────────────────────────
    static void actualizarEstado() {
        System.out.println("\n── ACTUALIZAR ESTADO DE REPORTE ──");

        if (coordinadores.isEmpty()) { System.out.println("  ✗ No hay coordinadores registrados."); return; }
        if (reportes.isEmpty()) { System.out.println("  ✗ No hay reportes creados."); return; }

        System.out.println("  Coordinadores:");
        for (CoordinadorTranslocal coord : coordinadores)
            System.out.println("    [" + coord.getIdUsuario() + "] " + coord.getNombre());
        System.out.print("  ID del coordinador: ");
        int idCoord = leerInt();

        System.out.println("  Reportes:");
        for (ReporteProblema r : reportes)
            System.out.println("    [" + r.getIdReporte() + "] " + r.getTitulo()
                               + " | Estado actual: " + r.getEstado());
        System.out.print("  ID del reporte: ");
        int idR = leerInt();

        System.out.println("  Nuevo estado:");
        System.out.println("    1. PENDIENTE");
        System.out.println("    2. EN_REVISION");
        System.out.println("    3. EN_PROCESO");
        System.out.println("    4. RESUELTO");
        System.out.println("    5. RECHAZADO");
        System.out.print("  Seleccione (1-5): ");
        int estOp = leerInt();
        String[] estados = {"PENDIENTE","EN_REVISION","EN_PROCESO","RESUELTO","RECHAZADO"};
        String nuevoEstado = (estOp >= 1 && estOp <= 5) ? estados[estOp - 1] : "PENDIENTE";

        CoordinadorTranslocal coord = buscarCoordinador(idCoord);
        ReporteProblema reporte = buscarReporte(idR);

        if (coord == null) { System.out.println("  ✗ Coordinador no encontrado."); return; }
        if (reporte == null) { System.out.println("  ✗ Reporte no encontrado."); return; }

        coord.gestionarReporteTranslocal(reporte, nuevoEstado);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 10. VER TODOS LOS REPORTES
    // ─────────────────────────────────────────────────────────────────────────
    static void verReportes() {
        System.out.println("\n── TODOS LOS REPORTES ──");
        if (reportes.isEmpty()) {
            System.out.println("  No hay reportes registrados.");
        } else {
            for (ReporteProblema r : reportes) {
                r.mostrarDetalle();
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 11. VER TODAS LAS COMUNIDADES
    // ─────────────────────────────────────────────────────────────────────────
    static void verComunidades() {
        System.out.println("\n── TODAS LAS COMUNIDADES ──");
        if (comunidades.isEmpty()) {
            System.out.println("  No hay comunidades creadas.");
        } else {
            for (ComunidadTerritorial com : comunidades) {
                com.mostrarResumen();
                com.listarMiembros();
                com.listarReportes();
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 12. VER TODOS LOS CIUDADANOS
    // ─────────────────────────────────────────────────────────────────────────
    static void verCiudadanos() {
        System.out.println("\n── TODOS LOS CIUDADANOS ──");
        if (ciudadanos.isEmpty()) {
            System.out.println("  No hay ciudadanos registrados.");
        } else {
            for (Ciudadano c : ciudadanos) {
                System.out.println(c);
                c.verMisReportes();
            }
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // UTILIDADES
    // ─────────────────────────────────────────────────────────────────────────
    static int leerInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static Ciudadano buscarCiudadano(int id) {
        for (Ciudadano c : ciudadanos)
            if (c.getIdUsuario() == id) return c;
        return null;
    }

    static CoordinadorTranslocal buscarCoordinador(int id) {
        for (CoordinadorTranslocal c : coordinadores)
            if (c.getIdUsuario() == id) return c;
        return null;
    }

    static ReporteProblema buscarReporte(int id) {
        for (ReporteProblema r : reportes)
            if (r.getIdReporte() == id) return r;
        return null;
    }
}
