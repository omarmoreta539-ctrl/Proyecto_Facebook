/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_facebook;

/**
 *
 * @author AMARU
 */

 

import java.time.LocalDate;

/**
 * SUBCLASE 1 — hereda de Persona
 .
 */
public class Usuario extends Persona {
    private String nombreUsuario;
    private String contrasena;
    private LocalDate fechaRegistro;
    private String estadoCivil;
    private boolean cuentaActiva;

    public Usuario(String cedula, String nombres, LocalDate fechaNacimiento,
                   String email, String telefono,
                   String nombreUsuario, String contrasena,
                   LocalDate fechaRegistro, String estadoCivil, boolean cuentaActiva) {
        super(cedula, nombres, fechaNacimiento, email, telefono);
        this.nombreUsuario  = nombreUsuario;
        this.contrasena     = contrasena;
        this.fechaRegistro  = fechaRegistro;
        this.estadoCivil    = estadoCivil;
        this.cuentaActiva   = cuentaActiva;
    }

    // MÉTODO ESPECÍFICO .....
    public void mostrarPerfil() {
        System.out.println("=== PERFIL DE USUARIO ===");
        System.out.println("Usuario    : @" + nombreUsuario);
        mostrarNombreApellido();                          // hereda de Persona
        System.out.println("Edad       : " + calcularEdad() + " años");
        System.out.println("Grupo      : " + determinarGrupoEtario());
        System.out.println("Cédula OK  : " + (validarCedulaEcuatoriana() ? "✓ Válida" : "✗ Inválida"));
        System.out.println("Registrado : " + fechaRegistro);
        System.out.println("Estado     : " + (cuentaActiva ? "Activa" : "Inactiva"));
    }

    //  GET Y SET
    public String    getNombreUsuario()                       { return nombreUsuario; }
    public void      setNombreUsuario(String nombreUsuario)   { this.nombreUsuario = nombreUsuario; }
    public String    getContrasena()                          { return contrasena; }
    public void      setContrasena(String contrasena)         { this.contrasena = contrasena; }
    public LocalDate getFechaRegistro()                       { return fechaRegistro; }
    public void      setFechaRegistro(LocalDate f)            { this.fechaRegistro = f; }
    public String    getEstadoCivil()                         { return estadoCivil; }
    public void      setEstadoCivil(String estadoCivil)       { this.estadoCivil = estadoCivil; }
    public boolean   isCuentaActiva()                         { return cuentaActiva; }
    public void      setCuentaActiva(boolean cuentaActiva)    { this.cuentaActiva = cuentaActiva; }

 
    public String toString() {
        return String.format("[Usuario] @%s | %s | Activa: %b", nombreUsuario, super.toString(), cuentaActiva);
    }

   
    }


