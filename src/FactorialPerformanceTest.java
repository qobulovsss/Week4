
import java.math.BigInteger;
public class FactorialPerformanceTest {

    public static void main(String[] args) {
        final int FACTORIAL_N = 20;
        final int ITERATIONS = 1_000_000;
        System.out.println("Calculating factorial of " + FACTORIAL_N +
                " for " + ITERATIONS + " iterations");
        System.out.println();
        Stopwatch recursiveWatch = new Stopwatch();

        recursiveWatch.start();
        for (int i = 0; i < ITERATIONS; i++) {
            MathTool.factorialRecursive(FACTORIAL_N);
        }
        recursiveWatch.stop();

        long recursiveTime = recursiveWatch.getElapsedTime();
        System.out.println("Recursive method time: " + recursiveTime + " ms");
        Stopwatch iterativeWatch = new Stopwatch();

        iterativeWatch.start();
        for (int i = 0; i < ITERATIONS; i++) {
            MathTool.factorialIterative(FACTORIAL_N);
        }
        iterativeWatch.stop();

        long iterativeTime = iterativeWatch.getElapsedTime();
        System.out.println("Iterative method time: " + iterativeTime + " ms");
        System.out.println();
        System.out.println("Performance Comparison:");
        System.out.println("  Iterative method is " +
                (recursiveTime - iterativeTime) + " ms faster");
        System.out.println("  Iterative method is approximately " +
                String.format("%.2f", (double)recursiveTime / iterativeTime) +
                " times faster");
        BigInteger recursiveResult = MathTool.factorialRecursive(FACTORIAL_N);
        BigInteger iterativeResult = MathTool.factorialIterative(FACTORIAL_N);

        System.out.println();
        System.out.println("Verification:");
        System.out.println("  Factorial of " + FACTORIAL_N + " = " + recursiveResult);
        System.out.println("  Methods produce " +
                (recursiveResult.equals(iterativeResult) ? "the same" : "different") +
                " result");
    }
}
