/*
 * Course: CSC1120
 * Spring 2024
 * Lab 7
 * Name: Kaiden Pollesch
 * Created: 2024/02/21
 */
package polleschk;


/**
 * Class the holds and contains the main method
 */
public class Benchmarker {
    private static final int NUMBER_OF_ARGUMENTS = 5;
    public static void main(String[] args) {
        if (args.length != NUMBER_OF_ARGUMENTS || args[0].equalsIgnoreCase("--help")) {
            System.out.println(ListBenchmark.getHelp());
            return;
        }

        String listType = args[0];
        String operation = args[1];
        int size = Integer.parseInt(args[2]);
        int multiplier = Integer.parseInt(args[3]);
        int numberOfTests = Integer.parseInt(args[4]);

        long[] results = ListBenchmark.runBenchmarks(
                listType, operation, size, multiplier, numberOfTests);
        System.out.println(listType);
        System.out.println(operation);
        System.out.println(size);
        System.out.println(multiplier);
        System.out.println(numberOfTests);
        for (long result : results) {
            System.out.printf("%,d ns\t", result);
        }
    }
}
