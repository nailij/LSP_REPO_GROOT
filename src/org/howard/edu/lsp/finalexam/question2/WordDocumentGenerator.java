package org.howard.edu.lsp.finalexam.question2;

/**
 * Implements the factory method for creating Word documents.
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Word document.
     *
     * @return a new WordDocument instance
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}