package com.votingsystem.service;

import com.votingsystem.model.Party;
import com.votingsystem.model.User;
import com.votingsystem.model.Vote;
import com.votingsystem.repository.PartyRepository;
import com.votingsystem.repository.UserRepository;
import com.votingsystem.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final UserRepository userRepository;
    private final PartyRepository partyRepository;

    public VoteService(VoteRepository voteRepository, UserRepository userRepository, PartyRepository partyRepository) {
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
        this.partyRepository = partyRepository;
    }

    @Transactional
    public void castVote(User user, Long partyId) {
        user.setHasVoted(true);
        userRepository.save(user);

        Party party = partyRepository.findById(partyId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid party Id:" + partyId));

        Vote vote = new Vote();
        vote.setUser(user);
        vote.setParty(party);
        vote.setVotingTime(LocalDateTime.now());
        voteRepository.save(vote);
    }

    public Map<String, Long> getResults() {
        List<Map<String, Object>> resultsList = voteRepository.countVotesByParty();
        Map<String, Long> results = new LinkedHashMap<>();
        for (Map<String, Object> row : resultsList) {
            results.put((String) row.get("partyName"), (Long) row.get("voteCount"));
        }
        return results;
    }
}
