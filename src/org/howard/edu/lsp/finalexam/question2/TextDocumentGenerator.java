package org.howard.edu.lsp.finalexam.question2;

/**
 * Implements the factory method for creating Text documents.
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a Text document.
     *
     * @return a new TextDocument instance
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}