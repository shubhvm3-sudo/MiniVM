package minivm.vm;

import minivm.exceptions.VMException;
import minivm.instructions.Instruction;

import java.util.List;
import java.util.Scanner;

public class VirtualMachine {
    private final List<Instruction> program;
    private final VMContext ctx;

    public VirtualMachine(List<Instruction> program, VMContext ctx) {
        this.program=program;
        this.ctx=ctx;
    }

    public void run(boolean debug) {
        Scanner scanner=debug ? new Scanner(System.in):null;
        boolean stepMode=debug;

        while(ctx.isRunning()) {
            ctx.tickStep();

            int ip = ctx.getIP();
            if(ip<0 || ip>=program.size()) {
                throw new VMException("Instruction pointer out of bounds: " + ip);
            }

            Instruction instr = program.get(ip);

            if(stepMode){
                System.out.println("------------------------------------------------");
                System.out.printf("IP: %02d | INSTR: %-10s | STEPS: %d%n", ip, instr.name(), ctx.getStepsTaken());
                System.out.println("STACK : " + ctx.getStackString());
                System.out.println("MEMORY : " + ctx.getNonZeroMemoryString());
                System.out.print("[n]ext  [r]un to end  [q]uit > ");

                String input=scanner.nextLine().trim().toLowerCase();
                if(input.equals("r")){
                    stepMode=false;
                }
                else if(input.equals("q")){
                    ctx.halt();
                    break;
                }
            }

            instr.execute(ctx);
        }
    }

    public VMContext getContext() {
        return ctx;
    }
}