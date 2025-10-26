package com.armando.inmuebles;
/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Es una clase abstracta, es decir, no se puede crear una instancia
 * de ella porque servirá como plantilla para otras clases, además hereda de Inmueble
 * Tiene un atributo tipoLocal que es de tipo Tipo (la clase enumeración), lo que significa
 * que este atributo solo puede tener uno de los valores definidos en esa enumeración (INTERNO o CALLE).
 * */

public abstract class Local extends Inmueble {
    //Atributo de tipo Tipo (clase enumeración con valores constantes)
    protected Tipo tipoLocal;

    /*
     * Constructor de la clase Local
     * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
     * @param area Parámetro que representa el area de un inmueble en metros cuadrados
     * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
     * @param tipoLocal Parámetro que representa la ubicación del inmueble, si estará dentro de
     * un local o da a la calle.
     * Usamos super para instanciar los atributos heredados de la superclase Inmueble.
     * */
    public Local(int identificadorInmobiliario, int area, String direccion, Tipo tipoLocal){
        super(identificadorInmobiliario, area, direccion);
        this.tipoLocal = tipoLocal;
    }

    /*
     * Metodo heredado de la superclase Inmueble que tiene una estructura modificada, por ello se usa
     * @Override. Este metodo no retorna ningún valor ni recibe ningún parámetro, se usa el metodo de la
     * superclase para imprimir los atributos heredados y específicos de la misma.
     * */
    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Tipo de local: " + tipoLocal);
    }
}
