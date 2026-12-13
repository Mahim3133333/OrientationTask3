
# Orientation Task 3

## Question 1

First, I need to collect the ages of the students.
Then I count how many students have each age.

I calculate the percentage for each age and make
a cumulative percentage table.

After that, I generate a random number between
1 and 100. I use the table to find the matching age.

I repeat this process 1000 times and count how
many times each age appears.

Finally, I compare the generated percentages
with the original percentages.

## Question 2

I used arrays and random numbers to generate
1000 age values.

I used the example age distribution from the
course material because I did not have the
actual age data of our group.

I tested the program with seed 10 and seed 20.

| Age | Seed 10 | Seed 20 |
| --- | --- | --- |
| 25 | 69 | 83 |
| 26 | 48 | 54 |
| 28 | 21 | 21 |
| 30 | 17 | 19 |
| 35 | 16 | 17 |

These are some of my test results.

The results are different because I used
different seeds.

## Question 3

A Singleton class has a private constructor.

Because of this, we cannot create a new object
from outside the class using new.

We use the getInstance() method to get the
same object every time.

## Question 4

### Normal distribution

Most values are close to the average.
For example, human heights can be approximately
normally distributed.

### Exponential distribution

This distribution can be used to generate
the time between customer arrivals when
customers arrive independently at a constant rate.

### Uniform distribution

Values within a given range are equally likely.
For example, we can use it for a service time
between 2 and 5 minutes if no time is more
likely than another.

### References

https://www2.math.upenn.edu/~ancoop/103/ss-prob.html

https://openstax.org/books/introductory-statistics/pages/5-3-the-exponential-distribution

https://educatus.github.io/simulation-book/chapter5.html

## Question 5

I created a Clock class using the Singleton pattern.

I tested it with two Clock references.
Both showed the same time of 20.0.

Same clock: true

## Question 6

I used ArrivalProcess to generate 10 arrival events.

I used the Negexp distribution from the
eduni.distributions library.

The clock is updated after each new event.

## Question 7

I generated 10 arrival events and created
10 customers.

I added the customers to the service point queue
and moved the clock forward by 5 time units.

Some of my test results:

- Customer 9: 7.3008 time units
- Customer 10: 5.0 time units

The last customer spent 5 time units in the system.

The program finished without errors.
