# Question 2 — Object-Oriented Design and Refactoring

## Part C — Design Explanation and Justification

### Pattern Identification

The two design patterns used are the Factory Method Pattern and the Singleton Pattern.

The Factory Method Pattern is implemented through the abstract `DocumentGenerator` class and its `createDocument()` method.  The `PDFDocumentGenerator`, `WordDocumentGenerator`, and `TextDocumentGenerator` subclasses override this method to create their respective document objects.  Each document class implements the `Document` interface.

The Singleton Pattern is implemented in the `DocumentRegistry` class.  A private constructor prevents additional instances from being created, while the static `getInstance()` method provides access to the single shared instance.

### Design Justification

I selected the Factory Method Pattern to separate document creation from document generation.  The original implementation relied on conditional statements to determine which document type to generate.  The refactored implementation uses inheritance and polymorphism, allowing new document types to be introduced without modifying existing generator classes.

I selected the Singleton Pattern because the application requires a single, application-wide document count.  This eliminates the inconsistent counts produced by the original implementation, where each generator maintained its own registry.

### How the Patterns Work Together

The `DocumentGenerator` class uses the factory method to create the appropriate document and delegates generation to that document object.  After successful generation, it calls `recordDocument()` on the shared `DocumentRegistry` instance.

Together, these patterns allow document creation to remain flexible while keeping document counting consistent across all generators.

## Part D — Requirements Evolution

To support HTML and CSV documents, I would make the following changes:

- Create an `HTMLDocument` class that implements the `Document` interface.
- Create a `CSVDocument` class that implements the `Document` interface.
- Implement `generate()` in each new document class to return its respective generation message.
- Create an `HTMLDocumentGenerator` class that extends `DocumentGenerator` and overrides `createDocument()` to return an `HTMLDocument` instance.
- Create a `CSVDocumentGenerator` class that extends `DocumentGenerator` and overrides `createDocument()` to return a `CSVDocument` instance.

The existing document classes, generator classes, `Document` interface, and `DocumentRegistry` would remain unchanged.  Both new generators would inherit the shared registry functionality from `DocumentGenerator`, ensuring that all document types contribute to the same application-wide count.

Additional JUnit tests could verify the new generation messages and their contribution to the shared document count.