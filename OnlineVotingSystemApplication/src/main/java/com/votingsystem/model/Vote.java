package com.votingsystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "votes")
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "party_id", nullable = false)
    private Party party;

    private LocalDateTime votingTime;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Party getParty() { return party; }
    public void setParty(Party party) { this.party = party; }
    public LocalDateTime getVotingTime() { return votingTime; }
    public void setVotingTime(LocalDateTime votingTime) { this.votingTime = votingTime; }
}
