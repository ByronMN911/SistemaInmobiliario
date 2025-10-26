package com.armando.inmuebles;
/*
* Autor: Byron Melo
* Fecha: 26/10/2025 Versión: 1.0
* Descripción: Es una clase abstracta, es decir, no se puede crear una instancia
* de ella porque servirá como plantilla para otras clases, además hereda de InmuebleVivienda
* Tiene 1 atributo aparte de los atributos heredados: numeroPisos tipo int.
* Tiene 1 metodo heredado que va a ser sobreescrito: imprimir()
* */


public abstract class Casa extends InmuebleVivienda {
    /*
     * Su atributo utiliza el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete pueda acceder a él.
     * */
    protected int numeroPisos;

    /*
    * Constructor de la clase Casa
    * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
    * @param area Parámetro que representa el area de un inmueble en metros cuadrados
    * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
    * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
    * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
    * @param numeroPisos Parámetro que representa cuántos pisos tiene el inmueble.
    * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
    * */
    public Casa(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones,
                int numeroBaños, int numeroPisos){
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños);
        this.numeroPisos = numeroPisos;
    }

    /*
     * Metodo heredado de la superclase InmuebleVivienda que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y aparte se imprimen los atributos propios.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Numero Pisos: " + numeroPisos);
    }
}
