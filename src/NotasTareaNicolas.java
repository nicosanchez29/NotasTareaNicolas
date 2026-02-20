import javax.swing.JOptionPane;

public class NotasTareaNicolas {


    public static double[] notas = new double[5];

    public static void main(String[] args) {

        cargarNotas(notas);
        double nota = ingresarNota("Ingrese la nota del estudiante: ");
        double promedio = calcularPromedio(notas);
        double mayor = encontrarNotaMayor(notas);
        double menor = encontrarNotaMenor(notas);
        ordenarNotas(notas);
        resumen(notas, promedio, mayor, menor);
        notasGanadas(notas);
    }


    //      MÉTODOS        //

    /**
     * LLena el arreglo con las notas ingresadas por el usuario
     * @param notas
     */
    public static void cargarNotas (double[]notas){
        for (int i = 0; i < notas.length; i++) {
            notas[i] = ingresarNota("Ingrese la nota del estudiante " + (i + 1) + ": ");
        }
    }

    /**
     * Solicita al usuario ingresar la nota
     * @param mensaje Ingrese la nota del estudiante :
     * @return la nota ingresada por el estudiante
     */
    public static double ingresarNota(String mensaje) {
        String input = JOptionPane.showInputDialog( null,"Ingrese la nota del estuidante:");
        double nota = Double.parseDouble(input);
        return nota;
    }

    /**
     * Calcula el promedio del estudiante
     * @param notas
     * @return promedio
     */
    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        int contador = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
            contador++;
        }
        double promedio = suma / contador;
        return promedio;
    }


    /**
     * Encuentra la nota mayor del estudiante
     * @param notas
     * @return nota mayor
     */
    public static double encontrarNotaMayor(double[] notas) {
        double mayor = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }
        return mayor;
    }


    /**
     * Encuentra la nota menor del estudiante
     * @param notas
     * @return nota menor
     */
    public static double encontrarNotaMenor(double[] notas) {
        double menor = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }
        return menor;
    }


    /**
     * Ordena las notas en metodo borbuja
     * @param notas
     */
    public static void ordenarNotas(double[] notas) {
        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double temp = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = temp;
                }
            }
        }
    }


    /**
     * Resume toda la información
     * @param notas
     * @param promedio
     * @param mayor
     * @param menor
     */
    public static void resumen(double[] notas, double promedio, double mayor, double menor) {
        System.out.println("Resumen de notas:");
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota mayor: " + mayor);
        System.out.println("Nota menor: " + menor);
    }

    /**
     *Da la cantidad de notas ganadas
     * @param notas
     */
    public static void notasGanadas(double[] notas) {
        int contadorGanadas = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 3.0) {
                contadorGanadas++;
            }
        }
        System.out.println("Cantidad de notas ganadas: " + contadorGanadas);
    }
}
