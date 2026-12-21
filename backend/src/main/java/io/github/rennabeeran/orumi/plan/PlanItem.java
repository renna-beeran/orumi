package io.github.rennabeeran.orumi.plan;

import io.github.rennabeeran.orumi.auth.User;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "plan_items")
public class PlanItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "plan_id", nullable = false)
    private Plan plan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Enumerated(EnumType.STRING)
    private SharedMode sharedMode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemType type;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal target;

    @Column(nullable = false, length = 30)
    private String unit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemSize size;

    @Column(nullable = false)
    private boolean excused = false;

    @Column(nullable = false)
    private boolean visibleToPartner;

    protected PlanItem() {}

    public PlanItem(Plan plan, User owner, SharedMode sharedMode, ItemType type,
                    String title, BigDecimal target, String unit, ItemSize size, boolean visibleToPartner) {
        this.plan = plan;
        this.owner = owner;
        this.sharedMode = sharedMode;
        this.type = type;
        this.title = title;
        this.target = target;
        this.unit = unit;
        this.size = size;
        this.visibleToPartner = visibleToPartner;
    }

    public Long getId() {
        return id;
    }

    public Plan getPlan() {
        return plan;
    }

    public User getOwner() {
        return owner;
    }

    public SharedMode getSharedMode() {
        return sharedMode;
    }

    public ItemType getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getTarget() {
        return target;
    }

    public String getUnit() {
        return unit;
    }

    public ItemSize getSize() {
        return size;
    }

    public boolean isExcused() {
        return excused;
    }

    public boolean isVisibleToPartner() {
        return visibleToPartner;
    }
}
