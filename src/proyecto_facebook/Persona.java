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
import java.time.Period;

public class Persona {
    private String cedula;
    private String nombres;
    private LocalDate fechaNacimiento;
    private String email;
    private String telefono;

    public Persona(String cedula, String nombres, LocalDate fechaNacimiento, String email, String telefono) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.fechaNacimiento = fechaNacimiento;
        this.email = email;
        this.telefono = telefono;
    }

    //  Calcular Edad 
    public int calcularEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    //  Validar Cédula Ecuatoriana 
    public boolean validarCedulaEcuatoriana() {
        if (cedula == null || cedula.length() != 10) return false;

        try {
            int provincia = Integer.parseInt(cedula.substring(0, 2));
            if (provincia < 1 || provincia > 24) return false;

            int tercerDigito = Integer.parseInt(String.valueOf(cedula.charAt(2)));
            if (tercerDigito >= 6) return false;

            int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            int suma = 0;
            for (int i = 0; i < 9; i++) {
                int digito = Integer.parseInt(String.valueOf(cedula.charAt(i)));
                int resultado = digito * coeficientes[i];
                if (resultado >= 10) resultado -= 9;
                suma += resultado;
            }

            int digitoVerificador = Integer.parseInt(String.valueOf(cedula.charAt(9)));
            int residuo = suma % 10;
            int calculado = (residuo == 0) ? 0 : (10 - residuo);

            return calculado == digitoVerificador;
        } catch (NumberFormatException e) {
            return false;
        }
    }


    public void mostrarNombreApellido() {
        String[] partes = nombres.trim().split("\\s+");
        if (partes.length >= 2) {
            String apellido = partes[0];
            StringBuilder nombre = new StringBuilder();
            for (int i = 1; i < partes.length; i++) {
                nombre.append(partes[i]);
                if (i < partes.length - 1) nombre.append(" ");
            }
            System.out.println("  Apellido : " + apellido);
            System.out.println("  Nombre   : " + nombre);
        } else {
            System.out.println("  Nombre completo: " + nombres);
        }
    }

    //  Grupo Etario 
    public String determinarGrupoEtario() {
        int edad = calcularEdad();
        if (edad >= 0 && edad <= 5)   return "Primera Infancia (0-5 años)";
        if (edad >= 6 && edad <= 17)  return "Niñez y Adolescencia (6-17 años)";
        if (edad >= 18 && edad <= 29) return "Población Joven (18-29 años)";
        if (edad >= 15 && edad <= 64) return "Población Económicamente Activa (15-64 años)";
        return "Adulto Mayor (65+ años)";
    }

    // GET Y SET
    public String getCedula()                           { return cedula; }
    public void   setCedula(String cedula)              { this.cedula = cedula; }
    public String getNombres()                          { return nombres; }
    public void   setNombres(String nombres)            { this.nombres = nombres; }
    public LocalDate getFechaNacimiento()               { return fechaNacimiento; }
    public void   setFechaNacimiento(LocalDate f)       { this.fechaNacimiento = f; }
    public String getEmail()                            { return email; }
    public void   setEmail(String email)                { this.email = email; }
    public String getTelefono()                         { return telefono; }
    public void   setTelefono(String telefono)          { this.telefono = telefono; }

   
    public String toString() {
        return String.format("Cédula: %s / Nombre: %s / Edad: %d años / Grupo: %s",
                cedula, nombres, calcularEdad(), determinarGrupoEtario());
    }
}

