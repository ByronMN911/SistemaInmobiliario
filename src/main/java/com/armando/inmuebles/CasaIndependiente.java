package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de CasaUrbana
 * Tiene 1 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * */


public class CasaIndependiente extends CasaUrbana{
    /*
     * Su atributo utiliza el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete pueda acceder a él.
     * */
    protected double valorArea;

    /*
    * Constructor de la Casa Urbana Independiente
    * Constructor de la clase CasaRural
    * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
    * @param area Parámetro que representa el area de un inmueble en metros cuadrados
    * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
    * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
    * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
    * @param numeroPisos Parámetro que representa cuántos pisos tiene el inmueble.
    * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
    * */
    public CasaIndependiente(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones,
                             int numeroBaños, int numeroPisos, double valorArea) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños, numeroPisos);
        this.valorArea = valorArea;
    }

    /*
     * Metodo heredado de la superclase CasaUrbana que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y aparte se imprimen los atributos propios.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor por Metro Cuadrado: " + valorArea);
    }
}
