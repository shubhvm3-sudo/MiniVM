package minivm.exceptions;

public class MemoryAccessViolationException extends VMException{
    public MemoryAccessViolationException(int address, int memSize){
        super("Memory access violation (SegFault): address " + address + " is out of bounds [0, " + (memSize - 1) + "]");
    }
}