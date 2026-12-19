package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.DynamoJournalEntry;
import net.engineeringdigest.journalApp.service.DynamoJournalEntryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dynamo/journal")
public class DynamoJournalEntryController {

    private final DynamoJournalEntryService entryService;

    public DynamoJournalEntryController(
            DynamoJournalEntryService entryService) {
        this.entryService = entryService;
    }

    // Create journal entry
    @PostMapping("/{userId}")
    public ResponseEntity<String> createEntry(
            @PathVariable String userId,
            @RequestBody DynamoJournalEntry entry) {

        entryService.createEntry(userId, entry);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Journal entry created successfully!");
    }

    // Get all journal entries
    @GetMapping("/{userId}")
    public ResponseEntity<List<DynamoJournalEntry>> getAllEntries(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                entryService.getAllEntries(userId)
        );
    }

    // Get a specific journal entry
    @GetMapping("/{userId}/{entryId}")
    public ResponseEntity<DynamoJournalEntry> getEntry(
            @PathVariable String userId,
            @PathVariable String entryId) {

        DynamoJournalEntry entry =
                entryService.getEntry(userId, entryId);

        if (entry == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(entry);
    }

    // Delete journal entry
    @DeleteMapping("/{userId}/{entryId}")
    public ResponseEntity<String> deleteEntry(
            @PathVariable String userId,
            @PathVariable String entryId) {

        entryService.deleteEntry(userId, entryId);

        return ResponseEntity.ok(
                "Journal entry deleted successfully!"
        );
    }

    // Update journal entry
    @PutMapping("/{userId}/{entryId}")
    public ResponseEntity<?> updateEntry(
            @PathVariable String userId,
            @PathVariable String entryId,
            @RequestBody DynamoJournalEntry updatedEntry) {

        DynamoJournalEntry updated =
                entryService.updateEntry(userId, entryId, updatedEntry);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }
}