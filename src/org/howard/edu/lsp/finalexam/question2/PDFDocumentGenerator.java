package org.howard.edu.lsp.finalexam.question2;

/**
 * Implements the factory method for creating PDF documents.
 */
public class PDFDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a PDF document.
     *
     * @return a new PDFDocument instance
     */
    @Override
    protected Document createDocument() {
        return new PDFDocument();
    }
}