# Table of Contents

- [Check-In #1](#check-in-1)
- [Check-In #2](#check-in-2)
- [Check-In #3](#check-in-3)
- [Check-In #4](#check-in-4)
- [Check-In #5](#check-in-5)

# **CHECK-IN #1**

## **Provide a brief description of your planned DSL:**

* Language provides a way to interact with .txt files through code
* Using simple user-written scripts to edit the file, in place

## **What is the high-level purpose of your DSL?**

* Make editing repetitive text files easier
* Allow user to define text transformation rules to automate processing

## **What kind of users is it aimed at?**

* Those who may download data online but not have a way of formatting it easily
* Developers: For parsing logs, formatting and extracting error messages, editing scripts/configuration files
* Administrative staff: formatting lists of name, email, address, time etc.

## **What will it enable users to do?**

* Edit text files through a programmatic language
* E.g. capitalize sentences / change to a case (like uppercase lowercase sentence case)
* Add newlines
* Search a given string
* Make changes on the same string in multiple locations

>Example application of DSL:  
Imagine some text file containing data records. Fields are separated by a comma on one line:  
*123,John,Happy,101,James,Sad,876,Alice,Angry … etc.*  
If we want to format it differently for use in some data analysis, we can use our DSL to make a script, e.g. replace "," with ";" and insert line breaks every 3 fields so each record is on one line. Script is now reusable on many files.  
*123;John;Happy*  
*101;James;Sad*  
*876;Alice;Angry*  
*… etc.*

## **What are the 2-3 rich language features of your DSL?**

>A rich language feature should be more complex than a choice in a set (e.g., the ability to choose between colours for a title is not a “rich” feature). Examples include: mutable state, functions, conditionals, loops, recursion, complex data types, etc.

* Variable state (count that increments, finish state updated after a condition, etc.)
* Conditionals (if text matches blank do this, if variable state \= something do this, etc.)
* Loop(search and/or make changes, loop over characters in file)

## **What customization will each feature enable?**

* Variables allow users to have dynamic state in their program, increasing the possibilities for customization of their file
* Conditionals allow users to check text matching, line count, or other rules
* LOOP allows users define a transformation rule once, and apply to a file to avoid repetitive edits

## **Which features can be combined to interact in useful or creative ways?**

>Example snippets of your DSL that illustrate at least each rich language feature, and any interesting interaction between those.

Mutable:   
Declaring user-defined variables with a name, setting those variables with values (string, number), re-assigning variables with new values
>DECL x  
LET x = fleName  
LET x = differentFileName  
DECL count    
LET count = 0   
//during loop   
//do something, e.g. if character matches then  
LET count = count + 1  
//end loop
PRINT count

Conditional:  
If block that runs when condition is met
>DECL goal
LET goal = done  
DECL statement  
LET statement = yes  
IF MATCH goal THEN   
PRINT statement   
END IF

Loop:  
ex1:  Loop through file. Whenever a text match is found, replace with new value.
>DECL goal  
LET goal = done  
DECL toBeReplaced  
LET toBeReplaced = undone  
LOOP  
&nbsp; IF MATCH toBeReplaced THEN   
&nbsp; REPLACE toBeReplaced goal  
&nbsp; END IF  
END LOOP

ex2:  Loop through file. Whenever "," is found, replace with ";" and increment count. When count is 3, insert line break and set count to 0.
>DECL count 
LET count = 0  
DECL toBeReplaced  
LET toBeReplaced = ,
DECL newValue
LET newValue = ;
LOOP  
&nbsp; IF MATCH toBeReplaced THEN   
&nbsp; REPLACE toBeReplaced newValue  
&nbsp; LET count = count + 1  
&nbsp; END IF  
&nbsp; IF MATCH count 3 THEN   
&nbsp; INSERT LINE BREAK  
&nbsp; LET count = 0  
&nbsp; END IF  
END LOOP  

## **What are some domain-specific elements in your DSL?**

* Functions like MATCH which text matches, can be used with variables
* Functions like at start of file, at end of file
* Functions that enable ways of editing text files outside of plain text, e.g insert line break/new line

## **Random notes/things to consider for us:**

* With MATCH, the examples we have are matching per character. If LOOP should loop over each character, we should decide if we want MATCH to be able to match arbitrary length strings or only the current character of the loop. E.g. variable that keeps track of a word by adding the current character on every iteration of the loop, call MATCH using that variable and the complete string.

## **Questions for the TA if any:**

1. One of our teammates had to drop the course today, we are ok to go with 4 but are we going to get assigned a 5th person or how does that work?
Answer: 4 is fine


## Note any important changes/feedback from TA discussion.

* Add input / output examples to our features, to clearly show before and after
* Suggestions to split the work
  * Mostly will be dealt with later on, as work emerges
  * 1-2 person focus on user study
  * Semantic error / syntax error handling is a good split point
  * Use ASTs

## Note any planned follow-up tasks or features still to design.

* File I/O syntax
* Error handling
* MATCH & LOOP refinement 

# **CHECK-IN #2**
* ## Planned division of main responsibilities between team members, considering how to enable working in parallel as much as possible. Consider the following points:

  * #### Modular design for the software system: what is the input, output of each component? Who is responsible for each component? Do you want to be jointly responsible for some components?

  * #### What is the data at each interface point? Are there invariants over the data other than the class structure?

  * #### How will you be able to build component X independently? Can you write tests for component X independently of its dependent components?

  * #### Who will be responsible for writing which tests, and when (will the same people write the tests as the code)?

  * #### Are there design or other project tasks (possibly including team management), other than these components, that need to be assigned/completed?

* Split up by modules
  * AST tree: ANTLR Parsed Tree \-\> AST nodes & Semantic Errors: type checking, keyword usage checking (e.g. COUNT HITS must follow an integer)
  * Lexer and Parser:  ANTLR Grammar & Syntax Error Handling
  * Evaluator: main business logic
* Each of these phases as a module (though parsing is automatic through ANTLR)
* Can also be split via result classes
* Tests
  * Probably tests made by the person who made each component
  * But make the tests BEFORE, according to the spec, so that others know what will happen based on the tests
* Team management should be good to be self managed

* ## Roadmap/timeline(s) for what should be done when, and how you will synchronise/check-in with each other to make sure progress is on-track. Talk clearly with your team members about your expectations for communication and progress, and what you will do as a team if someone falls behind.

  * Check in / communication through Discord
  * Timeline probably following the check ins, maybe have once a week check ins among ourselves



	**Week 3 (Check-in 2): Language design finalization and planning**

- [ ] Finalize the revised DSL design. This includes clarifying COUNT as a built in abstraction with INC, RESET, and HITS, and restricting MATCH to text level matching only.
- [ ] Consolidate and clean up the syntax document so that it reflects the agreed semantics.
- [ ] Decide how the loop processes the input, specifically using a character based loop with pattern matching.
- [ ] Divide implementation responsibilities across modules such as the AST, parser, evaluator, and tests.
- [ ] Identify clear invariants at module boundaries to support parallel development.





      **Week 4 (Check-in 3): Concrete language mockup and first user study**



- [ ] Produce a concrete language mockup based on the finalized syntax.
- [ ] Prepare example scripts that demonstrate common text processing tasks.
- [ ] Conduct the first task driven user study using the mockup.
- [ ] Collect feedback on usability, clarity of syntax, and the user mental model.
- [ ] Revise the language design and syntax where necessary based on user feedback.
- [ ] Update or refine planned tests to reflect any design changes.





      **Week 5 (Check-in 4): Core implementation and integration**



- [ ] Implement the core components of the language, including the evaluator logic covering LOOP, IF, MATCH, and COUNT behavior.
- [ ] Integrate the evaluator with the parsing support generated by ANTLR.
- [ ] Implement and run tests for individual components in parallel.
- [ ] Ensure end to end execution of basic scripts on text files.
- [ ] Plan the structure and tasks for the final user study.





      **Week 6 (Check-in 5): Final user study and project wrap up**



- [ ] Conduct the second task driven user study on the implemented language.
- [ ] Analyze feedback and identify strengths as well as remaining limitations.
- [ ] Make final adjustments to the design, implementation, or tests.
- [ ] Prepare the final project video summarizing the design process, user studies, and outcomes.
- [ ] Finalize documentation and check in reports in the repository.




* ## Summary of progress so far.

  * We’ve defined our DSL and came up with the required information (high level purpose, users, rich language features, domain specific elements)
  * We’ve made our proposal
  * Beyond defining the initial DSL proposal, we have refined several key design decisions through team discussion.In particular, we simplified the handling of counting by introducing COUNT as a built-in abstraction instead of supporting general arithmetic, and clarified that MATCH is responsible only for text matching.This keeps the language simple and avoids introducing type semantics and expression evaluation.

  
* ## Question for the TAs

  * For user study 1, can we use a mock? Or do we have to have our first version fully implemented by then
    * Yes, we dont have to have a implementation yet.

* ## Meeting note:

* A way to determine start/stop of strings (quotation marks)
  * LET x \= ","
* More examples & before/after examples of scripts, inputs, outputs
* LOOP enhancement:
  * Cursor manipulation by user? (Nested loop)
  * A way to exit a loop early

# **CHECK-IN #3**
* Explain a mockup of your concrete language design (as used for your first user study), including descriptions of both the syntax and what is meant to happen.
  * Include the example snippets you used in your user study, and their outputs.

This domain specific language (DSL) is meant to be a language that allows someone to edit text files programmatically. For example, if you downloaded a bunch of text files from a database and you need to reformat them in a specific way, you can use our DSL to write a reusable script to reformat them as you like.

[**Syntax documentation with examples**](https://docs.google.com/document/d/1oFAtihccvR0gb3VM-dQjOCW9xDVdR89SK-EJw5jD0ww/edit?usp=sharing)

# Task \#1:

Insert some text at the beginning of the file, but only if the file begins with the word "Hello". You can choose what text to insert.

Hint: by default, text will be inserted at the very beginning of the file.

Functions and syntax you might find helpful:

* **DECL**
* **LET**
* **INSERT**
* **MATCH**
* **IF … THEN**

Example inputs and outputs:

| Input | Output |
| :--- | :--- |
| `Hello there` | `I inserted this textHello there` |
| `goodbye`<br>`I don't want to talk with you` | `goodbye`<br>`I don't want to talk with you` |
| `Goodbye Hello there` | `Goodbye Hello there` |
| `hello there` | `hello there` |

# Task \#2:

Imagine this tool that always starts at the very top of the page. If you use the INSERT command immediately, your text will appear at the top, pushing everything else down.

To add text to the bottom of the document, you first need to tell the tool to "read" through the entire file until it reaches the end.

Functions and syntax you might find helpful:

* **LOOP UNTIL**
* **EOF (end of file)**
* **DECL**
* **LET**
* **INSERT**

## Now try inserting the text "Goodbye\!" on a new line at the end of the file.

Example:

| Before | After |
| :--- | :--- |
| `This is my input text file!`<br>`I hope you enjoy` | `This is my input text file!`<br>`I hope you enjoy`<br>`Goodbye!` |

# Task \#3:

You download a bunch of text files from a cat database, but for some reason sometimes the word "CAT" appears in all caps. Write a script that will replace only the first instance of "CAT" with "cat".

Hint: there may be more than 1 solution

Functions and syntax you might find helpful (not necessarily requires all of them):

* **DECL**
* **LET**
* **LOOP UNTIL**
* **MATCH**
* **REPLACE**
* **COUNT HITS**
* **COUNT INC**

Examples:

| Before | After |
| :--- | :--- |
| `siamese CAT`<br>`name: CAT`<br>`color: white, black` | `siamese cat`<br>`name: CAT`<br>`color: white, black` |
| `orange tabby cat`<br>`name: CATcher`<br>`color: orange` | `orange tabby cat`<br>`name: catcher`<br>`color: orange` |

* Notes about your first user study.
  * What did they find easy/difficult?
  * Easy
    * Experienced users found the language similar to existing string-reading languages and could quickly grasp the logic from task hints.
    * The hidden cursor and global counter concepts felt natural to some as a way of "formatting things as they come"
    * Some participants quickly recognized the cursor started at 0 and required no loop for the first task, with or without explaining the cursor
  * Difficult
    * It was not inherently easy to understand that MATCH does not move the cursor; users expected the cursor to advance after a match.
    * Users consistently forgot END IF and END LOOP tags because they were missing from the documentation hints. The lack of symbols and punctuation makes it difficult to visually parse loop bodies and long conditional sequences
    * Using empty loops just to advance the cursor to the end of a file (EOF) felt unintuitive and tedious
    * Even when users understood why LOOP UNTIL EOF was needed, they found it hard to tell from reading the code that the loop was only advancing the cursor rather than performing work
    * Users found the single global COUNT too limiting for keeping track of multiple items and expected standard variable declarations
  * What did you learn from your user(s)?
    * Users questioned the necessity of using COUNT keywords instead of standard variables with operators. A single global counter is a major limitation; users suggested that trackers should be relegated to multiple variables to handle complex tasks
    * The lack of symbols and punctuation makes it difficult to visually parse loop bodies and long conditional sequences
    * Some users were able to use the language correctly once the cursor model was understood, but still found certain constructs (e.g., empty loops for cursor movement) difficult to interpret when reading code
  * Is there anything you would have done differently? Can this be done for your final user study?
    * Maybe we can allow user to declare their own counter with variables, removing COUNT keywords
    * ?

* What changes to your language design have you made so far, or are considering?
  * How does this affect the example snippets you include here?
    * We’ve updated our design on LOOP to LOOP until
      *  It creates a WHILE-style loop rather than a static linear scan
      *  Users can still scan through the whole file (e.g., LOOP UNTIL EOF)
      * Users can bind loops to variables (e.g., LOOP UNTIL COUNT HITS 5).
      * Users can bind loops to pattern matching (e.g., LOOP UNTIL MATCH "CAT").
    * Nested loop
* Any changes to your project timeline/plan that you need to make?
* Are there new tests you can write now, based on your current project status?
  * How can your snippets be made into unit tests, and for which component(s)?
    * By using snippets from the syntax doc as test cases, ensure that the "official" way of using the DSL is always functional, e.g. missing close tag keywords
    * Case sensitivity
  * What about planned error handling in your components? Tests for these?
    * Syntax that user has made in the study can be great test cases to help us to build a robust DSL

## Meeting notes
### We are planning for the following changes
- Allow users to manually move the cursor forward or backward, by getting the curent cursor index and math operation with variable/number
- INSERT operations will automatically advance the cursor to the end of the inserted text
- The text file buffer will update dynamically and immediately reflect changes
- Remove specific COUNT keywords (like COUNT HITS, COUNT INC, COUNT REST) and allow user to declare their own counter variables
- Implement support for nested loops (loops inside loops) as suggested
- Update syntax to allow standard integer, string variable declarations
- Implement standard conditional checks (>, <, =) for conditional to support the change of removing COUNT

# **CHECK-IN #4**

## Status of implementation
### Component-wise progress
- Parser + lexer grammar - done 
- ParseToAST - done
- Evaluator - only skeleton
- The following components TODO
  - User interact console
  - Impl of evaluator
  - Impl of fileContext (printwriter and so on,  manipulation with text files)
  - Impl error handling
  - Ast validator
  - Evaluator test cases
### Which tests are passing, and which not?
  * Parser and lexer tests
    * Done but more edge cases can be added 
### Which extra tests still need to be written made?
 - Maybe some extra tests on our parser
 - Evaluator
 - End to end
### Plans for final user study.
#### Are there any major differences from the previous one? If so, what are the reasons?
- New syntax changes \+ functionality to reflect user feedback
#### Make sure to find suitable users (different from the first study\!)
### Planned timeline for the remaining days.
  * *Plans for integration/end-to-end testing*
    * The evaluator and its test will be done next week
      * Start debugging with more test cases
  * Be sure to test for smooth error-handling (as well as expected results working)
    * Details  error messages will show on the terminal (UI)
#### Make sure to schedule some time for bug-fixing\!
### Questions
  * In the user study, we will find at least one different user, but can we go back to the old ones just to follow up and see if it’s what they envisioned?
    * Good to take to existing user, but need to find at least one new user

## Meeting notes
- Priority on implementation over error handling (for user study)
- Tests that cover all features  (examples from the proposal) and user study

# **CHECK-IN #5**
## Status of user study
### If you've done it, what were the findings? Did it go smoothly?

  * It went smoothly; the user solved the task mostly independently, requiring only minor guidance on cursor manipulation. The user found the syntax natural and encountered no major syntax issues. The user identified and resolved a logic issue with the **REPLACE** command on their own.
  * Most confusion was semantic rather than syntactic, mainly around what REPLACE does to surrounding text and how cursor movement interacts with edits.

### What are the key elements of feedback you've learned from it?

  * The user felt the current method of using **REPLACE** combined with **INSERT** to remove text felt "hacky." They expected a dedicated **DELETE** capability.
  * They also expected REPLACE to behave like standard substitution, so we should highlight its behavior more clearly in the syntax documentation.

## Are there any last changes to your design, implementation or tests?

  * Based on the feedback that the current workaround is unintuitive, the primary change should be implementing a dedicated **DELETE** command to separate deletion from replacement

### What will these improvements enable?

* Adding **DELETE** will make the language feel less "hacky" and align with standard user expectations for text editing.
* It also makes scripts easier to read and reduces accidental overwrites when users try to express simple deletions.

## Plans for final video (possible draft version).
### Who is responsible for the rest?

* Create scripts, screenshot together and have a dedicated teammate do the recording.

### Make sure to check it for length, working sound etc.

## Planned timeline for the remaining days.

### What is there left to do?

- Implement DELETE
- Review and Update project proposal
- Add more tests with the new keyword DELETE
- Add more edge cases
- Double check if negative cases report errors correctly (also trace-able)
- Scripts, screenshot, slides if needed
- recording

## User Study
### Intro for tester

This domain specific language (DSL) is meant to be a language that allows someone to edit text files programmatically. For example, if you downloaded a bunch of text files from a database and you need to reformat them in a specific way, you can use our DSL to write a reusable script to reformat them as you like.

[**Syntax documentation with examples**](https://docs.google.com/document/d/1oFAtihccvR0gb3VM-dQjOCW9xDVdR89SK-EJw5jD0ww/edit?usp=sharing)

### Task:

Below is a "Shopping List" file. Your job is to write a script that converts the raw list items (starting with \-) into HTML list tags (\<li\>...\</li\>).

| Before                                                   | After |
|:---------------------------------------------------------| :---- |
| Shopping List: <br/>\- Apples <br/>\- Bananas <br/>\- Milk <br/>End of list. | Shopping List: <br/>\<li\>Apples\</li\> <br/>\<li\>Bananas\</li\> <br/>\<li\>Milk\</li\> <br/>End of list. |

**Instructions:**

* Read the provided Syntax Documentation (Pay close attention to how INSERT and REPLACE work\!).
* Write a script to transform the Input into the Target Output.
* Run your script. If it doesn't look right, try to debug it\!

**Hint: There are multiple ways to solve this. If one approach deletes too much text, try combining different commands\!**

—--------------------------------------------------

Follow-up questions after the task:

1. Do you feel this task is hard, easy, or in between to you?
2. Do you find the error messages are easy to understand and trace the error, helpful to debug? (If the user encounters any errors)
3. When you used REPLACE for the first time, did it behave how you expected? If not, what did you expect it to do?
4. Did you encounter any issues where text disappeared or looked wrong? How did you fix it?

## Meeting notes

- TBA