package clases;

public class Algoritmos {

    //Método estático esPar()
    public static boolean esPar(int numero){
        return numero % 2 == 0;
    }
    
    //Método estático esPrimo()
    public static boolean esPrimo(int numero){
        if(numero <= 1){
            return false;
        }

        for(int i = 2; i < numero; i++){
            if (numero % i == 0) {
                return false;                
            }
        }
        return true;
    }

    //Método estático stringEnReversa()
    public static String stringEnReversa(String palabra){
        String palabraReves = "";
        for(int j = palabra.length()-1; j >= 0; j--){
            palabraReves += palabra.charAt(j);
        }
        return palabraReves;
    }

    //Método estático esPalindromo()
    public static boolean esPalindromo(String palabra){
        String palabraReves = "";
        for(int j = palabra.length()-1; j >= 0; j--){
            palabraReves += palabra.charAt(j);
        }
        return palabra.equalsIgnoreCase(palabraReves);
    }

    //Método estático secuenciaFizzFuzz()
    public static void secuenciaFizzFuzz(int numero){
        String resultado = "";
        for(int i = 1; i <= numero; i++){
            if(i % 3 == 0 && i % 5 == 0){
                resultado+= "FizzBuzz ";
            }else if (i % 3 == 0) {
                resultado+= "Fizz ";
            }else if(i % 5 == 0){
                resultado+= "Buzz ";
            }else{
                resultado+= i + " ";
            }
        }
        System.out.println(resultado);
    }
}