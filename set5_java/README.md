# Java Coding Set 5

This ZIP contains 10 separate Java programs based on the uploaded Java Coding Set 5 assignment.

## Programs
1. GenericCalculator.java — Generic calculator for Integer and Double values; handles division by zero.
2. GenericBox.java — Generic Box<T> with setValue() and getValue().
3. GenericFindMax.java — Generic findMax() method using Comparable.
4. GenericStackDemo.java — Generic stack using ArrayList with push, pop, peek and isEmpty.
5. GenericPairDemo.java — Generic Pair<K, V> for student and employee information.
6. ThreadClassDemo.java — Two threads created by extending Thread.
7. RunnableThreadDemo.java — Even and odd number threads using Runnable.
8. BankAccountSynchronization.java — Synchronized withdrawals from a shared bank account.
9. ProducerConsumer.java — Producer-consumer communication using wait() and notify().
10. JoinMethodDemo.java — Three threads coordinated using join().

## Compile and run
Open a terminal in this folder. Compile and run one program at a time, for example:

    javac GenericCalculator.java
    java GenericCalculator

Replace the filename and class name with the program you want to run. Each Java file is independent and contains its own public class and main method.

Note: Output from concurrently running threads may appear in different orders on different runs. This is normal thread scheduling behavior.
