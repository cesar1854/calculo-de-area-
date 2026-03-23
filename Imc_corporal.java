
import java.util.Scanner;
public class Imc_corporal {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su peso en kg: ");
        double peso = scanner.nextDouble();
        System.out.println("Ingrese su altura en metros: ");
        double altura = scanner.nextDouble();
        double imc = peso / (altura * altura);
        System.out.println(" su (IMC) es: " + imc);
    
       } 
    }


