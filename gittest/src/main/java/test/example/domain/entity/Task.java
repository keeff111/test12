package test.example.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Task {

    @Id @GeneratedValue
    private Long id;

    private String title;

    private boolean done;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDateTime createdAt;

    public Task(String title, Priority priority) {
        this.title = title;
        this.priority = priority;
        this.done = false;
        this.createdAt = LocalDateTime.now();
    }

    public void markDone() {
        this.done = true;
    }

    public void changePriority(Priority priority) {
        this.priority = priority;
    }

    public void changeTitle(String title) {
        this.title = title;
    }
}

