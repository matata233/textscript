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