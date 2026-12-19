package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.DynamoJournalEntry;

import org.springframework.stereotype.Repository;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.Key;

import java.util.List;
import java.util.ArrayList;

@Repository
public class DynamoJournalEntryRepository {

    private final DynamoDbTable<DynamoJournalEntry> entryTable;

    public DynamoJournalEntryRepository(DynamoDbEnhancedClient enhancedClient) {

        this.entryTable = enhancedClient.table(
                "JournalEntries",
                TableSchema.fromBean(DynamoJournalEntry.class)
        );
    }

    // Save a journal entry
    public void saveEntry(DynamoJournalEntry entry) {
        entryTable.putItem(entry);
    }

    // Find all entries belonging to a user
    public List<DynamoJournalEntry> findByUserId(String userId) {

        List<DynamoJournalEntry> entries = new ArrayList<>();

        entryTable.query(r -> r.queryConditional(
                software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional
                        .keyEqualTo(Key.builder()
                                .partitionValue(userId)
                                .build())
        )).items().forEach(entries::add);

        return entries;
    }

    // Find a specific entry
    public DynamoJournalEntry findByUserIdAndEntryId(
            String userId, String entryId) {

        return entryTable.getItem(
                Key.builder()
                        .partitionValue(userId)
                        .sortValue(entryId)
                        .build()
        );
    }

    // Delete an entry
    public void deleteEntry(String userId, String entryId) {

        entryTable.deleteItem(
                Key.builder()
                        .partitionValue(userId)
                        .sortValue(entryId)
                        .build()
        );
    }

    // Update an existing journal entry
    public DynamoJournalEntry updateEntry(DynamoJournalEntry entry) {

        DynamoJournalEntry existingEntry = findByUserIdAndEntryId(
                entry.getUserId(),
                entry.getEntryId()
        );

        if (existingEntry == null) {
            return null;
        }

        existingEntry.setTitle(entry.getTitle());
        existingEntry.setContent(entry.getContent());
        existingEntry.setDate(entry.getDate());

        entryTable.updateItem(existingEntry);

        return existingEntry;
    }
}