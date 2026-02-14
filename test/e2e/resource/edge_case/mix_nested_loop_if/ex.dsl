LOOP UNTIL MATCH "End of list."
    IF MATCH "- " THEN
        DELETE 2
        INSERT "<li>"
        LOOP UNTIL MATCH "\n"
        END LOOP
        INSERT "</li>"
    END IF

END LOOP
