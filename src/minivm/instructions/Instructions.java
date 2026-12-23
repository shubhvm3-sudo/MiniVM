package minivm.instructions;

import minivm.exceptions.DivisionByZeroException;
import minivm.vm.VMContext;

public class Instructions{

    //Stack

    public static class Push implements Instruction{
        private final long val;
        public Push(long val){
            this.val=val;
        }

        @Override
        public void execute(VMContext ctx){
            ctx.push(val);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "PUSH " + val;
        }
    }

    public static class Pop implements Instruction{
        @Override
        public void execute(VMContext ctx){
            ctx.pop();
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "POP";
        }
    }

    public static class Dup implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long top=ctx.peek();
            ctx.push(top);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "DUP";
        }
    }


    //Maths

    public static class Add implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long b=ctx.pop();
            long a=ctx.pop();
            ctx.push(a+b);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "ADD";
        }
    }

    public static class Sub implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long b=ctx.pop();
            long a=ctx.pop();
            ctx.push(a-b);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "SUB";
        }
    }

    public static class Mul implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long b=ctx.pop();
            long a=ctx.pop();
            ctx.push(a*b);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "MUL";
        }
    }

    public static class Div implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long b=ctx.pop();
            long a=ctx.pop();
            if(b==0) throw new DivisionByZeroException();
            ctx.push(a/b);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "DIV";
        }
    }

    public static class Mod implements Instruction{
        @Override
        public void execute(VMContext ctx){
            long b=ctx.pop();
            long a=ctx.pop();
            if(b==0) throw new DivisionByZeroException();
            ctx.push(a%b);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "MOD";
        }
    }

    //Memory

    public static class Store implements Instruction{
        private final int address;
        public Store(int address){ //constr
            this.address=address;
        }

        @Override
        public void execute(VMContext ctx){
            long val=ctx.pop();
            ctx.writeMemory(address,val);
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "STORE "+address;
        }
    }

    public static class Load implements Instruction{
        private final int address;
        public Load(int address){ //constr
            this.address=address;
        }

        @Override
        public void execute(VMContext ctx){
            ctx.push(ctx.readMemory(address));
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "LOAD "+address;
        }
    }

    //Control flow

    public static class Jmp implements Instruction{
        private final int target;
        public Jmp(int target){
            this.target=target;
        }

        @Override
        public void execute(VMContext ctx){
            ctx.setIP(target);
        }

        @Override
        public String name(){
            return "JMP "+target;
        }
    }

    public static class Jz implements Instruction{
        private final int target;
        public Jz(int target){
            this.target=target;
        }

        @Override
        public void execute(VMContext ctx){
            if(ctx.pop()==0){
            ctx.setIP(target);
            }
            else{
                ctx.nextIP();
            }
        }

        @Override
        public String name(){
            return "JZ "+target;
        } 
    }

    public static class Jnz implements Instruction{
        private final int target;
        public Jnz(int target){
            this.target=target;
        }

        @Override
        public void execute(VMContext ctx){
            if(ctx.pop()!=0){
                ctx.setIP(target);
            }
            else{
                ctx.nextIP();
            }
        }

        @Override
        public String name(){
            return "JNZ "+target;
        }
    }

    //Functions

    public static class Call implements Instruction{
        private final int target;
        public Call(int target){
            this.target=target;
        }

        @Override
        public void execute(VMContext ctx){
            ctx.pushReturnAddress(ctx.getIP()+1);
            ctx.setIP(target);
        }

        @Override
        public String name(){
            return "CALL " +target;
        }
    }

    public static class Ret implements Instruction{
        @Override
        public void execute(VMContext ctx){
            ctx.setIP(ctx.popReturnAddress());
        }

        @Override
        public String name(){
            return "RET";
        }
    }

    //I/O system

    public static class Print implements Instruction{
        @Override
        public void execute(VMContext ctx){
            System.out.println(ctx.pop());
            ctx.nextIP();
        }

        @Override
        public String name(){
            return "PRINT";
        }
    }

    public static class Halt implements Instruction{
        @Override
        public void execute(VMContext ctx){
            ctx.halt();
        }

        @Override
        public String name(){
            return "HALT";
        }
    }

}