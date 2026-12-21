package io.github.rennabeeran.orumi.couple;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.DayOfWeek;
import java.time.Instant;

@Entity
@Table(name = "couples")
public class Couple {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CoupleStatus status = CoupleStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek weekStartsOn = DayOfWeek.MONDAY;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    public Couple() {}

    public Long getId() {
        return id;
    }

    public CoupleStatus getStatus() {
        return status;
    }

    public DayOfWeek getWeekStartsOn() {
        return weekStartsOn;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
