package minivm.exceptions;

public class StackOverflowException extends VMException{
    public StackOverflowException(int maxDepth){
        super("Stack overflow: exceeded max stack depth of " + maxDepth);
    }
}