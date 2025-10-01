package com.votingsystem.controller;

import com.votingsystem.model.User;
import com.votingsystem.model.Vote;
import com.votingsystem.repository.UserRepository;
import com.votingsystem.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private VoteRepository voteRepository;

    @GetMapping("/")
    public String home(Model model) {
        // --- Leaderboard Logic ---
        List<Vote> votes = voteRepository.findAll();
        Map<String, Long> results = votes.stream()
                .collect(Collectors.groupingBy(v -> v.getParty().getName(), Collectors.counting()));

        // Sort the results by votes in descending order
        Map<String, Long> sortedResults = results.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, java.util.LinkedHashMap::new));

        model.addAttribute("results", sortedResults);
        return "index";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model){
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user){
        user.setRole("ROLE_USER");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "redirect:/login?registered";
    }

    @GetMapping("/login")
    public String showLoginForm(){
        return "login";
    }
}

