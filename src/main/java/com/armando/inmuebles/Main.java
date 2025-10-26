package com.armando.inmuebles;

import java.util.Scanner;

/*
 * Autor: Byron Melo
 * Fecha: 26/10/2025 Versión: 1.0
 * Descripción: Esta es la clase main que tiene el metodo de entrada principal main el cual nos permite
 * ejecutar el programa.
 * Tiene un atributo booleano llamado salir que nos servirá para que el usuario decida cuándo cerrar el
 * programa,
 * */
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean salir = false;
        Scanner sc = new Scanner(System.in);

        //Bucle que muestra el menú de
        while(!salir){
            System.out.println("===============  SISTEMA INMOBILIARIO =============== ");
            System.out.println("Selecciona una opción para crear un inmueble: ");
            System.out.println("""
                    1)Casa Rural \n
                    2)Casa Urbana en Conjunto Cerrado \n 
                    3)Casa Urbana Independiente\n 
                    4)Apartamento Familiar \n
                    5)Apartamento Estudio \n
                    6)Local Comercial \n
                    7)Oficina \n
                    8)Salir
                    """);
            int opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    crearCasaRural(sc);
                    System.out.println("Casa Rural Creada Correctamente!");
                    break;
                case 2:
                    crearCasaConjuntoCerrado(sc);
                    System.out.println("Casa Conjunto Cerrado Creada Correctamente!");
                    break;
                case 3:
                    crearCasaIndependiente(sc);
                    System.out.println("Casa Independiente Creada Correctamente!");
                    break;
                case 4:
                    crearApartamentoFamiliar(sc);
                    System.out.println("Apartamento Familiar Creado Correctamente!");
                    break;
                case 5:
                    crearApartamentoEstudio(sc);
                    System.out.println("Apartamento Estudio Creado Correctamente!");
                    break;
                case 6:
                    crearLocalComercial(sc);
                    System.out.println("Local Comercial Creado Correctamente!");
                    break;
                case 7:
                    crearOficina(sc);
                    System.out.println("Oficina Creada Correctamente!");
                    break;
                case 8:
                    salir = true;
                    System.out.println("Cerrando Programa...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo:");
            }
        }
    }

    //Metodo para crear una instancia de la clase CasaRural
    private static CasaRural crearCasaRural(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Ingrese el número de habitaciones del inmueble: ");
        int numeroHabitaciones = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de baños del inmueble: ");
        int numeroBaños = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de pisos del inmueble: ");
        int numeroPisos = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la distancia del inmueble hasta la capital: ");
        int distanciaCapital = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la altitud sobre el nivel del mar del inmueble: ");
        int altitud = Integer.parseInt(sc.nextLine());

        //Valor quemado
        double valorArea = 200;
        //Creación de la instancia
        CasaRural cr = new CasaRural(identificadorInmobiliario, area, direccion, numeroHabitaciones,
                numeroBaños, numeroPisos, valorArea, distanciaCapital, altitud);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        cr.calcularPrecioVenta(valorArea);
        System.out.println("=============== CASA RURAL =============== ");
        cr.imprimir();
        return cr;
    }

    //Metodo para crear una instancia de la clase CasaConjuntoCerrado
    private static CasaConjuntoCerrado crearCasaConjuntoCerrado(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Ingrese el número de habitaciones del inmueble: ");
        int numeroHabitaciones = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de baños del inmueble: ");
        int numeroBaños = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de pisos del inmueble: ");
        int numeroPisos = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el costo de la administración del conjunto: ");
        double valorAdministracion = Double.parseDouble(sc.nextLine());
        System.out.println("¿El inmueble tiene piscina? (S/N): ");
        String respuestaP = sc.nextLine();
        boolean tienePiscina = respuestaP.equalsIgnoreCase("S");
        System.out.println("¿El inmueble tiene campos deportivos? (S/N): ");
        String respuestaC = sc.nextLine();
        boolean tieneCamposDeportivos = respuestaC.equalsIgnoreCase("S");

        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        CasaConjuntoCerrado ccc = new CasaConjuntoCerrado(identificadorInmobiliario, area, direccion, numeroHabitaciones,
                numeroBaños, numeroPisos, valorArea, valorAdministracion, tienePiscina, tieneCamposDeportivos);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        ccc.calcularPrecioVenta(valorArea);
        System.out.println("=============== CASA URBANA EN CONJUNTO CERRADO =============== ");
        ccc.imprimir();
        return ccc;
    }

    //Metodo para crear una instancia de la clase CasaIndependiente
    private static CasaIndependiente crearCasaIndependiente(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Ingrese el número de habitaciones del inmueble: ");
        int numeroHabitaciones = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de baños del inmueble: ");
        int numeroBaños = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de pisos del inmueble: ");
        int numeroPisos = Integer.parseInt(sc.nextLine());
        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        CasaIndependiente ci = new CasaIndependiente(identificadorInmobiliario, area, direccion, numeroHabitaciones,
                numeroBaños, numeroPisos, valorArea);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        ci.calcularPrecioVenta(valorArea);
        System.out.println("=============== CASA INDEPENDIENTE =============== ");
        ci.imprimir();
        return ci;
    }

    //Metodo para crear una instancia de la clase ApartamentoFamiliar
    private static ApartamentoFamiliar crearApartamentoFamiliar(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Ingrese el número de habitaciones del inmueble: ");
        int numeroHabitaciones = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de baños del inmueble: ");
        int numeroBaños = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el costo de la administración del conjunto: ");
        int valorAdministracion = Integer.parseInt(sc.nextLine());

        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        ApartamentoFamiliar af = new ApartamentoFamiliar(identificadorInmobiliario, area, direccion, numeroHabitaciones,
                numeroBaños, valorArea, valorAdministracion);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        af.calcularPrecioVenta(valorArea);
        System.out.println("=============== APARTAMENTO FAMILIAR =============== ");
        af.imprimir();
        return af;
    }

    //Metodo para crear una instancia de la clase ApartamentoEstudio
    private static ApartamentoEstudio crearApartamentoEstudio(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Ingrese el número de habitaciones del inmueble: ");
        int numeroHabitaciones = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el número de baños del inmueble: ");
        int numeroBaños = Integer.parseInt(sc.nextLine());

        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        ApartamentoEstudio as = new ApartamentoEstudio(identificadorInmobiliario, area, direccion, numeroHabitaciones,
                numeroBaños, valorArea);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        as.calcularPrecioVenta(valorArea);
        System.out.println("=============== APARTAMENTO ESTUDIO =============== ");
        as.imprimir();
        return as;
    }

    //Metodo para crear una instancia de la clase LocalComercial
    private static LocalComercial crearLocalComercial(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Seleccione el tipo de local: \n 1. INTERNO \n 2. CALLE");
        int opcionTipo = Integer.parseInt(sc.nextLine());

        Tipo tipoLocal;
        if (opcionTipo == 1) {
            tipoLocal = Tipo.INTERNO;
        } else {
            tipoLocal = Tipo.CALLE;
        }
        System.out.println("Ingrese el centro comercial en donde se encuentra el local: ");
        String centroComercial = sc.nextLine();

        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        LocalComercial lc = new LocalComercial(identificadorInmobiliario, area, direccion,
                tipoLocal, valorArea, centroComercial);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        lc.calcularPrecioVenta(valorArea);
        System.out.println("=============== LOCAL COMERCIAL =============== ");
        lc.imprimir();
        return lc;
    }

    //Metodo para crear una instancia de la clase Oficina
    private static Oficina crearOficina(Scanner sc){
        System.out.println("Ingrese el identificador inmobiliario (ID): ");
        int identificadorInmobiliario = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el area (Metros Cuadrados) del inmueble: ");
        int area = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del inmueble: ");
        String direccion = sc.nextLine();
        System.out.println("Seleccione el tipo de local: \n 1. INTERNO \n 2. CALLE");
        int opcionTipo = Integer.parseInt(sc.nextLine());

        Tipo tipoLocal;
        if (opcionTipo == 1) {
            tipoLocal = Tipo.INTERNO;
        } else {
            tipoLocal = Tipo.CALLE;
        }
        System.out.println("¿El local pertenece al gobierno? (S/N): ");
        String respuestaG = sc.nextLine();
        boolean esGobierno = respuestaG.equalsIgnoreCase("S");

        //Valor quemado
        double valorArea = 350;
        //Creación de la instancia
        Oficina of = new Oficina(identificadorInmobiliario, area, direccion,
                tipoLocal, valorArea, esGobierno);
        //Uso del metodo heredado para calcular el valor de la vivivenda
        of.calcularPrecioVenta(valorArea);
        System.out.println("=============== OFICINA =============== ");
        of.imprimir();
        return of;
    }


}