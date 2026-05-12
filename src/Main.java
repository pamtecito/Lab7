import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        String region;
        String epicentro;
        float magnitud;
        int opcion = 0;

        Sismo s = null;


        do {
            System.out.println("1. Ingresar un sismo.");
            System.out.println("2. Listar sismos.");
            System.out.println("3. Salir.");
            opcion  = sc.nextInt();

            switch (opcion){
                case 1 -> {
                   try {
                       System.out.println("Ingrese la region ☺: ");
                       region = sc.next();
                       System.out.println("Ingrese el epicentro ☺: ");
                       epicentro = sc.next();

                       if (region == null || epicentro == null) {
                           throw new SismoInvalidoException("Datos invalidos.");
                       }
                       System.out.println("Ingrese la magnitud (ej: 5,7) ☺: ");
                       String entradaMagnitud = sc.next();

                       try {
                           magnitud = Float.parseFloat(entradaMagnitud.replace(",", "."));
                       } catch (NumberFormatException e) {

                           throw new SismoInvalidoException("La magnitud '" + entradaMagnitud + "' no es un número decimal válido.");
                       }

                        s = new Sismo(region, epicentro, magnitud);
                        s.addSismo(s);

                   }catch(SismoInvalidoException e) {
                       System.out.println("ERROR" + e.getMessage());
                   }
                }
                case 2 -> {
                    s.listSismos();
                }
            }

        }while (opcion != 3);
    }
}
