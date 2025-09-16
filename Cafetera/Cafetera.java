package Cafetera;

public class Cafetera {
    private String marca = "Melita";
    private int capacidadMAXAgua = 1000;
    private int capacidadMAXCafe = 200;
    private int capacidadMAXLeche = 500;
    private int cantidadCafe;
    private int cantidadAgua;
    private int cantidadLeche;
    private boolean encendida;

    public Cafetera() {
        this.cantidadCafe = 0;
        this.cantidadAgua = 0;
        this.cantidadLeche = 0;
        this.encendida = false;
    }

    public void encender() {
        if (encendida == false) {
            encendida = true;
            System.out.println("CAFETERA ENCENDIDA");
        } else {
            System.out.println("La cafetera ya estaba encendida");
        }
    }

    public void apagar() {
        if (encendida == true) {
            encendida = false;
            System.out.println("CAFETERA APAGADA");
        } else {
            System.out.println("La cafetera ya estaba apagada");
        }
    }

    public void llenarInsumos(int cafeGramos, int aguaMl, int lecheMl) {
        if (encendida == true) {
            System.out.println("----LA CAFETERA TIENE QUE ESTAR APAGADA----");
            return;
        }
        if (cafeGramos > 0 && cafeGramos < 200 && aguaMl > 0 && aguaMl < 1000 && lecheMl > 0 && lecheMl < 500){
                cantidadCafe = cafeGramos + cantidadCafe;
            cantidadAgua = aguaMl + cantidadAgua;
            cantidadLeche = lecheMl + cantidadLeche;

            System.out.println("la cafetera fue abastecida");
        } else {
            System.out.println("No puedes pasarte de la capacidad maxima");
        }
    }

    public void hacerCafe(int cafe, int agua) {
        if (encendida == false) {
            System.out.println("TIENES QUE ENCENDER LA CAFETERA");
            return;
        }

        if (cafe == 10 && agua == 30 && cafe >= 10 && agua >= 30) {
            System.out.println("------   Se preparo el cafe :)   ------");
            cantidadCafe = cantidadCafe - cafe;
            cantidadAgua = cantidadAgua - agua;
        } else {
            System.out.println("---- Esas no son las cantidades correctas para hacer un Cafe, consulta el recetario ---- ");
        }
    }

    public void hacerLatte(int cafe, int agua, int leche) {
        if (encendida == false) {
            System.out.println("TIENES QUE ENCENDER LA CAFETERA");
            return;
        }
        if (cafe <= 10 && cafe > 0 && agua <= 30 && agua > 0 && leche <= 180 && leche > 0){
            System.out.println("----   Se preparo el Latte :)   ----");
            cantidadCafe = cantidadCafe - cafe;
            cantidadLeche = cantidadLeche - leche;
            cantidadAgua = cantidadAgua - agua;
        } else {
                System.out.println("---- Esas no son las cantidades correctas para hacer un Latte, consulta el recetario ---- ");

        }
    }

    public void hacerCapuchino(int cafe, int agua, int leche) {
        if (encendida == false) {
            System.out.println("TIENES QUE ENCENDER LA CAFETERA");
            return;
        }
        if (cafe <= 10 && cafe > 0 && agua <= 30 && agua > 0 && leche <= 60 && leche > 0) {
            System.out.println("----   Se preparo el Capuchino :)   ----");
            cantidadCafe = cantidadCafe - cafe;
            cantidadLeche = cantidadLeche - leche;
            cantidadAgua = cantidadAgua - agua;
        } else {
            System.out.println("---- Esas no son las cantidades correctas para hacer un Capuchino, consulta el recetario ---- ");

        }
    }

    public void mostrarInfo() {
        System.out.println("  ");
        System.out.println("---ESTADO DE LA CAFETERA---");
        System.out.println("1.Marca: " + marca);
        System.out.println("2.Cafe: " + cantidadCafe + "/200 gramos");
        System.out.println("3.Agua: " + cantidadAgua + "/1000 mililitros");
        System.out.println("4.Leche: " + cantidadLeche + "/500 mililitros");
        System.out.println("5.Estado: " + encendida);
        System.out.println("--------------------------");
        System.out.println("  ");
    }

    public void recetario() {
        System.out.println("Recetario de Bebidas");
        System.out.println("Café Espresso");
        System.out.println(" - Café: 10 gramos");
        System.out.println(" - Agua: 30 ml");
        System.out.println(" - Leche: ---");
        System.out.println("Capuchino");
        System.out.println(" - Café: 10 gramos");
        System.out.println(" - Agua: 30 ml");
        System.out.println(" - Leche: 60 ml");
        System.out.println("Latte");
        System.out.println(" - Café: 10 gramos");
        System.out.println(" - Agua: 30 ml");
        System.out.println(" - Leche: 180 ml");
    }
}
