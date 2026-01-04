package ma.projet.sonar;

/**
 * Calculatrice simple pour démonstration d'analyse de code.
 */
public class Calculator {

    /**
     * Additionne deux nombres.
     * @param a premier nombre
     * @param b second nombre
     * @return la somme
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Soustrait deux nombres.
     * @param a premier nombre
     * @param b second nombre (à soustraire)
     * @return la différence
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplie deux nombres.
     * @param a premier nombre
     * @param b second nombre
     * @return le produit
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divise deux nombres.
     * @param a numérateur
     * @param b dénominateur
     * @return le quotient
     * @throws IllegalArgumentException si b est 0
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return (double) a / b;
    }
}
