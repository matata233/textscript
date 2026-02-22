## Video link

[Group 4 - Video](https://www.youtube.com/watch?v=HHbyfG8D58A)

Please use this url if the above does not work:

https://www.youtube.com/watch?v=HHbyfG8D58A

## User Manual
**NOTE** : The following guide use IntelliJ IDEA as an example, but any IDE with proper setup should work

**NOTE #2**: The environment setup is identical how in-class exercises examples (e.g. TinyVars) are set up

### SDK and library
- antlr-4.13.1 (includes under `lib`)
- Java 21 (e.g. `openjdk-21.0.2` )
- JUnit4 (i.e. `junit-4.13.1`)

### Set up the running environment
- Install IntelliJ IDE and ANTLR v4 plugin (1.25-2023)
- Under `src/parser` you will find the following files: `TextScriptLexer.g4` and `TextScriptParser.g4`
  - Right click each file and select `Generate ANTLR recognizer`
  - A `gen` folder should be created under the root folder and contains all the necessary files to run the tool 
- In the root folder, you should found the following files: `input.txtscrpt` and `target.txt`
  - `input.txtscript` contains an simple example code of the DSL script
  - `target.txt` is the file that will be edited by the script. Output will be saved to this file.
- Under `src/ui`, run the `Main` to start using the tool

### How to run the tool ?
- After running the `Main`,  you should see a prompt from the console: `Code file path (Default: input.txtscrpt):`
  - You can put down your own file path of the DSL script
    - You can simply hit enter to use the default `input.txtscrpt` 
    - You can change the content of the DSL script to your own script
  - After the first step, you should see a second prompt from the console: `Target file path (Default: target.txt):`
    - You can simply hit enter to use the default `target.txt`
    - You can change the content of the file to your own file that need to be edited
  - Feedback and error messages(if any) will be display afterward.
    - An example: 
    
      `Done tokenizing`
    
      `Done parsing`
      
      `Evaluation finished successfully.`

### Test suit
- Under `test` folder, you will find
  - Unit tests for each major component (`lexer`, `parser`, `evaluator`)
  - End-to-end tests (`e2e`)
    - Contains examples listed in the [Project 1 Syntax Document](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/Project%201%20Syntax%20Doc.pdf)
    - Contains examples that used in the user studies (except some examples from the syntax document)
    - Contains invalid code examples that violated DSL rules
    - Contains edge cases examples (e.g. running an empty script)

## TextScript Syntax and Rules

### Syntax and keywords
Refer to [Project 1 Syntax Document](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/Project%201%20Syntax%20Doc.pdf)

### Rules
- Besides importance mentioned in the [Project 1 Syntax Document](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/Project%201%20Syntax%20Doc.pdf), we also have the following rules in place: 
  - Variables must be declared before assign/use
  - Variables must be assigned before use
  - Keyword `DECL` is not permitted inside `IF` and `LOOP UNTIL` blocks

## User studies 
All user studies, feedback and adjustment decisions are included in the [CHECKINS.md](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/CHECKINS.md)

Specifically,
- [1st user study](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/CHECKINS.md#check-in-3)
- [2nd user study](https://github.students.cs.ubc.ca/CPSC410-2025W-T2/Project1Group4/blob/main/CHECKINS.md#check-in-5)