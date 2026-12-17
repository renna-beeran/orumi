package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.couple.Couple;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "plans", uniqueConstraints = @UniqueConstraint(
        name = "uk_plan_couple_period_starts",
        columnNames = {"couple_id", "period", "starts_on"}))
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "couple_id", nullable=false)
    private Couple couple;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PlanPeriod period;

    @Column(nullable = false)
    private LocalDate startsOn;

    @Column(nullable = false)
    private LocalDate endsOn;

    private Instant closedAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected Plan(){}

    public Plan(Couple couple, PlanPeriod period, LocalDate startsOn, LocalDate endsOn){
        this.couple = couple;
        this.period = period;
        this.startsOn = startsOn;
        this.endsOn = endsOn;
    }

    public Long getId() {
        return id;
    }

    public Couple getCouple() {
        return couple;
    }

    public PlanPeriod getPeriod() {
        return period;
    }

    public LocalDate getStartsOn() {
        return startsOn;
    }

    public LocalDate getEndsOn() {
        return endsOn;
    }

    public Instant getClosedAt() {
        return closedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
