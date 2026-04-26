import java.util.Scanner;

public class Vetor10consoante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char [] vetor = new char[10];
        int contador = 0; 
        System.out.println("digite 10 letras");
        
        for(int i = 0; i < vetor.length; i++){
            vetor[i] = sc.next().charAt(0);
        }

        for(int i = 0; i < vetor.length; i++){
            if(vetor[i] != 'a' && vetor[i] != 'e' && vetor[i] != 'i' && vetor[i] != 'o' && vetor[i] != 'u'){
                contador++;
            }
        }

        System.out.println("foram " + contador + " consoantes");
        
        sc.close();

    }
}
