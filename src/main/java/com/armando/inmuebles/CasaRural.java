package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de Casa.
 * Tiene 3 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * distanciaCapital de tipo int que representa la distancia desde el inmueble hacia la capital
 * del país en donde se encuentra.
 * altitud de tipo int que representa la altura en metros del inmueble sobre el nivel del mar.
 * */

public class CasaRural extends Casa {
    /*
     * Sus atributos utilizan el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete puedan acceder a ellos.
     * */
    protected double valorArea;
    protected int distanciaCapital;
    protected int altitud;

    /*
     * Constructor de la clase CasaRural
     * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
     * @param area Parámetro que representa el area de un inmueble en metros cuadrados
     * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
     * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
     * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
     * @param numeroPisos Parámetro que representa cuántos pisos tiene el inmueble.
     * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
     * @param distanciaCapital Parámetro que representa la distancia desde el inmueble hacia la capital
     * del país en donde se encuentra.
     * @param altitud Parámetro que representa la altura del inmueble al nivel mar.
     * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
     * */
    public CasaRural(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones,
                     int numeroBaños, int numeroPisos, double valorArea, int distanciaCapital, int altitud) {

        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños, numeroPisos);
        this.valorArea = valorArea;
        this.distanciaCapital = distanciaCapital;
        this.altitud = altitud;
    }

    /*
     * Metodo heredado de la superclase Casa que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y aparte se imprimen los atributos propios.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor por metro cuadrado: " + valorArea);
        System.out.println("Distancia del inmueble hasta la capital: " + distanciaCapital);
        System.out.println("Altitud sobre el nivel del mar:" + altitud);
    }
}
