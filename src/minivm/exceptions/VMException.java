package minivm.exceptions;

public class VMException extends RuntimeException {
    public VMException(String message){
        super(message);
    }
}