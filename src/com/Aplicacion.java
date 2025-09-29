package com;

import com.clases.*;

public class Aplicacion {
    public static void main(String[] args) {

        TiendaElectronica tienda = new TiendaElectronica();

        Televisor tv1 = new Televisor("Samsung Smart TV", 1500.0, 5, 55, "4K");
        Televisor tv2 = new Televisor("LG OLED", 2500.0, 2, 65, "8K");

        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Laptop Dell", 1200.0, 3, "Dell", 16, "A322458");
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("Laptop HP", 1000.0, 1, "HP", 8, "X544822");


        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);


        tienda.mostrarProductos();


        tienda.realizarVenta("Samsung Smart TV");
        tienda.realizarVenta("Samsung Smart TV");
        tienda.realizarVenta("Laptop HP");
        tienda.realizarVenta("Laptop HP");


        tienda.mostrarProductos();
    }
}