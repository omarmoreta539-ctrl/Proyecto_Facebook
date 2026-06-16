/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_facebook;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * PROYECTO FACEBOOK — Programación Orientada a Objetos
 */
public class Proyecto_Facebook {

    public static void main(String[] args) {

        // LISTAS
        List<Usuario>     listaUsuario     = new ArrayList<>();
        List<Empleado>    listaEmpleado    = new ArrayList<>();
        List<Publicacion> listaPublicacion = new ArrayList<>();
        List<Anuncio>     listaAnuncio     = new ArrayList<>();

        // DATOS DE APOYO
        String[] apellidos    = {"García","López","Martínez","González","Rodríguez","Pérez","Sánchez","Torres","Ramírez","Flores","Rivera","Mora","Vega","Castro","Ortiz"};
        String[] nombresP     = {"Carlos","María","Juan","Ana","Luis","Elena","Pedro","Sofía","Miguel","Lucía","Andrés","Valeria","Diego","Camila","Sebastián"};
        String[] cargos       = {"Ingeniero de Software","Diseñador UX","Analista de Datos","Gerente de Producto","DevOps","Data Scientist","Scrum Master","QA Tester","Arquitecto Cloud","HR Manager"};
        String[] departamentos = {"Ingeniería","Diseño","Marketing","Ventas","RRHH","Legal","Finanzas","Infraestructura","IA Research","Soporte"};
        String[] tiposPost    = {"texto","imagen","video","enlace"};
        String[] empresasAds  = {"Nike","Coca-Cola","Samsung","Apple","Amazon","Spotify","Netflix","Toyota","BMW","Zara"};
        String[] categorias   = {"Educación","Tecnología","Entretenimiento","Deportes","Política"};
        String[] cedulas      = {"1710034065","0201546307","0400690791","0501478506","0601234507"}; // Simplificado para el ejemplo

        // GENERACIÓN DE USUARIOS
        for (int i = 0; i < 100; i++) {
            String apellido = apellidos[i % apellidos.length];
            String nombre   = nombresP[i % nombresP.length];
            
            Usuario u = new Usuario(
                cedulas[i % cedulas.length],
                apellido + " " + nombre,
                LocalDate.now().minusYears(5 + (i % 60)),
                nombre.toLowerCase() + (i + 1) + "@gmail.com",
                "09" + String.format("%08d", i + 10000000),
                apellido.toLowerCase() + (i + 1),
                "pass" + (i + 100),
                LocalDate.of(2015, 1, 1),
                "Soltero/a",
                true
            );
            listaUsuario.add(u);
        }

        // GENERACIÓN DE EMPLEADOS
        for (int i = 0; i < 5; i++) { // Ajustado al tamaño de cedulas para evitar errores
            Empleado e = new Empleado(
                cedulas[i],
                apellidos[i] + " " + nombresP[i],
                LocalDate.now().minusYears(30),
                "emp" + i + "@meta.com",
                "0999999999",
                "EMP-" + i,
                cargos[i % cargos.length],
                departamentos[i % departamentos.length],
                2000.0,
                LocalDate.now()
            );
            listaEmpleado.add(e);
        }

        // GENERACIÓN DE PUBLICACIONES
        for (int i = 0; i < 10; i++) {
            Publicacion p = new Publicacion(i, "user" + i, "Contenido " + i, LocalDateTime.now(), 0, 0, "texto", true);
            listaPublicacion.add(p);
        }

        // GENERACIÓN DE ANUNCIOS
        for (int i = 0; i < 10; i++) {
            Anuncio a = new Anuncio(i, "Empresa", "Titulo", "Desc", 100.0, 100, 10, LocalDate.now(), LocalDate.now().plusDays(5), "Tecnología");
            listaAnuncio.add(a);
        }

        // DEMOSTRACIÓN
        separador("DEMO: PRIMEROS 3 USUARIOS");
        for (int i = 0; i < 3; i++) listaUsuario.get(i).mostrarPerfil();

        separador("DEMO: PRIMEROS 3 EMPLEADOS");
        for (int i = 0; i < 3; i++) listaEmpleado.get(i).mostrarFichaEmpleado();
    }

    private static void separador(String titulo) {
        System.out.println("\n══════════ " + titulo + " ══════════");
    }
}
