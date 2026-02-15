/*
 * This file is adapted from course examples and exercises:
 * (tinyVar, tinyHTML, tinyHTMLColored, and verboseTurtle-starter).
 * * Modifications have been made to support the specific requirements of this DSL.
 *
 * Acknowledgement of AI Use:
 * This file contains code modified with the assistance of Gemini (Jan-Feb 2026).
 * AI was used across the file to support code refactoring, and to improve
 * code structure, library usage, and readability.
 */

parser grammar TextScriptParser;
options { tokenVocab=TextScriptLexer; }

program   : statement* EOF;

statement : empty| declare | assign | insert | replace | delete | jump_to
          | if_stmt | loop_stmt;

// basic keyword
empty     : STMT_NEWLINE;
declare   : DECL name NEWLINE;
assign    : LET name COMMA exp NEWLINE;
insert    : INSERT exp NEWLINE;
replace   : REPLACE exp NEWLINE;
delete    : DELETE exp NEWLINE;
jump_to   : JUMP_TO exp NEWLINE;

// controlflow
if_stmt    : IF condition THEN STMT_NEWLINE
               statement*
            END_IF STMT_NEWLINE;

loop_stmt  : LOOP_UNTIL condition NEWLINE
               statement*
            END_LOOP STMT_NEWLINE;

// order matter here for math
exp       : exp (MULT | DIV) exp      // Priority 1: * /
          | exp (PLUS | MINUS) exp    // Priority 2: + -
          | name
          | CURSOR
          | K_EOF
          | NUM
          | STRING
          ;
name      : NAME;

condition : exp (EQ | LT | LE | GT | GE) exp
          | MATCH exp;






