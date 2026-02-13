DECL count
LET count, 0
LOOP UNTIL CURSOR = EOF
    IF MATCH "," THEN
        REPLACE ";"
        LET count, count + 1
    END IF
    IF count = 3 THEN
        INSERT "\n"
    LET count, 0
END IF
END LOOP
