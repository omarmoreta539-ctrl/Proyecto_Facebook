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
 * SUBCLASE 2 — hereda de Persona
 * 
 */
public class Empleado extends Persona {
    private String codigoEmpleado;
    private String cargo;
    private String departamento;
    private double salario;
    private LocalDate fechaContratacion;

    public Empleado(String cedula, String nombres, LocalDate fechaNacimiento,
                    String email, String telefono,
                    String codigoEmpleado, String cargo,
                    String departamento, double salario,
                    LocalDate fechaContratacion) {
        super(cedula, nombres, fechaNacimiento, email, telefono);
        this.codigoEmpleado    = codigoEmpleado;
        this.cargo             = cargo;
        this.departamento      = departamento;
        this.salario           = salario;
        this.fechaContratacion = fechaContratacion;
    }

    //  MÉTODO ESPECÍFICO ...
    public double calcularBonoAnual() {
        // Bono del 10% ...
        return salario * 12 * 0.10;
    }

    public void mostrarFichaEmpleado() {
        System.out.println("=== FICHA DE EMPLEADO ===");
        System.out.println("Código     : " + codigoEmpleado);
        mostrarNombreApellido();
        System.out.println("Cargo      : " + cargo);
        System.out.println("Dpto.      : " + departamento);
        System.out.printf ("Salario    : $%.2f%n", salario);
        System.out.printf ("Bono anual : $%.2f%n", calcularBonoAnual());
        System.out.println("Edad       : " + calcularEdad() + " años");
        System.out.println("Grupo      : " + determinarGrupoEtario());
        System.out.println("Cédula OK  : " + (validarCedulaEcuatoriana() ? "✓ Válida" : "✗ Inválida"));
        System.out.println("Contratado : " + fechaContratacion);
    }

    // GETT Y SET....
    public String    getCodigoEmpleado()                           { return codigoEmpleado; }
    public void      setCodigoEmpleado(String codigoEmpleado)      { this.codigoEmpleado = codigoEmpleado; }
    public String    getCargo()                                    { return cargo; }
    public void      setCargo(String cargo)                        { this.cargo = cargo; }
    public String    getDepartamento()                             { return departamento; }
    public void      setDepartamento(String departamento)          { this.departamento = departamento; }
    public double    getSalario()                                  { return salario; }
    public void      setSalario(double salario)                    { this.salario = salario; }
    public LocalDate getFechaContratacion()                        { return fechaContratacion; }
    public void      setFechaContratacion(LocalDate f)             { this.fechaContratacion = f; }


    public String toString() {
        return String.format("[Empleado] %s | Cargo: %s | Dpto: %s | Salario: $%.2f",
                super.toString(), cargo, departamento, salario);
    }

   
    }


