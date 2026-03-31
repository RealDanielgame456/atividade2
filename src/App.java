import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);


        System.out.print("Lado A: ");
        int a = scan.nextInt();

        System.out.print("Lado B: ");
        int b = scan.nextInt();

        System.out.print("Lado C: ");
        int c = scan.nextInt();


        if (a == b && b == c) {
            System.out.println("Triângulo Equilátero.");
        } else if ((a == b) && (a != c) || (a != b) && (b == c)) {
            System.out.println("Triângulo Isósceles.");
        } else {
            System.out.println("Triângulo Escaleno.");
        }

        scan.close();
    }
}


    
    
    
