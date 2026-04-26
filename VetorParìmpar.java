import java.util.Scanner;

public class VetorParìmpar {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int [] uni = new int[20];
    int [] par = new int[20];
    int [] impar = new int[20];
    int k = 0, j = 0;

    System.out.println("digite 20 números");
     
    for(int i = 0; i < uni.length; i++){
        uni[i] = sc.nextInt();
    }
    
    for(int i = 0; i < uni.length;i++){
        if(uni[i] % 2 == 0){
            par[k] = uni[i];
            k++;
        }else{
            impar[j] = uni[i];
            j++;
        }
    }
    
    
    //print uni 
    System.out.println("\nvetor universal: ");
    for (int i : uni ) {
        System.out.print(i + ", ");
    }

    //print par
    System.out.println("\nvetor dos pares: ");
    for (int i : par) {
        System.out.print(i+ ", ");
    }
    
    //print ímpar
    System.out.println("\nvetor dos ímpares: ");
    for (int i : impar){
        System.out.print(i + ", ");
    }
    
    sc.close();
  } 
}