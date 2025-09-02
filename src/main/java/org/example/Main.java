package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        String nombre;
        String direccion;
        String ciudad;
        Integer estratoSocioEconomico;
        Integer telefono;
        Integer numeroDeContrato;

        String verde="\u001B[32m";

        System.out.println(verde+"¿Cual es tu nombre? 👩");
        nombre=leerTeclado.nextLine();

        System.out.println(verde+"¿Cual es tu direccion? 💒");
        direccion=leerTeclado.nextLine();

        System.out.println(verde+"¿Cual es tu ciudad actual? 🌍");
        ciudad=leerTeclado.nextLine();

        System.out.println(verde+"¿Cual es tu numero de telefono? 📞");
        telefono=leerTeclado.nextInt();

        System.out.println(verde+"¿Cual es tu estrato socio economico? 🤑");
        estratoSocioEconomico=leerTeclado.nextInt();

        System.out.println(verde+"¿Cual es tu numero de contrato? 😁");
        numeroDeContrato=leerTeclado.nextInt();

        if (estratoSocioEconomico==1){
            System.out.println("Felicidades tienes el 50% de descuesto 🎉");
        }
        else if (estratoSocioEconomico==2) {
            System.out.println("Felicidades tienes el 25% de descuento 🎊");
        }
        else if (estratoSocioEconomico==3) {
            System.out.println("Felicidades tienes el 10% de descuento 🎇");
        }
        else {
            System.out.println("Lo sentimos no tienes ningun descuento 😥");
        }


    }
    }
