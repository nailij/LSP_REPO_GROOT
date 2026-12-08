package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines the common document generation process using
 * the Factory Method Pattern and a shared document registry.
 */
public abstract class DocumentGenerator {

    private final DocumentRegistry registry = DocumentRegistry.getInstance();

    /**
     * Creates a document of the appropriate type.
     *
     * @return the created document
     */
    protected abstract Document createDocument();

    /**
     * Generates a document and records its successful generation
     * in the shared registry.
     *
     * @return the document generation message
     */
    public String generate() {
        Document document = createDocument();
        String result = document.generate();

        registry.recordDocument();

        return result;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return the total number of generated documents
     */
    public int getDocumentCount() {
        return registry.getDocumentCount();
    }
}