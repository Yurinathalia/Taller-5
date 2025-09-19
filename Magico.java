import java.util.Scanner;

public class Magico {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite más de tres números separados por coma: ");
        String linea = scanner.nextLine();

        String[] partes = linea.split(",");

        int[] numeros = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i].trim());
        }

        int resultado = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Número " + (i+1) + ": " + numeros[i]);
            resultado += numeros[i];
        }
        System.out.println("El resultado de la suma es: " + resultado);

        int numeroMagico = calcularSumaDigitos(resultado);
        System.out.println("El número mágico es: " + numeroMagico);

        scanner.close();
    }

    public static int calcularSumaDigitos(int n) {
        while (n >= 10) { 
            int suma = 0;
            while (n > 0) {
                suma += n % 10; 
                n /= 10;        
            }
            n = suma;
        }
        return n;
    }
}
