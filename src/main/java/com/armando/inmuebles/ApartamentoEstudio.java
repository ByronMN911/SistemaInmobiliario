package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de CasaUrbana
 * Tiene 1 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * */


public class ApartamentoEstudio extends Apartamento{
    /*
     * Su atributo utiliza el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete pueda acceder a él.
     * */
    protected double valorArea;

    /*
    * Constructor de la Clase ApartamentoEstudio
    * Constructor de la clase ApartamentoFamiliar
    * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
    * @param area Parámetro que representa el area de un inmueble en metros cuadrados
    * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
    * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
    * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
    * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
    * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
    * */
    public ApartamentoEstudio(int identificadorInmobiliario, int area, String direccion,
                              int numeroHabitaciones, int numeroBaños, double valorArea){
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños);
        this.valorArea = valorArea;
    }

    /*
     * Metodo heredado de la superclase Apartamento que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y específicos de la misma.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor por metro cuadrado: " + valorArea);
    }
}
