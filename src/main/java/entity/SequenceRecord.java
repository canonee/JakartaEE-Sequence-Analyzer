package entity;

import jakarta.persistence.*;

/**
 * Entity representing a checked sequence.
 * <p>
 * This table stores the user-entered sequence (as a String) along with a reference to its detected type.
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@Entity
@Table(name = "sequence_record")
public class SequenceRecord {

    /**
     * Primary key.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The sequence entered by the user (e.g. "1 3 5 7 9").
     */
    @Column(nullable = false)
    private String sequence;

    /**
     * Many-to-one relationship to the sequence type.
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "sequence_type_id")
    private SequenceTypeEntity sequenceType;
    
    /**
     * Default constructor.
     */
    public SequenceRecord() {
    }

    /**
     * Constructor with parameters.
     *
     * @param sequence     the user-entered sequence
     * @param sequenceType the type of the sequence
     */
    public SequenceRecord(String sequence, SequenceTypeEntity sequenceType) {
        this.sequence = sequence;
        this.sequenceType = sequenceType;
    }

    // Getters and setters

    /**
     * Gets the ID of the record.
     *
     * @return the ID of the sequence record
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the ID of the record.
     *
     * @param id the new ID of the sequence record
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the user-entered sequence.
     *
     * @return the sequence
     */
    public String getSequence() {
        return sequence;
    }
    
    /**
     * Sets the user-entered sequence.
     *
     * @param sequence the new sequence
     */
    public void setSequence(String sequence) {
        this.sequence = sequence;
    }

    /**
     * Gets the type of the sequence.
     *
     * @return the sequence type
     */
    public SequenceTypeEntity getSequenceType() {
        return sequenceType;
    }

    /**
     * Sets the type of the sequence.
     *
     * @param sequenceType the new sequence type
     */
    public void setSequenceType(SequenceTypeEntity sequenceType) {
        this.sequenceType = sequenceType;
    }
}
