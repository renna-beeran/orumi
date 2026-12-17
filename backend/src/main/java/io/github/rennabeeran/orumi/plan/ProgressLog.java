package io.github.rennabeeran.orumi.plan;


import io.github.rennabeeran.orumi.auth.User;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "progress_logs")
public class ProgressLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plan_item_id", nullable = false)
    private PlanItem planItem;

    @Column(nullable = false)
    private LocalDate doneOn;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, unique = true, length = 36)
    private String requestId;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected ProgressLog() {}

    public ProgressLog(User user, PlanItem planItem, LocalDate doneOn, BigDecimal amount, String requestId) {
        this.user = user;
        this.planItem = planItem;
        this.doneOn = doneOn;
        this.amount = amount;
        this.requestId = requestId;
    }

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public PlanItem getPlanItem() {
        return planItem;
    }

    public LocalDate getDoneOn() {
        return doneOn;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getRequestId() {
        return requestId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
