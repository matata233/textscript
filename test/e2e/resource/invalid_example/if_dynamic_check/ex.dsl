DECL x
LET x, "Hello"

DECL y
LET y, 5

IF x > y THEN
    INSERT "This will never run"
END IF
