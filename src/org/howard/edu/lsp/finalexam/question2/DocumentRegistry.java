package org.howard.edu.lsp.finalexam.question2;

/**
 * Maintains a single application-wide count of generated documents
 * using the Singleton Pattern.
 */
public class DocumentRegistry {

    private static final DocumentRegistry instance = new DocumentRegistry();

    private int documentCount = 0;

    /**
     * Prevents external classes from creating additional registry instances.
     */
    private DocumentRegistry() {
    }

    /**
     * Returns the shared DocumentRegistry instance.
     *
     * @return the single DocumentRegistry instance
     */
    public static DocumentRegistry getInstance() {
        return instance;
    }

    /**
     * Increments the total number of successfully generated documents.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the application-wide document count.
     *
     * @return the total number of generated documents
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}