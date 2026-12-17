## Question 1:
Despite the repository answering whether the email is taken, it should not decide what to do with it.
Testing the answer or result and deciding what decision to make are two different things. 
## Question 2:
It updates the email of the test candidate to one that is already taken, making it a duplicate. You could fix this by adding the same try catch exception to the put method.
## Question 3:
It is a 409 conflict because there are two conflicting emails, they can not be duplicates. A 400 would mean there is an error with the method, either returning a wrong data type or formatted wrong. 500 would mean something unexpected with the server happened or lost connection to it. 
## Adding Functionality
## Question 1: 
Spring knows which one to use because in the url you have to type beforehand if it's an email or name.
## Question 2:
If a candidate's name is null it doesn't crash my program it just skips over it, regardless of searching by name or email.
## Question 3:
A situation where you could add an endpoint to the controller without touching the service layer is when just printing something to the screen.
For example if you wanted to print a welcome banner, no logic is needed to go through the database or figure out the welcome banner.
