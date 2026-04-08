import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese tamaño del vector: ");
        int n = sc.nextInt();

        Vector v = new Vector(n);

        Metodos m = new Metodos();

        m.llenarVector(v); // 👈 ahora aquí

        Stack<Integer> pila = m.factorialEnPila(v);

        m.mostrar(pila);

        sc.close();
    }
}