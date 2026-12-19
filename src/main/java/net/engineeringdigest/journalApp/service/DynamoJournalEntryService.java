package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.DynamoJournalEntry;
import net.engineeringdigest.journalApp.repository.DynamoJournalEntryRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class DynamoJournalEntryService {

    private final DynamoJournalEntryRepository entryRepository;

    public DynamoJournalEntryService(
            DynamoJournalEntryRepository entryRepository) {
        this.entryRepository = entryRepository;
    }

    // Create a journal entry
    public void createEntry(String userId, DynamoJournalEntry entry) {

        entry.setUserId(userId);
        entry.setEntryId(UUID.randomUUID().toString());
        entry.setDate(LocalDateTime.now().toString());

        entryRepository.saveEntry(entry);
    }

    // Get all entries of a user
    public List<DynamoJournalEntry> getAllEntries(String userId) {

        return entryRepository.findByUserId(userId);
    }

    // Get one specific entry
    public DynamoJournalEntry getEntry(String userId, String entryId) {

        return entryRepository.findByUserIdAndEntryId(userId, entryId);
    }

    // Delete an entry
    public void deleteEntry(String userId, String entryId) {

        entryRepository.deleteEntry(userId, entryId);
    }

    // Update an existing journal entry
    public DynamoJournalEntry updateEntry(
            String userId,
            String entryId,
            DynamoJournalEntry updatedEntry) {

        updatedEntry.setUserId(userId);
        updatedEntry.setEntryId(entryId);
        updatedEntry.setDate(LocalDateTime.now().toString());

        return entryRepository.updateEntry(updatedEntry);
    }
}