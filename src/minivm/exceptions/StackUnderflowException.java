package minivm.exceptions;

public class StackUnderflowException extends VMException {
    public StackUnderflowException() {
        super("Stack underflow: tried to pop from an empty stack");
    }
}