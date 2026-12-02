import java.util.ArrayList;
import java.util.List;

/**
 * Paso a código de las tres prácticas diseñadas a mano en el Hito 1 (30-sep-2026).
 * Cada método es la traducción directa de su pseudocódigo.
 * Ejecutar: java PracticasHito1.java
 */
public class PracticasHito1 {

    // ---------- Práctica 1: clasificador de consumo eléctrico (if / else) ----------
    public static String clasificarConsumo(double consumo) {
        if (Double.isNaN(consumo) || consumo < 0) {
            return "Dato inválido: el consumo no puede ser negativo";
        }
        if (consumo < 100) {
            return "Rango inicial";
        } else if (consumo <= 250) {
            return "Rango intermedio";
        } else {
            return "Rango elevado";
        }
    }

    // ---------- Práctica 2: secuencia de múltiplos (for) ----------
    public static List<Integer> secuenciaMultiplos(int base, int cantidad) {
        if (cantidad < 1) {
            throw new IllegalArgumentException("La cantidad de términos debe ser al menos 1");
        }
        List<Integer> resultado = new ArrayList<>();
        for (int contador = 1; contador <= cantidad; contador++) {
            resultado.add(base * contador);
        }
        return resultado;
    }

    // ---------- Práctica 3: registro de temperaturas (validación + ciclo) ----------
    public static final double TMIN = 0;
    public static final double TMAX = 40;
    public static final double REF = 25;

    public record ResumenTemperaturas(int aceptados, int rechazados, double promedio, int sobreRef) {
        public String texto() {
            if (aceptados == 0) {
                return "No hay registros válidos";
            }
            return "Promedio: " + promedio + " | Sobre la referencia: " + sobreRef
                    + " | Rechazados: " + rechazados;
        }
    }

    public static ResumenTemperaturas registrarTemperaturas(double[] datos) {
        double suma = 0;
        int aceptados = 0, sobreRef = 0, rechazados = 0;
        for (int i = 0; i < datos.length; i++) {
            double temp = datos[i];
            if (temp >= TMIN && temp <= TMAX) {
                suma += temp;
                aceptados++;
                if (temp > REF) {
                    sobreRef++;
                }
            } else {
                rechazados++;
            }
        }
        double promedio = aceptados > 0 ? suma / aceptados : 0;
        return new ResumenTemperaturas(aceptados, rechazados, promedio, sobreRef);
    }

    // ---------- Comprobación esperado vs. obtenido ----------
    static int pasan = 0, total = 0;

    static void verificar(String caso, String esperado, String obtenido) {
        total++;
        boolean ok = esperado.equals(obtenido);
        if (ok) pasan++;
        System.out.printf("%-5s %-6s esperado=[%s] obtenido=[%s]%n", caso, ok ? "PASA" : "FALLA", esperado, obtenido);
    }

    public static void main(String[] args) {
        verificar("P1-A", "Rango inicial", clasificarConsumo(75));
        verificar("P1-B", "Rango intermedio", clasificarConsumo(180));
        verificar("P1-C", "Rango elevado", clasificarConsumo(320));
        verificar("P1-D", "Rango intermedio", clasificarConsumo(100));
        verificar("P1-E", "Rango intermedio", clasificarConsumo(250));
        verificar("P1-F", "Rango inicial", clasificarConsumo(99.9));
        verificar("P1-G", "Rango elevado", clasificarConsumo(250.1));
        verificar("P1-H", "Dato inválido: el consumo no puede ser negativo", clasificarConsumo(-5));

        verificar("P2-A", "[7, 14, 21, 28]", secuenciaMultiplos(7, 4).toString());
        verificar("P2-B", "[5]", secuenciaMultiplos(5, 1).toString());
        verificar("P2-C", "[-3, -6, -9]", secuenciaMultiplos(-3, 3).toString());
        String err;
        try {
            secuenciaMultiplos(4, 0);
            err = "sin error";
        } catch (IllegalArgumentException e) {
            err = e.getMessage();
        }
        verificar("P2-D", "La cantidad de términos debe ser al menos 1", err);

        verificar("P3-1", "20.0/0/0", resumen(registrarTemperaturas(new double[]{18, 20, 22})));
        verificar("P3-2", "15.5/0/1", resumen(registrarTemperaturas(new double[]{10, -4, 21})));
        verificar("P3-3", "27.0/2/0", resumen(registrarTemperaturas(new double[]{25, 27, 29})));
        verificar("P3-4", "20.0/1/0", resumen(registrarTemperaturas(new double[]{0, 40})));
        verificar("P3-5", "No hay registros válidos", registrarTemperaturas(new double[]{-1, 41}).texto());

        System.out.println("\nResultado: " + total + " casos ejecutados, " + pasan + " correctos.");
    }

    // promedio/sobreRef/rechazados
    static String resumen(ResumenTemperaturas r) {
        return r.promedio() + "/" + r.sobreRef() + "/" + r.rechazados();
    }
}
