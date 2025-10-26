package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de CasaUrbana
 * Tiene 4 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * valorAdministracion de tipo double que representa el costo de seguridad y manteminiento dentro del
 * conjunto en donde se encuentra este tipo de vivienda.
 * tienePiscina de tipo booleano para indicar si el inmuble cuenta con al menos una piscina.
 * tieneCamposDeportivos de tipo booleano para indicar si el inmueble cuenta con al menos un espacio
 * para hacer deporte.
 * */

public class CasaConjuntoCerrado extends CasaUrbana {
    /*
     * Sus atributos utilizan el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete puedan acceder a ellos.
     * */
    protected double valorArea;
    protected double valorAdministracion;
    protected boolean tienePiscina;
    protected boolean tieneCamposDeportivos;

    /*
    * Constructor de la clase CasaConjuntoCerrado
     * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
     * @param area Parámetro que representa el area de un inmueble en metros cuadrados
     * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
     * @param numeroHabitaciones Parámetro que representa cúantas habitaciones tiene el inmueble.
     * @param numeroBaños Parámetro que representa cuántos baños tiene el inmueble.
     * @param numeroPisos Parámetro que representa cuántos pisos tiene el inmueble.
     * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
     * @param valorAdministracion Parámetro que representa el costo en dólares del mantenimiento del
     * inmueble (seguridad)
     * @param tienePiscina Parámetro que indica si el inmueble cuenta con al menos una piscina.
     * @param tieneCamposDeportivos Parámetro que indica si el inmueble cuenta con al menos un espacio
     * para hacer deporte.
    * */
    public CasaConjuntoCerrado(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones,
                               int numeroBaños, int numeroPisos, double valorArea, double valorAdministracion,
                               boolean tienePiscina, boolean tieneCamposDeportivos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBaños, numeroPisos);
        this.valorArea = valorArea;
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;

    }

    /*
     * Metodo heredado de la superclase CasaUrbana que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y aparte se imprimen los atributos propios.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor por metro cuadrado: " + valorArea);
        System.out.println("Valor administracion: " + valorAdministracion);
        System.out.println("¿Tiene piscina? " + (tienePiscina ? "Si" : "No"));
        System.out.println("¿Tiene Campos Deportivos? " + (tieneCamposDeportivos ? "Si" : "No"));
    }
}
