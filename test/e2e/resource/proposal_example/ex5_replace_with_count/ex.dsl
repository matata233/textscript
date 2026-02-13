DECL count
LET count, 0
LOOP UNTIL count = 3
    IF MATCH "cat" THEN
        REPLACE "CAT"
        LET count, count + 1
    END IF
END LOOP
