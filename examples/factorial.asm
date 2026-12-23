;7! =5040
;mem[0]=n, mem[1]=ans

PUSH 7
STORE 0
PUSH 1
STORE 1

loop:
    LOAD 0
    JZ done

    ;ans = ans * n
    LOAD 1
    LOAD 0
    MUL
    STORE 1

    ; n=n-1
    LOAD 0
    PUSH 1
    SUB
    STORE 0
    JMP loop

done:
    LOAD 1
    PRINT
    HALT