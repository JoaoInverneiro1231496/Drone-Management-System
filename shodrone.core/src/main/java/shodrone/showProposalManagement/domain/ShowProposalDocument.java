package shodrone.showProposalManagement.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;

@Embeddable
public class ShowProposalDocument implements ValueObject {

    /**
     * The file name of the generated Show Proposal Document.
     */
    private String fileName;


    /**
     * Constructs a new {@code ShowProposalDocument} with the specified file name.
     *
     * @param fileName  the file name
     * @throws IllegalArgumentException if the file name is {@code null}
     */
    public ShowProposalDocument(String fileName) {
        Preconditions.noneNull(fileName);
        this.fileName = fileName;
    }

    /**
     * Protected no-args constructor for JPA use only.
     */
    protected ShowProposalDocument() {
        // for ORM only
    }

    /**
     * Static factory method to create a {@code ShowProposalDocument} instance.
     *
     * @param fileName the fileName of the Show Proposal Document
     * @return a new {@code ShowProposalDocument} instance
     */
    public static ShowProposalDocument valueOf(String fileName) {
        return new ShowProposalDocument(fileName);
    }

    /**
     * Returns the document file name as a string.
     *
     * @return the fileName
     */
    @Override
    public String toString() {
        return fileName;
    }

    /**
     * Determines equality based on the fileName string.
     *
     * @param o the object to compare
     * @return {@code true} if both objects have the same name value
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShowProposalDocument)) return false;
        ShowProposalDocument that = (ShowProposalDocument) o;
        return this.fileName.equals(that.fileName);
    }

    /**
     * Returns a hash code based on the fileName string.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return this.fileName.hashCode();
    }
}
