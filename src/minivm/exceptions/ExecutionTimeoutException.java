package minivm.exceptions;

public class ExecutionTimeoutException extends VMException{
    public ExecutionTimeoutException(long maxSteps){
        super("Execution timeout (Gas exhausted): exceeded limit of " + maxSteps + " steps");
    }
}