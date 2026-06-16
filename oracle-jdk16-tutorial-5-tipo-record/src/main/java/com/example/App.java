package com.example;

import java.time.LocalDate;
import java.time.Month;

public class App {
    public static void main(String[] args) {
        System.out.println("what is a low tier god to a true dreamer");
        /* ¿Que es un record? 
        * 
        * Es como una clase, pero que por defecto tiene todos sus campos (propiedades, 
        * atributos) privados (private) y constantes (final), incluso el propio record es
        * final, lo cual quiere decir que no se puede heredadar.
        * 
        * Entonces, para qué sirve un record? En principio para transportar datos de forma 
        * muy segura porque el record es inmutable, es decir, una vez inicializado no se puede 
        * modificar.
        * 
        * Cuando se crea un record, automaticamente sus propiedades se hacen private y final, 
        * y ademas se crean metodos publicos por cada una de las propiedades privadas, que es 
        * como si fuesen los getters.
        * 
        * El record genera automaticamente los constructores   sin parametros
        * y otro con todos los parametros, propiedades o variables miembro record
        * 
        * Tambien el record genera automaticamente los metodos equals, hashCode y toString
        * 
        * ¿Necesita un record de Lombok? En principio NO, pero si utilizamos la anotacion 
        * @Builder va ser facil crear o instanciar el record
        * 
        * El record no participar en la herencia pero si puede implementar interfaces
        */  

Persona persona1 = new Persona("pepe", "grillo", "78",
		LocalDate.of(2003, Month.AUGUST, 7));


        // persona2 va a ser creada utilizando el patron builder de lombox

Persona persona2 = Persona.builder()
        .nombre("JACKELIN")
        .apellido1("avila")
        .apellido2("paredes")
        .fechaNacimiento(LocalDate.of(1995, Month.SEPTEMBER, 9))
        .build();


//demostrando que el record tiene generado el metodo equals

if(persona1.equals(persona2)) {
	System.out.println("elcontenido de los record Persona es el mismo"); 
	
}else {
	System.out.println("el contenido de los records Persona es diferente");
}
   

/* Imprimir el record tambien es posible porque se genera el meotodo toString() */

System.out.println(persona2);



    }
}
