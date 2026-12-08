package org.howard.edu.lsp.finalexam.question2;

/**
 * Defines a common interface for supported document types.
 */
public interface Document {

    /**
     * Generates a document of the implemented type.
     *
     * @return the document generation message
     */
    String generate();
}