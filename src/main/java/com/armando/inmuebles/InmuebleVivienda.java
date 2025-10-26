package com.armando.inmuebles;
/*
* Autor: Byron Melo
* Fecha: 26/10/2025 Versión: 1.0
* Descripción: Es una clase abstracta, es decir, no se puede crear una instancia
* de ella porque servirá como plantilla para otras clases.
* Tiene 2 atributos aparte de los atributos heredados de Inmueble: numeroHabitaciones tipo int y
* numeroBaños tipo int.
* Tiene 1 metodo llamado imprimir, es heredado de la superclase inmueble, pero su estructura es diferente,
* es decir imprime otros atributos.
* */

public abstract class InmuebleVivienda extends Inmueble {
    /*
    * Sus atributos utilizan el modificador de acceso protected para que solo subclases de esta clase y
    * clases dentro del mismo paquete puedan acceder a ellos.
    * */
    protected int numeroHabitaciones;
    protected int numeroBaños;

    /*
    * Constructor de la clase InmuebleVivienda
    * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
    * @param area Parámetro que representa el area de un inmueble en metros cuadrados
    * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
    * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
    * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
    * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
    * */
    public InmuebleVivienda(int identificadorInmobiliario, int area, String direccion,
                            int numeroHabitaciones, int numeroBaños){
        super(identificadorInmobiliario, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBaños = numeroBaños;
    }

    /*
    * Metodo heredado de la superclase Inmueble que tiene una estructura modificada, por ello se usa
    * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
    * superclase para imprimir los atributos heredados y aparte se imprimen los atributos propios.
    * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Número de Habitaciones: " + numeroHabitaciones);
        System.out.println("Número de Baños: " + numeroBaños);
    }
}
