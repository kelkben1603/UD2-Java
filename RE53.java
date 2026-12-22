public class RE53 {

    public static void main(String[] args) {
        double a = 2, b = 3, c = 4, d = 5, e = 6, f = 7, g = 8, h = 9, j = 10;
        double m = 11, n = 12, p = 13, q = 14, r = 15, s = 16, x = 17, y = 18;

        // a) (3 / 2) + (4 / 3)
        double resA = 3 / 2 + 4 / 3;

        // b) 1 / (x - 5) - (3xy / 4)
        double resB = 1 / (x - 5) - 3 * x * y / 4;

        // c) (1 / 2) + 7
        double resC = 1 / 2 + 7;

        // d) 7 + (1 / 2)
        double resD = 7 + 1 / 2;

        // e) (a^2 / (b - c)) + ((d - e) / (f - (g * h / j)))
        double resE = a * a / (b - c) + (d - e) / (f - g * h / j);

        // f) (m / n) + p
        double resF = m / n + p;

        // g) m + (n / (p - q))
        double resG = m + n / (p - q);

        // h) (a^2 / b^2) + (c^2 / d^2)
        double resH = a * a / (b * b) + c * c / (d * d);

        // i) (m + n / p) / (q - r / s)
        double resI = (m + n / p) / (q - r / s);

        // j) (3a + b) / (c - (d + 5e) / (f + g / (2h)))
        double resJ = (3 * a + b) / (c - (d + 5 * e) / (f + g / (2 * h)));

        // k) (a^2 + 2ab + b^2) / ((1 / x^2) + 2)
        double resK = (a * a + 2 * a * b + b * b) / (1 / (x * x) + 2);
    }
}