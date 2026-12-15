# Java Coding Set 3

Solutions for all 10 problems in the uploaded *Coding Problems in Java – Set 3* PDF.

1. Multilevel Inheritance with Constructor Chaining
2. Method Overloading with Type Promotion and Ambiguity
3. Overriding with `super` and Runtime Polymorphism
4. Overloading vs Overriding — Predict the Output
5. Banking System with Method Overriding
6. Employee Payroll with Different Compensation Models
7. Covariant Return Types in Overriding
8. Shape Hierarchy with Overloaded Constructors and Methods
9. Exception Handling in an Overridden Method
10. E-Commerce Order Processing — Integrated OOP Challenge

## Compile and run

Each program is a separate Java file. Open a terminal in this folder and run, for example:

```bash
javac MultilevelInheritanceConstructorChaining.java
java MultilevelInheritanceConstructorChaining
```

Use the matching filename and class name for each program. A JDK is required.

## Notes

- Program 4 demonstrates that overload selection is based on the reference's compile-time type, while overriding is selected at runtime.
- Program 9 shows subclasses handling exceptions or declaring the same checked exception; an overriding method cannot broaden the checked exception contract.
- Program 10 validates positive payment amounts and processes different payment subclasses through `Payment` references.
