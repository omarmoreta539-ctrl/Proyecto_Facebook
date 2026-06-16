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
 * CLASE TRADICIONAL 3
 * Representa un Anuncio publicitario en Facebook Ads.
 */
public class Anuncio {
    private int    idAnuncio;
    private String empresa;
    private String titulo;
    private String descripcion;
    private double presupuesto;
    private int    impresiones;
    private int    clics;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String segmentoObjetivo;

    public Anuncio(int idAnuncio, String empresa, String titulo, String descripcion,
                   double presupuesto, int impresiones, int clics,
                   LocalDate fechaInicio, LocalDate fechaFin, String segmentoObjetivo) {
        this.idAnuncio        = idAnuncio;
        this.empresa          = empresa;
        this.titulo           = titulo;
        this.descripcion      = descripcion;
        this.presupuesto      = presupuesto;
        this.impresiones      = impresiones;
        this.clics            = clics;
        this.fechaInicio      = fechaInicio;
        this.fechaFin         = fechaFin;
        this.segmentoObjetivo = segmentoObjetivo;
    }

    // MÉTODO ESPECÍFICO 
    public double calcularCTR() {
      
        return impresiones == 0 ? 0 : ((double) clics / impresiones) * 100;
    }

    public double calcularCostoPorClic() {
        return clics == 0 ? 0 : presupuesto / clics;
    }

    // GET Y SET
    public int       getIdAnuncio()                              { return idAnuncio; }
    public void      setIdAnuncio(int idAnuncio)                 { this.idAnuncio = idAnuncio; }
    public String    getEmpresa()                                { return empresa; }
    public void      setEmpresa(String empresa)                  { this.empresa = empresa; }
    public String    getTitulo()                                 { return titulo; }
    public void      setTitulo(String titulo)                    { this.titulo = titulo; }
    public String    getDescripcion()                            { return descripcion; }
    public void      setDescripcion(String descripcion)          { this.descripcion = descripcion; }
    public double    getPresupuesto()                            { return presupuesto; }
    public void      setPresupuesto(double presupuesto)          { this.presupuesto = presupuesto; }
    public int       getImpresiones()                            { return impresiones; }
    public void      setImpresiones(int impresiones)             { this.impresiones = impresiones; }
    public int       getClics()                                  { return clics; }
    public void      setClics(int clics)                         { this.clics = clics; }
    public LocalDate getFechaInicio()                            { return fechaInicio; }
    public void      setFechaInicio(LocalDate fechaInicio)       { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin()                               { return fechaFin; }
    public void      setFechaFin(LocalDate fechaFin)             { this.fechaFin = fechaFin; }
    public String    getSegmentoObjetivo()                       { return segmentoObjetivo; }
    public void      setSegmentoObjetivo(String segmentoObjetivo){ this.segmentoObjetivo = segmentoObjetivo; }

    
    public String toString() {
        return String.format("Anuncio #%d [%s] '%s' | CTR: %.2f%% | CPC: $%.3f | Presupuesto: $%.2f",
                idAnuncio, empresa, titulo, calcularCTR(), calcularCostoPorClic(), presupuesto);
    }
}

