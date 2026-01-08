package service;

import entity.SequenceRecord;
import entity.SequenceTypeEntity;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * Stateless EJB responsible for saving and retrieving sequence records.
 * <p>
 * Provides methods to save a sequence record (with its type) into the database and to retrieve all saved records.
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@Stateless
public class SequenceRecordService {

    /**
     * The EntityManager injected for persistence operations.
     */
    @PersistenceContext(unitName = "Zadanie8PU")
    private EntityManager em;

    /**
     * Saves a new sequence record into the database.
     * <p>
     * First, it looks for an existing sequence type with the given name. If none is found, it creates one.
     * Then, it persists the new record.
     * </p>
     *
     * @param sequence         the user-entered sequence as a String
     * @param sequenceTypeName the detected type (e.g. "ARITHMETIC", "GEOMETRIC", "NEITHER")
     */
    public void saveSequenceRecord(String sequence, String sequenceTypeName) {
        TypedQuery<SequenceTypeEntity> query = em.createQuery(
            "SELECT s FROM SequenceTypeEntity s WHERE s.name = :name", SequenceTypeEntity.class);
        query.setParameter("name", sequenceTypeName);
        List<SequenceTypeEntity> types = query.getResultList();
        SequenceTypeEntity typeEntity;
        if (types.isEmpty()) {
            typeEntity = new SequenceTypeEntity(sequenceTypeName);
            em.persist(typeEntity);
        } else {
            typeEntity = types.get(0);
        }
        SequenceRecord record = new SequenceRecord(sequence, typeEntity);
        em.persist(record);
    }

    /**
     * Retrieves all saved sequence records.
     *
     * @return a list of {@link SequenceRecord} entities
     */
    public List<SequenceRecord> getAllSequenceRecords() {
        TypedQuery<SequenceRecord> query = em.createQuery(
            "SELECT r FROM SequenceRecord r", SequenceRecord.class);
        return query.getResultList();
    }
}
