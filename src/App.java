// Bruno Batista
// RA: 1261948820

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        int num1;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro: ");
        num1 = scanner.nextInt();

        if (num1 % 2 == 0) { System.out.printf(num1 + " é par!");
            
        }

        else 
            System.out.printf(num1 +  " é impar.");

        scanner.close();





    }
}
