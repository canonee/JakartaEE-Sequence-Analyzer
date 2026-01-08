package entity;

import jakarta.persistence.*;

/**
 * Entity representing the type of a sequence.
 * <p>
 * This table stores predefined sequence types (e.g. ARITHMETIC, GEOMETRIC, NEITHER).
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@Entity
@Table(name = "sequence_type")
public class SequenceTypeEntity {

    /**
     * Primary key.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the sequence type.
     */
    @Column(nullable = false, unique = true)
    private String name;

    /**
     * Default constructor.
     */
    public SequenceTypeEntity() {
    }

    /**
     * Constructor with parameters.
     *
     * @param name the name of the sequence type
     */
    public SequenceTypeEntity(String name) {
        this.name = name;
    }

    // Getters and setters

    /**
     * Gets the ID of the sequence type.
     *
     * @return the ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the ID of the sequence type.
     *
     * @param id the new ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the name of the sequence type.
     *
     * @return the name of the sequence type
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the sequence type.
     *
     * @param name the new name of the sequence type
     */
    public void setName(String name) {
        this.name = name;
    }
}
