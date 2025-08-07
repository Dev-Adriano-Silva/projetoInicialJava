//condicionais

import java.util.Random;
import java.util.Scanner;

// senha simples
//public class estruturaDeRepeticao {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//
//        System.out.println("digite a senha");
//        int senha = sc.nextInt();
//
//        while (senha != 123 ){
//            System.out.println("errou");
//            senha = sc.nextInt();
//        }
//
//        }
//    }

//Contador crescente

//public class estruturaDeRepeticao {
//    public static void main(String[] args) {
//        int numero = 1;
//        while (numero<=10){
//            System.out.println(numero);
//            numero++;
//        }
//
//        }
//    }

//3 jogo de adivinhacao

//public class estruturaDeRepeticao {
//    public static void main(String[] args) {
//        int numeroSecreto = new Random().nextInt(100) +1;
//    }
//}


import java.util.Random;
import java.util.Scanner;

//public class estruturaDeRepeticao{
//    public static void main(String[] args) {
//        int numeroSecreto = new Random().nextInt(100) + 1;
//        Scanner entrada = new Scanner(System.in);
//        int palpite, tentativas = 0;
//
//        System.out.println("Adivinhe o número entre 1 e 100:");
//
//        do {
//            System.out.print("Seu palpite: ");
//            palpite = entrada.nextInt();
//            tentativas++;
//
//            if (palpite < numeroSecreto) {
//                System.out.println("É MAIOR!");
//            } else if (palpite > numeroSecreto) {
//                System.out.println("É MENOR!");
//            } else {
//                System.out.println("Acertou! Tentativas: " + tentativas);
//            }
//        } while (palpite != numeroSecreto);
//
//        entrada.close();
//    }
//}
