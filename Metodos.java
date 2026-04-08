import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    Scanner sc = new Scanner(System.in);

    // 🔹 Llenar vector (AHORA AQUÍ ✅)
    public void llenarVector(Vector v) {
        int[] datos = v.getDatos();

        for (int i = 0; i < datos.length; i++) {
            System.out.print("Ingrese valor en posición " + i + ": ");
            int num = sc.nextInt();
            v.setDato(i, num);
        }
    }

    // 🔹 Factorial
    public int factorial(int num) {
        int fact = 1;

        for (int i = 1; i <= num; i++) {
            fact *= i;
        }

        return fact;
    }

    // 🔹 Pasar a pila
    public Stack<Integer> factorialEnPila(Vector v) {
        Stack<Integer> pila = new Stack<>();

        int[] datos = v.getDatos();

        for (int i = 0; i < datos.length; i++) {
            pila.push(factorial(datos[i]));
        }

        return pila;
    }

    // 🔹 Mostrar
    public void mostrar(Stack<Integer> pila) {
        System.out.println("Pila de factoriales: " + pila);
    }
}