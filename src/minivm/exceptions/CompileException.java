package minivm.exceptions;

public class CompileException extends VMException {
    public CompileException(String message) {
        super("Compile error: " + message);
    }
}