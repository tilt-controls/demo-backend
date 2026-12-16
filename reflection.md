## Question 1:
Despite the repository answering whether the email is taken, it should not decide what to do with it.
Testing the answer or result and deciding what decision to make are two different things. 
## Question 2:
It updates the email of the test candidate to one that is already taken, making it a duplicate. You could fix this by adding the same try catch exception to the put method.
## Question 3:
It is a 409 conflict because there are two conflicting emails, they can not be duplicates. A 400 would mean there is an error with the method, either returning a wrong data type or formatted wrong. 500 would mean something unexpected with the server happened or lost connection to it. 