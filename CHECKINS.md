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
