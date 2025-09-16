/*
 * Course: CSC1120
 * Lab 9: Call Stack
 * Unit Tests
 * Kaiden Pollesch
 */
package polleschk;


import java.util.Optional;
import java.util.OptionalInt;

/**
 * Public Class FileReaderUtils
 */
public class FileReaderUtils {
    /**
     * Checks if a line represents a void return statement
      * @param aReturn the line being checked
     * @return true if the line represents a void return statement, false otherwise.
     */
    public static boolean isVoidReturn(String aReturn) {
        return aReturn.trim().equals("return");
    }

    /**
     * Parses the return value from a line
     * @param line the line being parsed
     * @return an {@code OptionalInt} containing the parsed return value if the line
     *         represents a return statement with an integer value, empty otherwise.
     */
    public static OptionalInt parseReturnValue(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length == 2 && parts[0].equals("return")) {
            try {
                int value = Integer.parseInt(parts[1]);
                return OptionalInt.of(value);
            } catch (NumberFormatException e) {
                return OptionalInt.empty();
            }
        }
        return OptionalInt.empty();
    }

    /**
     * Parses the method name from the line
     * @param line the line to parse
     * @return an {@code Optional} containing the parsed method name if the line
     *         represents a method call, empty otherwise.
     */
    public static Optional<String> parseMethodName(String line) {
        line = line.replace("void", "");
        line = line.replace("int", "");
        line = line.replaceAll(" ", "");
        if (line.isEmpty()) {
            return Optional.empty();
        }
        line = line.trim();

        int indexOfOpeningParenthesis = line.indexOf("(");
        int indexOfClosingParenthesis = line.indexOf(")");

        if (indexOfOpeningParenthesis == -1 || indexOfClosingParenthesis == -1) {
            return Optional.empty();
        }
        String methodName = line.substring(0, indexOfOpeningParenthesis).trim();
        int indexOfSpace = line.lastIndexOf(' ', indexOfOpeningParenthesis);

        if (indexOfSpace != -1) {
            methodName = line.substring(indexOfSpace + 1, indexOfOpeningParenthesis).trim();
        }

        if (!methodName.isEmpty()) {
            return Optional.of(methodName);
        } else {
            return Optional.empty();
        }
    }

    /**
     * Parses the arguments from a line.
     * @param line the line to parse
     * @return an array of integers the parsed arguments if the line represents a method call,
     *         null otherwise
     * @throws IllegalArgumentException if the line contains invalid argument(s).
     */

    public static int[] parseArguments(String line) {
        String[] parts = line.trim().split("\\(");
        if (parts.length > 1) {
            String argStr = parts[1].replaceAll("[)\\s]", "");
            if (!argStr.isEmpty()) {
                String[] argParts = argStr.split(",");
                int[] arguments = new int[argParts.length];
                for (int i = 0; i < argParts.length; i++) {
                    try {
                        arguments[i] = Integer.parseInt(argParts[i]);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid argument: " + argParts[i]);
                    }
                }
                return arguments;
            } else {
                return new int[0];
            }
        }
        return null;
    }
}
