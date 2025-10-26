package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase concreta para poder crear instancias de ella que hereda de CasaUrbana
 * Tiene 2 atributos aparte de los heredados de la clase padre:
 * valorArea de tipo double que representa el valor del inmueble en dólares por metro cuadrado
 * centroComercial de tipo String que representa en qué centro comercial está ubicado el inmueble.
 * */

public class LocalComercial extends Local{

    /*
     * Sus atributos utilizan el modificador de acceso protected para que solo subclases de esta clase y
     * clases dentro del mismo paquete puedan acceder a ellos.
     * */
    protected double valorArea;
    protected String centroComercial;

    /*
     * Constructor de la clase LocalComercial
     * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
     * @param area Parámetro que representa el area de un inmueble en metros cuadrados
     * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
     * @param tipoLocal Parámetro que representa la ubicación del inmueble, si estará dentro de
     * un local o da a la calle.
     * @param valorArea Parámetro que representa el costo en dólares por metro cuadrado del inmueble.
     * @param centroComercial Parámetro que indica el centro comercial en donde se ubica el local.
     * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
     * */
    public LocalComercial(int identificadorInmobiliario, int area, String direccion, Tipo tipoLocal,
                          double valorArea, String centroComercial){
        super(identificadorInmobiliario, area, direccion, tipoLocal);
        this.valorArea = valorArea;
        this.centroComercial = centroComercial;
    }

    /*
     * Metodo heredado de la superclase Local que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y específicos de la misma.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Valor por metro cuadrado: " + valorArea);
        System.out.println("Centro Comercial: " + centroComercial);
    }
}
