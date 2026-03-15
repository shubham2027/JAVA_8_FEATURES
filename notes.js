// java 8 features 
    
// Lambda Expressions: Enable functional programming by allowing you to treat functionality as a method argument or pass a block of code.
    // Advantages of Lambda expressions :
        // Concise and Readable Code: Reduces boilerplate code, making it easier to read and maintain.
        // Functional Programming: Facilitates functional programming paradigms in Java.
        // Improved Collection Handling: Simplifies operations on collections using the Stream API.
        // Enhanced Productivity: Reduces development time by minimizing code verbosity.

// Functional Interfaces: Interfaces with a single abstract method, which can be implemented using lambda expressions.


// Types of functional interfaces:
    // Consumer<T>: Represents an operation that takes a single argument of type T and returns no result.
    // Predicate<T>: Represents a boolean-valued function of one argument.
    // Supplier<T>: Represents a supplier of results of type T.
    // Function<T, R>: Represents a function that takes an argument of type T and returns a result of type R.


//Stream API: Provides a way to process sequences of elements (like collections) in a functional style.
            // does not store data, but operates on the source data structure (like a collection) to produce a result.
            // Intermediate Operations: Transformations that return a new stream (e.g., filter, map, sorted).
            // Terminal Operations: Produce a result or a side effect (e.g., collect, forEach, reduce).
            // Parallel Processing: Supports parallel execution of stream operations for improved performance.

    // Advantages of Stream API:
        // Declarative Code: Allows you to express complex data processing queries in a clear and concise manner.
        // Parallel Processing: Supports parallel execution of operations, improving performance on multi-core processors.
        // Lazy Evaluation: Operations are not executed until a terminal operation is invoked, optimizing performance.
        // Chaining Operations: Enables chaining multiple operations together for more complex data transformations.

// Default Methods in Interfaces
    // Benefits of Default Methods in Interfaces:
        // Backward Compatibility: Allows adding new methods to interfaces without breaking existing implementations.
        // Code Reusability: Provides a way to share common functionality across multiple classes implementing the same interface.
        // Enhanced Interface Evolution: Facilitates the evolution of interfaces over time without disrupting existing code.