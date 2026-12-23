package minivm.instructions;

import minivm.vm.VMContext;

public interface Instruction{
    void execute(VMContext ctx);
    String name();
}