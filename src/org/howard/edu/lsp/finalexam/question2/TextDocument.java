package org.howard.edu.lsp.finalexam.question2;

/**
 * Represents a Text document and its generation behavior.
 */
public class TextDocument implements Document {

    /**
     * Generates a Text document.
     *
     * @return the Text document generation message
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}