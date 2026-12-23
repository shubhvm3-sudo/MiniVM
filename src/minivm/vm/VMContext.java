package minivm.vm;

import minivm.exceptions.ExecutionTimeoutException;
import minivm.exceptions.MemoryAccessViolationException;
import minivm.exceptions.StackOverflowException;
import minivm.exceptions.StackUnderflowException;

import java.util.ArrayDeque;
import java.util.Deque;

public class VMContext{
    public static final int DEFAULT_MAX_STACK = 1024;
    public static final int DEFAULT_MEM_SIZE = 256;
    public static final long DEFAULT_MAX_STEPS = 10_000L;

    private final Deque<Long> stack = new ArrayDeque<>();
    private final Deque<Integer> callStack = new ArrayDeque<>();
    private final long[] memory;    
    private final int maxStackDepth;   //max is 1024
    private final long maxSteps;

    private int ip = 0;          // Instruction Pointer at the stack
    private long stepsTaken = 0; // Gas/Step counter
    private boolean running = true;

    public VMContext(){     //default constructor (non-parameterized)
        this(DEFAULT_MAX_STACK, DEFAULT_MEM_SIZE, DEFAULT_MAX_STEPS);
    }

    public VMContext(int maxStackDepth, int memSize, long maxSteps){   //parameterized constructor to use custom values
        this.maxStackDepth=maxStackDepth;
        this.memory=new long[memSize];
        this.maxSteps=maxSteps;
    }

    //Stack Operatins:

    public void push(long value) {
        if (stack.size()>=maxStackDepth){
            throw new StackOverflowException(maxStackDepth);
        }
        stack.push(value);
    }

    public long pop(){
        if (stack.isEmpty()){
            throw new StackUnderflowException();
        }
        return stack.pop();
    }

    public long peek() {
        if (stack.isEmpty()){
            throw new StackUnderflowException();
        }
        return stack.peek();
    }

    //Call Stack Operations

    public void pushReturnAddress(int returnIp){
        if (callStack.size() >= maxStackDepth){
            throw new StackOverflowException(maxStackDepth);
        }
        callStack.push(returnIp);
    }

    public int popReturnAddress(){
        if (callStack.isEmpty()) {
            throw new StackUnderflowException();
        }
        return callStack.pop();
    }

    //Memory Operations with bound protections

    private void checkMemoryBounds(int address){
        if (address < 0 || address >= memory.length){
            throw new MemoryAccessViolationException(address, memory.length);
        }
    }

    public long readMemory(int address){
        checkMemoryBounds(address);    
        return memory[address];
    }

    public void writeMemory(int address, long value){
        checkMemoryBounds(address);
        memory[address]=value;
    }

    //Execution Controller & Gas/Step Limiter

    public void tickSteps(){
        stepsTaken++;
        if(stepsTaken>maxSteps){
            throw new ExecutionTimeoutException(maxSteps);
        }
    }

    public int getIP(){
        return ip;
    }
    public void setIP(int ip){
        this.ip=ip;
    }
    public void nextIP(){
        ip++;
    }


    public long getStepsTaken(){
        return stepsTaken;
    }
    public long getMaxSteps(){
        return maxSteps;
    }
    public int getMemorySize(){
        return memory.length;
    }

    public boolean isRunning(){
        return running;
    }
    public void halt(){
        running=false;
    }

    //Debug Display->helpers

    public String getStackString(){
        return stack.toString();
    }

    public String getNonZeroMemoryString(){
        StringBuilder sb = new StringBuilder("[");
        boolean first=true;
        for (int i=0; i<memory.length; i++) {
            if (memory[i]!=0) {
                if (!first) sb.append(", ");
                sb.append(i).append(":").append(memory[i]);
                first=false;
            }
        }
        sb.append("]");
        return sb.toString();
    }    //if every slot in memory is 0, [] is returned
    
}