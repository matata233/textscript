lexer grammar TextScriptLexer;

// we use the default mode only to recognise keywords that start statements
// [ \t]+ In the language, spaces matter but the number of white spaces, tab indents, etc. do not"
LEADING_SPACE   : [ \t]+ -> channel(HIDDEN); // before a keyword
DECL            : 'DECL' [ \t]+ -> mode(EXP_MODE);
LET             : 'LET' [ \t]+ -> mode(EXP_MODE);
INSERT          : 'INSERT' [ \t]+ -> mode(EXP_MODE);
REPLACE         : 'REPLACE' [ \t]+ -> mode(EXP_MODE);
DELETE          : 'DELETE' [ \t]+ -> mode(EXP_MODE);
JUMP_TO         : 'JUMP' [ \t]+ 'TO' -> mode(EXP_MODE);
IF              : 'IF' [ \t]+ -> mode(EXP_MODE);
LOOP_UNTIL      : 'LOOP' [ \t]+ 'UNTIL' -> mode(EXP_MODE);

// Block Terminators, no argument following -> no need switch mode
END_IF          : 'END' [ \t]+ 'IF';
END_LOOP        : 'END' [ \t]+ 'LOOP';
STMT_NEWLINE    : [\r\n]+; // newlines while in statement mode, similar to "whitespace"

// make mismatch input error readable
UNKNOWN_CMD     : [A-Za-z]+;
mode EXP_MODE;

// Domain Specific Keyword, must be defined before NAME;
CURSOR  : 'CURSOR';
K_EOF   : 'EOF';   // EOF is reserved keyword, which to K_EOF
MATCH   : 'MATCH';  // expression

// Reserved keyword
RESERVED_KEYWORD_DECL    : 'DECL';
RESERVED_KEYWORD_LET     : 'LET';
RESERVED_KEYWORD_INSERT  : 'INSERT';
RESERVED_KEYWORD_REPLACE : 'REPLACE';
RESERVED_KEYWORD_DELETE  : 'DELETE';
RESERVED_KEYWORD_JUMP    : 'JUMP';
RESERVED_KEYWORD_TO      : 'TO';
RESERVED_KEYWORD_IF      : 'IF';
RESERVED_KEYWORD_LOOP    : 'LOOP';
RESERVED_KEYWORD_UNTIL   : 'UNTIL';
RESERVED_KEYWORD_END     : 'END';
// Connection keyword
THEN    : 'THEN' -> mode(DEFAULT_MODE);

// TextScript Types
NAME   : [A-Za-z][A-Za-z0-9]*;
NUM    : '-'? [0-9]+;
STRING : '"' ( '\\' . | ~["\\] )* '"';

// Math Operations
PLUS   : '+';
MINUS  : '-';
MULT   : '*';
DIV    : '/';

// Comparison Operators
EQ     : '=';
LT     : '<';
LE     : '<=';
GT     : '>';
GE     : '>=';

COMMA  : ',';
SPACE  : [ \t]+ -> channel(HIDDEN);

// Newline returns to DEFAULT_MODE to look for the next command, indicate the end of a command(statement)
NEWLINE : [\r\n]+ -> mode(DEFAULT_MODE);