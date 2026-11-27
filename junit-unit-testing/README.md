# JUnit Unit Testing

JUnit examples cover calculator operations, audiobook price rules, and the distinction between test failures and errors.

## Answers to questions:
### Question 3.1
Yes, tests stop working when @BeforeEach annotation is substituted with @BeforeAll. JUnit requires all methods to be static when using @BeforeAll, here a Class Configuration error occurs and tests do not work.

### Question 4.1
test1 (using assert) is marked as Failure, while test2 (using throw) causes an error.

### Question 4.2
JUnit expects an AssertionError object to determine that a test has failed in the Failure category.

### Question 5.1 
Path analysis is a white-box testing.

### Question 5.2
4 (customer can be a subscriber, has a silver status, has a gold status, or no status - default case)
