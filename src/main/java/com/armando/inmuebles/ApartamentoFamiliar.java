package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de CasaUrbana
 * Tiene 2 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * valorAdministracion de tipo double que representa el costo de seguridad y manteminiento dentro del
 * conjunto en donde se encuentra este tipo de vivienda.
 * */

public class ApartamentoFamiliar extends Apartamento{

    /*
     * Sus atributos utilizan el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete puedan acceder a ellos.
     * */
    protected double valorArea;
    protected int valorAdministracion;

    /*
     * Constructor de la clase ApartamentoFamiliar
     * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
     * @param area Parámetro que representa el area de un inmueble en metros cuadrados
     * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
     * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
     * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
     * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
     * @param valorAdministracion Parámetro que representa el costo en dólares del mantenimiento del
     * inmueble (seguridad)
     * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
     * */
    public ApartamentoFamiliar(int identificadorInmobiliario, int area, String direccion,
                               int numeroHabitaciones, int numeroBaños, double valorArea,
                               int valorAdministracion){
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños);
        this.valorArea = valorArea;
        this.valorAdministracion = valorAdministracion;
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
        System.out.println("Valor administracion: " + valorAdministracion);
    }
}
