;Prints first 5 Fibonacci numbers
;mem[0]=a, mem[1]=b, mem[2]=temp, mem[3]=counter

PUSH 0
STORE 0
PUSH 1
STORE 1
PUSH 5
STORE 3

loop:
    LOAD 0
    PRINT

    ;temp=a+b
    LOAD 0
    LOAD 1
    ADD
    STORE 2

    ;a=b, b=temp
    LOAD 1
    STORE 0
    LOAD 2
    STORE 1

    ;counter-- (5->0)
    LOAD 3
    PUSH 1
    SUB
    DUP
    STORE 3
    JNZ loop

HALT