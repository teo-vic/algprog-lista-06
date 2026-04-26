import java.util.Scanner;

public class Notasmedia {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        double [] notas = new double[4];
        double media , soma = 0;

        System.out.println("digite as 4 notas");
        notas[0] = sc.nextDouble();
        notas[1] = sc.nextDouble();
        notas[2] = sc.nextDouble();
        notas[3] = sc.nextDouble();

        System.out.println("================");
        System.out.println(" as notas são:");
        for (double d : notas) {
            System.out.println(d);
        }

        System.out.println("=================");
        System.out.println(" sua média é:");
        for (double d : notas) {
            soma += d;
        }
        media = soma / 4;
        System.out.println(media);

      sc.close();

    }
}
