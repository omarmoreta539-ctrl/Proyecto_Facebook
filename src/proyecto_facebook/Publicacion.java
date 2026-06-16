/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_facebook;

/**
 *
 * @author AMARU
 */

import java.time.LocalDateTime;

/**
 * CLASE TRADICIONAL 1
 * 
 */
public class Publicacion {
    private int    idPublicacion;
    private String autorUsuario;
    private String contenido;
    private LocalDateTime fechaHora;
    private int    cantidadMeGusta;
    private int    cantidadComentarios;
    private String tipoContenido;   
    private boolean esPublica;

    public Publicacion(int idPublicacion, String autorUsuario, String contenido,
                       LocalDateTime fechaHora, int cantidadMeGusta,
                       int cantidadComentarios, String tipoContenido, boolean esPublica) {
        this.idPublicacion       = idPublicacion;
        this.autorUsuario        = autorUsuario;
        this.contenido           = contenido;
        this.fechaHora           = fechaHora;
        this.cantidadMeGusta     = cantidadMeGusta;
        this.cantidadComentarios = cantidadComentarios;
        this.tipoContenido       = tipoContenido;
        this.esPublica           = esPublica;
    }

    // MÉTODO ESPECÍFICO ..
    public String obtenerResumen() {
        return String.format("Post #%d de @%s [%s] — 👍 %d | 💬 %d | %s",
                idPublicacion, autorUsuario, tipoContenido,
                cantidadMeGusta, cantidadComentarios,
                esPublica ? "Pública" : "Privada");
    }

    public void agregarMeGusta() { this.cantidadMeGusta++; }

    // GET Y SET
    public int           getIdPublicacion()                             { return idPublicacion; }
    public void          setIdPublicacion(int idPublicacion)            { this.idPublicacion = idPublicacion; }
    public String        getAutorUsuario()                              { return autorUsuario; }
    public void          setAutorUsuario(String autorUsuario)           { this.autorUsuario = autorUsuario; }
    public String        getContenido()                                 { return contenido; }
    public void          setContenido(String contenido)                 { this.contenido = contenido; }
    public LocalDateTime getFechaHora()                                 { return fechaHora; }
    public void          setFechaHora(LocalDateTime fechaHora)          { this.fechaHora = fechaHora; }
    public int           getCantidadMeGusta()                           { return cantidadMeGusta; }
    public void          setCantidadMeGusta(int cantidadMeGusta)        { this.cantidadMeGusta = cantidadMeGusta; }
    public int           getCantidadComentarios()                       { return cantidadComentarios; }
    public void          setCantidadComentarios(int n)                  { this.cantidadComentarios = n; }
    public String        getTipoContenido()                             { return tipoContenido; }
    public void          setTipoContenido(String tipoContenido)         { this.tipoContenido = tipoContenido; }
    public boolean       isEsPublica()                                  { return esPublica; }
    public void          setEsPublica(boolean esPublica)                { this.esPublica = esPublica; }

  
    public String toString() { return obtenerResumen(); }
}

