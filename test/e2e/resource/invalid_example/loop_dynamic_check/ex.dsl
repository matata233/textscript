DECL start
LET start, "Start"

DECL limit
LET limit, 10

LOOP UNTIL start > limit
    INSERT "This should never run"
END LOOP
