LOOP UNTIL MATCH "End of list."
    IF MATCH "- " THEN
        REPLACE "<li>"
        LOOP UNTIL MATCH "\n"
        END LOOP
        INSERT "</li>"
    END IF

END LOOP
