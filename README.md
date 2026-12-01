# TextScript

**TextScript** is a lightweight scripting language (DSL) for automating text-file edits (moving a cursor, inserting, replacing, deleting, and looping), built in Java with an ANTLR lexer/parser, an AST, and a tree-walking evaluator.

```
JUMP TO EOF
INSERT "\n"
INSERT "Goodbye!"
```

🎥 **[Demo video](https://www.youtube.com/watch?v=HHbyfG8D58A)**

*Group project for UBC CPSC 410, Winter 2026.*

## Tech Stack
- **Language:** Java 21
- **Parsing:** ANTLR 4.13.1 (lexer + parser grammars in `src/parser`)
- **Testing:** JUnit 4 (unit tests per component + end-to-end tests)

## Features
- Cursor-based editing: `JUMP TO`, `INSERT`, `REPLACE`, `DELETE`
- Variables: `DECL` / `LET`, with arithmetic expressions
- Control flow: `IF ... THEN` and `LOOP UNTIL`, with comparisons, logic operators, and `MATCH`
- Readable error messages for syntax and rule violations; evaluation stops at the failing statement

## My Contributions (Jia Jun Liu)
- **Testing lead:** wrote ~2.8k lines of tests across the lexer, parser, evaluator, and end-to-end suites, including invalid-input and edge-case examples
- **Lexer & parser:** wrote the initial ANTLR lexer and parser grammars; fixed escape-character and reserved-keyword bugs
- **AST:** implemented condition nodes, cursor/EOF nodes, and comparison operators; added `equals`/`hashCode` to make nodes testable
- **Evaluator:** fixed error handling so `IF` and `LOOP UNTIL` stop at a failing statement
- **Project organization:** set up the initial project structure and wrote all design check-ins and meeting notes ([CHECKINS.md](CHECKINS.md))

## Team
- Kai Alami
- Huxley Bragg
- Rocardo Li
- Jia Jun Liu (me)

## User Manual
**NOTE:** The following guide uses IntelliJ IDEA as an example, but any IDE with proper setup should work.

### SDK and library
- antlr-4.13.1 (included under `lib`)
- Java 21 (e.g. `openjdk-21.0.2`)
- JUnit 4 (i.e. `junit-4.13.1`)

### Set up the running environment
- Install IntelliJ IDEA and the ANTLR v4 plugin (1.25-2023)
- Under `src/parser` you will find the following files: `TextScriptLexer.g4` and `TextScriptParser.g4`
  - Right-click each file and select `Generate ANTLR recognizer`
  - A `gen` folder will be created under the root folder containing all the generated files needed to run the tool
- In the root folder, you will find the following files: `input.txtscrpt` and `target.txt`
  - `input.txtscrpt` contains a simple example TextScript program
  - `target.txt` is the file that will be edited by the script. Output is saved to this file.
- Under `src/ui`, run `Main` to start using the tool

### How to run the tool
- After running `Main`, you will see a prompt in the console: `Code file path (Default: input.txtscrpt):`
  - Enter the file path of your own TextScript program, or
    - Press Enter to use the default `input.txtscrpt`
    - Edit the content of `input.txtscrpt` to try your own script
  - Next, you will see a second prompt: `Target file path (Default: target.txt):`
    - Press Enter to use the default `target.txt`
    - Or enter the path of your own file to be edited
  - Feedback and error messages (if any) are displayed afterward.
    - An example:

      `Done tokenizing`

      `Done parsing`

      `Evaluation finished successfully.`

### Test suite
- Under the `test` folder, you will find
  - Unit tests for each major component (`lexer`, `parser`, `evaluator`)
  - End-to-end tests (`e2e`)
    - Examples listed in the [Project 1 Syntax Document](Project%201%20Syntax%20Doc.pdf)
    - Examples used in the user studies (except some examples from the syntax document)
    - Invalid code examples that violate DSL rules
    - Edge cases (e.g. running an empty script)

## TextScript Syntax and Rules

### Syntax and keywords
Refer to the [Project 1 Syntax Document](Project%201%20Syntax%20Doc.pdf).

### Rules
- Besides the rules in the [Project 1 Syntax Document](Project%201%20Syntax%20Doc.pdf), the following rules apply:
  - Variables must be declared before being assigned or used
  - Variables must be assigned before use
  - Keyword `DECL` is not permitted inside `IF` and `LOOP UNTIL` blocks

## User Studies
All user studies, feedback, and resulting design decisions are documented in [CHECKINS.md](CHECKINS.md).

Specifically,
- [1st user study](CHECKINS.md#check-in-3)
- [2nd user study](CHECKINS.md#check-in-5)

## Acknowledgements
The AST and visitor structure is adapted from **TinyVars**, an in-class example from UBC CPSC 410.
