package com.armando.inmuebles;
/*
* Autor: Byron Melo
* Fecha: 26/10/2025 Versión: 1.0
* Descripción: Esta es una clase abstracta que representa las características básicas
* de un inmueble, tiene 4 atributos los cuales son: identificadorInmobiliario tipo int,
* área tipo int, dirección tipo string, precioVenta tipo double.
* Esta clase tiene su constructor y 2 métodos: para calcular el precio de venta del
* inmueble con base al valor por metro cuadrado y un metodo para imprimir sus atributos
* La definimos como una clase abstracta para que no se puedan crear instancias de ella.
* */

public abstract class Inmueble {
    /*
    * Definimos a sus atributos con el identificadr de acceso protected para que su
    * acesso esté restringido a clases hijas de esta clase Inmueble o clases dentro
    * del mismo paquete.
    * */
    protected int identificadorInmobiliario;
    protected int area;
    protected String direccion;
    protected double precioVenta;

    /*
    * Constructor de la clase Inmueble
    * @param identificarInmobiliario Parámetro que actúa como una ID que indentifica a cada inmueble
    * @param area Parámetro que representa el are de un inmueble en metros cuadrados
    * @param direccion Parámetro que representa el lugar en donde se encuentra el inmueble.
    * */
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    /*
    * Metodo que sirve para calcular el precio de venta de un inmueble y retorna un número decimal
     * @param valorArea Parámetro que es necesario para calcular el costo del inmueble, este
    * valor es distinto para cada tipo de inmueble y está predefinido.
    * */
    public double calcularPrecioVenta(double valorArea){
        precioVenta = area * valorArea;
        return precioVenta;
    }

    /*
    * Metodo para imprimir los atributos de la clase que representan información detallada
    * del inmueble como el identificador inmobiliario, el área, la dirección y el precio al que
    * se está vendiendo.
    * */
    public void imprimir(){
        System.out.println("Identificador Inmobiliario:" + identificadorInmobiliario);
        System.out.println("Área:" + area);
        System.out.println("Dirección:" + direccion);
        System.out.println("Precio de Venta: " + precioVenta);
    }
}
