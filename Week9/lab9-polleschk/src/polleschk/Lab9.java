/*
 * Course: CSC1120
 * Lab 9: Call Stack
 * Unit Tests
 * Kaiden Pollesch
 */

package polleschk;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Public class Lab9
 */
public class Lab9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the name of the input file: ");
        String fileName = scanner.nextLine();
        scanner.close();

        //        FileReaderUtils fileReader = new FileReaderUtils();
        ProgramStack programStack = new ProgramStack();

        try (Scanner fileScanner = new Scanner(new File(fileName))){
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.contains("blah")) {
                    continue;
                }
                if (line.isEmpty()) {
                    continue;
                }
                System.out.println(line);
                System.out.println(programStack);

                if (FileReaderUtils.isVoidReturn(line)) {
                    programStack.returnFromMethod();
                } else {
                    String methodName = FileReaderUtils.parseMethodName(line).orElse(null);
                    int[] arguments = FileReaderUtils.parseArguments(line);
                    programStack.callMethod(methodName, arguments);
                    if (FileReaderUtils.parseReturnValue(line).isPresent()) {
                        programStack.returnFromMethod(FileReaderUtils.parseReturnValue(line).
                                getAsInt());
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + fileName);
        }
    }
}
