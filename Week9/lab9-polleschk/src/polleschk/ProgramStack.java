/*
 * Course: CSC1120
 * Lab 9: Call Stack
 * Unit Tests
 * Kaiden Pollesch
 */
package polleschk;

/**
 * Public class ProgramStack
 */
public class ProgramStack {
    private IntStack stack;

    /**
     * Constructor for program stack class
     */
    public ProgramStack() {
        stack = new IntStack();
    }

    /**
     * Simulates a method call by pushing the program counter and argument count onto the stack.
     * @param name The name of the method being called.
     * @param arguments The number of arguments passed to the method
     */
    public void callMethod(String name, int... arguments) {
        if (arguments == null) {
            return;
        }
        int programCount = methodToProgramCounter(name, arguments);
        stack.push(programCount);
        for (int argument : arguments) {
            stack.push(argument);
        }
        int count = arguments.length + 1;
        stack.push(count);
    }

    /**
     * Simulates returning from a method with a return value.
     * Pops the size of the stack frame, pushes the return value,
     * and increases te size of the stack frame by 1;
     * @param returnValue The return value of the method
     */
    public void returnFromMethod(int returnValue) {
        int stackFrameSize = stack.pop();
        returnFromMethod();
        stack.push(returnValue);
        stack.push(stackFrameSize);
    }

    /**
     * Simulates returning a method without a return value.
     * Pops the size of the stack frame.
     */
    public void returnFromMethod() {
        for (int i = 0; i < stack.size() + 2; i++) {
            stack.pop();
        }
    }

    /**
     * Calculates the program counter value for a method based on its name and argument count.
     * @param name The name of the method.
     * @param arguments the number of arguments passed to the method.
     * @return the calculated program counter value
     * @throws IllegalArgumentException for when the method name is null
     */
    public int methodToProgramCounter(String name, int... arguments) {
        if (name == null) {
            return -1;
        }
        int result = name.charAt(0) * 2;
        for (int i = 0; i < name.length() - 1; i++) {
            result = (result + name.charAt(i + 1)) * 2;
        }

        if (arguments.length > 0) {
            result++;
        }
        return result;

    }

    /**
     * Returns a string Representation of the Program Stack.
     * @return A string representing the ProgramStack
     */
    @Override
    public String toString() {
        return stack.toString();
    }
}
