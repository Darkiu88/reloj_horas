package com.mycompany.reloj_horas;

import java.util.Scanner;

/**
 *
 * @author darkiu
 */
public class Reloj_horas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ent, sal;

        System.out.println("Entrada de horas del lunes en formato 24 horas");
        ent = sc.nextInt();

        System.out.println("saliste a las? en formato 24 horas");
        sal = sc.nextInt();

        int dia = (ent - sal + 24) %24;
        int sem = (0 + dia);
        System.out.println("Entrada de horas del martes en formato 24 horas");
        ent = sc.nextInt();

        System.out.println("Saliste a las? en formato 24 horas");
        sal = sc.nextInt();

        dia = (ent - sal + 24) %24;
        sem = (sem + dia);
        System.out.println("Entrada de horas del miercoles en formato 24 horas");
        ent = sc.nextInt();
        System.out.println("Saliste a las? en formato 24 horas");
        sal = sc.nextInt();

        dia = (ent - sal + 24) %24;
        sem = (sem + dia);
        System.out.println("Entrada de horas del jueves en formato 24 horas");
        ent = sc.nextInt();
        System.out.println("Saliste a las? en formato 24 horas");
        sal = sc.nextInt();
        dia = (ent - sal + 24) %24;
        sem = (sem + dia);
        System.out.println("Entrada de horas del viernes en formato 24 horas");
        ent = sc.nextInt();
        System.out.println("Saliste a las? en formato 24 horas");
        sal = sc.nextInt();
        dia = (ent - sal + 24) %24;
        sem = (sem + dia);
        System.out.println("Horas trabajadas en la semana: " + sem * 30);
    }
}
