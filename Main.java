package Ajuste_de_Funciones;

public class Main {
    public static void main(String[] args) {
        // Datos de prueba: relacion positiva con dispersion moderada.
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {2, 3, 5, 4, 6};

        double[] resultados = RegresionLineal.calcularMinimosCuadrados(x, y);

        double beta0 = resultados[0];
        double beta1 = resultados[1];

        double xNuevo = 6.0;
        double estimacion = RegresionLineal.predecir(beta0, beta1, xNuevo);

        System.out.printf("Prediccion para X = %.1f: Y = %.4f%n", xNuevo, estimacion);
    }
}
