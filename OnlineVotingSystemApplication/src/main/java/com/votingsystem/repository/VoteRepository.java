package com.votingsystem.repository;

import com.votingsystem.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    @Query("SELECT p.name as partyName, COUNT(v) as voteCount FROM Vote v JOIN v.party p GROUP BY p.name")
    List<Map<String, Object>> countVotesByParty();
}
