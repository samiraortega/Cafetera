package Cafetera;

public class Main {
    public static void main(String[] args) {

        Cafetera caf = new Cafetera();




        System.out.println("\n");
        System.out.println("-----  ESTADO INICIAL  -----");
        caf.mostrarInfo();
        System.out.println("\n");
        caf.llenarInsumos(190,900,450);
        caf.mostrarInfo();
        System.out.println("\n");
        caf.hacerLatte(4,5,46);
        System.out.println("\n");
        caf.encender();
        System.out.println("\n");
        caf.hacerLatte(50,340,34);
        System.out.println("\n");
        caf.recetario();
        System.out.println("\n");
        caf.hacerLatte(10,30,180);
        caf.mostrarInfo();
        caf.hacerCafe(10,30);
        caf.mostrarInfo();
        caf.hacerCapuchino(10,30,60);
        caf.mostrarInfo();
        caf.apagar();



    }}
