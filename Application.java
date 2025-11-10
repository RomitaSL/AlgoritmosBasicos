import clases.Algoritmos;

public class Application {
    public static void main(String[] args){
        System.out.println("--------Funcionamiento Metodo esPar()-------");
        System.out.println("El 4 es par: " + Algoritmos.esPar(4));
        System.out.println("El 7 es par: " + Algoritmos.esPar(7));

        System.out.println("--------Funcionamiento Metodo esPrimo()-------");
        System.out.println("El 1 es primo: " + Algoritmos.esPrimo(1));
        System.out.println("El 7 es primo: " + Algoritmos.esPrimo(7));

        System.out.println("--------Funcionamiento Metodo stringEnReversa()-------");
        System.out.println("Reversa de la palabra Hola: " + Algoritmos.stringEnReversa("Hola"));

        System.out.println("--------Funcionamiento Metodo esPalindromo()-------");
        System.out.println("La palabra Ala es un palindromo: " + Algoritmos.esPalindromo("Ala"));
        System.out.println("La palabra Flor es un palindromo: " + Algoritmos.esPalindromo("Flor"));

        System.out.println("--------Funcionamiento Metodo secuenciaFizzFuzz-------");
        System.out.println("Secuencia FizzFuzz n=15:");
        Algoritmos.secuenciaFizzFuzz(15);
    }
    
}
