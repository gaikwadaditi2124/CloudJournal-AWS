package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    public void saveEntry(JournalEntry journalEntry, String userName){
        User user =userService.findByUserName(userName);
        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryRepository.save(journalEntry);
        user.getJournalEntries().add(saved);
        userService.saveEntry(user);
    }

    public List <JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

//    public void deleteById(ObjectId id){
//        journalEntryRepository.deleteById(id);
//    }

    public boolean deleteById(ObjectId id, String userName) {

        Optional<JournalEntry> entry = journalEntryRepository.findById(id);

        if (entry.isEmpty()) {
            return false;
        }

        User user = userService.findByUserName(userName);

        if (user == null || user.getJournalEntries() == null) {
            return false;
        }

        boolean removed = user.getJournalEntries().removeIf(
                x -> x.getId().equals(id)
        );

        if (!removed) {
            return false;
        }

        userService.saveEntry(user);
        journalEntryRepository.deleteById(id);

        return true;
    }
}
