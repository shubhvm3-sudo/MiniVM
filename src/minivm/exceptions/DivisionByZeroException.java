package minivm.exceptions;

public class DivisionByZeroException extends VMException{
    public DivisionByZeroException(){
        super("Division by zero attempted");
    }
}