package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.DynamoUser;

import org.springframework.stereotype.Repository;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.Key;

@Repository
public class DynamoUserRepository {

    private final DynamoDbTable<DynamoUser> userTable;

    public DynamoUserRepository(DynamoDbEnhancedClient enhancedClient) {

        this.userTable = enhancedClient.table(
                "Users",
                TableSchema.fromBean(DynamoUser.class)
        );
    }

    // Save a user
    public void saveUser(DynamoUser user) {
        userTable.putItem(user);
    }

    // Find a user using userId
    public DynamoUser findByUserId(String userId) {

        return userTable.getItem(
                Key.builder()
                        .partitionValue(userId)
                        .build()
        );
    }

    // Delete a user
    public void deleteUser(String userId) {

        userTable.deleteItem(
                Key.builder()
                        .partitionValue(userId)
                        .build()
        );
    }
}