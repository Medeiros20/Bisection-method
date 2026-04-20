import java.util.Scanner;

public class Main{

    // Defines the function f(x) = exp(-x) - x
    public static double f(double x) {
        return Math.exp(-x) - x;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Data Input for problem
        System.out.println("Entre com a, b, TOL:");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double tol = scanner.nextDouble();

        int k = 0;
        double xPost = 0;
        double xAnt = 0;
        boolean keepGoing = false;

        // Checks if there is a root in the interval [a, b]
        if (f(a) * f(b) < 0) {
            keepGoing = true;
        }

        // Principal Loop (While keepGoing = V do)
        while (keepGoing) {
            k = k + 1;
            xPost = (a + b) / 2.0;
            double m = f(xPost);

            // update the range limits
            if (f(a) * m < 0) {
                b = xPost;
            } else if (m * f(b) < 0) {
                a = xPost;
            }

            // stopping criteria
            if (k == 1) {
                keepGoing = true;
            } else {
                double erro = Math.abs(xPost - xAnt);
                if (erro <= tol) {
                    keepGoing = false;
                } else {
                    keepGoing = true;
                }
            }

            // Save the current value for the next iteration.
            xAnt = xPost;
        }

        // Result
        System.out.printf("Square root: %.4f", xPost);

        scanner.close();
    }
}