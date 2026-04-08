public class Vector {
    private int[] datos;

    public Vector(int n) {
        datos = new int[n];
    }

    public int[] getDatos() {
        return datos;
    }

    public void setDato(int pos, int valor) {
        datos[pos] = valor;
    }
}