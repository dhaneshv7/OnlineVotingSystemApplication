package com.votingsystem.controller;

import com.votingsystem.model.Party;
import com.votingsystem.model.User;
import com.votingsystem.repository.PartyRepository;
import com.votingsystem.repository.UserRepository;
import com.votingsystem.service.VoteService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class VoteController {

    private final PartyRepository partyRepository;
    private final VoteService voteService;
    private final UserRepository userRepository;

    public VoteController(PartyRepository partyRepository, VoteService voteService, UserRepository userRepository) {
        this.partyRepository = partyRepository;
        this.voteService = voteService;
        this.userRepository = userRepository;
    }

    @GetMapping("/vote")
    public String showVotePage(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);

        if (user.isHasVoted()) {
            return "redirect:/results?voted";
        }

        // This line is crucial: It gets all parties.
        List<Party> parties = partyRepository.findAll();

        // This line passes the list to your HTML page.
        model.addAttribute("parties", parties);
        return "vote";
    }

    @PostMapping("/vote")
    public String castVote(@RequestParam Long partyId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);

        if (user.isHasVoted()) {
            return "redirect:/results?alreadyVoted";
        }

        voteService.castVote(user, partyId);
        return "redirect:/results";
    }

    @GetMapping("/results")
    public String showResults(Model model) {
        Map<String, Long> results = voteService.getResults();
        model.addAttribute("results", results);
        return "results";
    }
}
