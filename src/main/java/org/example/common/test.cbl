EXEC SQL
           INCLUDE SQLCA
       END-EXEC.

       WORKING-STORAGE SECTION.
       01  WS-PARAM1         PIC X(10) VALUE 'HELLO'.
       01  WS-PARAM2         PIC 9(4) VALUE 1234.
       01  WS-SQLCODE        PIC S9(9) COMP.
       01  WS-SQLSTATE       PIC X(5).

       PROCEDURE DIVISION.
           DISPLAY 'Calling stored procedure MYPROC...'.

           EXEC SQL
               CALL MYPROC(:WS-PARAM1, :WS-PARAM2)
           END-EXEC.

           IF SQLCODE NOT = 0
               DISPLAY 'SQL Error: ' SQLCODE
               DISPLAY 'SQLSTATE: ' WS-SQLSTATE
           ELSE
               DISPLAY 'Procedure executed successfully.'
           END-IF.

           STOP RUN.