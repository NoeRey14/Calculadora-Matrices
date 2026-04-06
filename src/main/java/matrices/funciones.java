package matrices;

import javax.swing.JOptionPane;

public class funciones {

    private String aFraccion(double val) {
    // 1. Si el número es entero (o muy cercano por error de coma flotante)
    if (Math.abs(val - Math.round(val)) < 0.000001) {
        return String.valueOf((long) Math.round(val));
    }

    // 2. Algoritmo de fracciones continuas para decimales
    double epsilon = 0.00001; 
    double n = val;
    long h1 = 1, h2 = 0, k1 = 0, k2 = 1;
    double b = val;
    
    // Evitar bucles infinitos con valores extraños o cero
    int iteraciones = 0;
    while (Math.abs(val - (double) h1 / k1) > Math.abs(val) * epsilon && iteraciones < 15) {
        long a = (long) Math.floor(b);
        long auxH = h1; h1 = a * h1 + h2; h2 = auxH;
        long auxK = k1; k1 = a * k1 + k2; k2 = auxK;
        
        // Si el denominador se vuelve cero o b es entero, salimos
        if (Math.abs(b - a) < 1e-10) break;
        
        b = 1 / (b - a);
        iteraciones++;
    }

    // 3. Verificación final: si el denominador es 1, devolver solo el numerador
    if (k1 == 1) return String.valueOf(h1);
    
    return h1 + "/" + k1;
}

    public String obtenerResultadoCramer2x2(double a1, double b1, double a2, double b2, double max1, double max2, double sol1, double sol2) {
        double determinante = (a1 * b2) - (b1 * a2);
        StringBuilder sb = new StringBuilder();

        if (determinante != 0) {
            double X1 = ((sol1 * b2) - (sol2 * a2)) / determinante; 
            double X2 = ((a1 * sol2) - (sol1 * b1)) / determinante;
            double max = (max1 * X1) + (max2 * X2);

            sb.append(" ══════════════════════════════\n");
            sb.append("     ANÁLISIS DE MATRIZ 2x2     \n");
            sb.append(" ══════════════════════════════\n\n");
            sb.append(String.format(" ▸ Determinante:  %.2f\n", determinante));
            sb.append(" ────────────────────────────────\n");
            sb.append(String.format(" ▸ X1 = %-10s (%.2f)\n", aFraccion(X1), X1));
            sb.append(String.format(" ▸ X2 = %-10s (%.2f)\n", aFraccion(X2), X2));
            sb.append(" ────────────────────────────────\n");
            sb.append(String.format("  GANANCIA MÁXIMA:  %.2f\n", max));
        } else {
            sb.append(" ERROR: Determinante es 0.\n El sistema no tiene solución única.");
        }
        return sb.toString();
    }

    public String cramer3x3S(double a1, double a2, double a3, double b1, double b2, double b3, double c1, double c2, double c3, 
                             double maxX1, double maxX2, double maxX3, double sol1, double sol2, double sol3) {
        
        StringBuilder sg = new StringBuilder();
        // Corrección de la fórmula de Sarrus (Determinante 3x3)
        double determinante = ((a1*b2*c3)+(b1*c2*a3)+(c1*a2*b3)-((b1*a2*c3)+(a1*c2*b3)+(c1*b2*a3)));

        if (determinante != 0) {
            // Fórmulas para X1, X2, X3 usando Sarrus
            double detX1 = ((sol1*b2*c3)+(sol2*c2*a3)+(sol3*a2*b3)-((sol3*b2*a3)+(sol2*a2*c3)+(sol1*c2*b3)));
            double detX2 = ((a1*sol2*c3)+(b1*sol3*a3)+(c1*sol1*b3)-((c1*sol2*a3)+(b1*sol1*c3)+(a1*sol3*b3)));
            double detX3 = ((a1*b2*sol3)+(b1*c2*sol1)+(c1*a2*sol2)-((c1*b2*sol1)+(b1*a2*sol3)+(a1*c2*sol2)));

            double X1 = detX1 / determinante;
            double X2 = detX2 / determinante;
            double X3 = detX3 / determinante;
            double max = (maxX1 * X1) + (maxX2 * X2) + (maxX3 * X3);

            sg.append(" ══════════════════════════════\n");
            sg.append("     ANÁLISIS DE MATRIZ 3x3     \n");
            sg.append(" ══════════════════════════════\n\n");
            sg.append(String.format(" ▸ Determinante :  %.2f\n", determinante));
            sg.append(" ────────────────────────────────\n");
            sg.append(String.format(" ▸ X1 = %-10s (%.2f)\n", aFraccion(X1), X1));
            sg.append(String.format(" ▸ X2 = %-10s (%.2f)\n", aFraccion(X2), X2));
            sg.append(String.format(" ▸ X3 = %-10s (%.2f)\n", aFraccion(X3), X3));
            sg.append(" ────────────────────────────────\n");
            sg.append(String.format(" GANANCIA MÁXIMA:  %.2f\n", max));
        } else {
            sg.append(" ERROR: El sistema es\n inconsistente (Det = 0).");
        }
        return sg.toString();
    }
}