package io.github.rennabeeran.orumi.couple;

import io.github.rennabeeran.orumi.auth.User;
import jakarta.persistence.*;

@Entity
@Table(name = "couple_members")
public class CoupleMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "couple_id", nullable = false)
    private Couple couple;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    protected CoupleMember() {}

    public CoupleMember(Couple couple, User user) {
        this.couple = couple;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public Couple getCouple() {
        return couple;
    }

    public User getUser() {
        return user;
    }
}
