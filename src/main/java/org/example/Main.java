package org.example;

import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        ArrayList<HashMap<String,Object>> empleados= new ArrayList<>();

        HashMap<String,Object> empleadoUno =new HashMap<>();
        HashMap<String,Object> empleadoDos =new HashMap<>();
        HashMap<String,Object> empleadoTres =new HashMap<>();
        HashMap<String,Object> empleadoCuatro =new HashMap<>();
        HashMap<String,Object> empleadoCinco =new HashMap<>();

        empleadoUno.put("id",1);
        empleadoUno.put("nombre","Juan");
        empleadoUno.put("cargo","limpieza");
        empleadoUno.put("salario",1400000);

        empleadoDos.put("id",2);
        empleadoDos.put("nombre","Jose");
        empleadoDos.put("cargo","celador");
        empleadoDos.put("salario",1600000);

        empleadoTres.put("id",3);
        empleadoTres.put("nombre","Dilan");
        empleadoTres.put("cargo","jefe");
        empleadoTres.put("salario",5000000);

        empleadoCuatro.put("id",4);
        empleadoCuatro.put("nombre","Maria");
        empleadoCuatro.put("cargo","limpieza");
        empleadoCuatro.put("salario",1700000);

        empleadoCinco.put("id",5);
        empleadoCinco.put("nombre","ELma");
        empleadoCinco.put("cargo","cajera");
        empleadoCinco.put("salario",2000000);

        empleados.add(empleadoUno);
        empleados.add(empleadoDos);
        empleados.add(empleadoTres);
        empleados.add(empleadoCuatro);
        empleados.add(empleadoCinco);

        System.out.println(empleados);

        ArrayList<HashMap<String,Object>> productos= new ArrayList<>();

        HashMap<String,Object> productoUno =new HashMap<>();
        HashMap<String,Object> productoDos =new HashMap<>();
        HashMap<String,Object> productoTres =new HashMap<>();
        HashMap<String,Object> productoCuatro =new HashMap<>();
        HashMap<String,Object> productoCinco =new HashMap<>();

        productoUno.put("id",1);
        productoUno.put("nombre","Arepa");
        productoUno.put("precioUnitario",1000);
        productoUno.put("cantidadEnBodega",20000);

        productoDos.put("id",2);
        productoDos.put("nombre","Tomate");
        productoDos.put("precioUnitario",500);
        productoDos.put("cantidadEnBodega",500);

        productoTres.put("id",3);
        productoTres.put("nombre","Queso");
        productoTres.put("precioUnitario",700);
        productoTres.put("cantidadEnBodega",1400);

        productoCuatro.put("id",4);
        productoCuatro.put("nombre","Aceite");
        productoCuatro.put("precioUnitario",2000);
        productoCuatro.put("cantidadEnBodega",1500);

        productoCinco.put("id",5);
        productoCinco.put("nombre","Mantequilla");
        productoCinco.put("precioUnitario",2500);
        productoCinco.put("cantidadEnBodega",10000);

        productos.add(productoUno);
        productos.add(productoDos);
        productos.add(productoTres);
        productos.add(productoCuatro);
        productos.add(productoCinco);

        System.out.println(productos);




    }
    }
