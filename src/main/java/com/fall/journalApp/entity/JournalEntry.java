package com.fall.journalApp.entity;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "journal_entries")
@Getter @Setter
public class JournalEntry {
    @Id
    private ObjectId id;

    @NotBlank(message = "Title must not be empty")
    private String title;

    @NotBlank(message="Category must not be empty")
    private String content;

    private LocalDateTime date;

}
