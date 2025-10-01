package com.votingsystem.controller;

import com.votingsystem.model.Party;
import com.votingsystem.model.User;
import com.votingsystem.repository.PartyRepository;
import com.votingsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PartyRepository partyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // --- Admin Registration ---

    @GetMapping("/register")
    public String showAdminRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "admin-register";
    }

    @PostMapping("/register")
    public String registerAdmin(@ModelAttribute("user") User user, Model model) {
        // THIS BLOCK IS THE FIX: Check if username already exists
        User existingUser = userRepository.findByUsername(user.getUsername());
        if (existingUser != null) {
            // If user exists, add an error message and return to the registration form
            model.addAttribute("user", user); // Keep the entered data
            model.addAttribute("usernameError", "An account with this username already exists.");
            return "admin-register";
        }

        // If username is unique, proceed with saving the new admin
        user.setRole("ROLE_ADMIN");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "redirect:/admin/login?registered";
    }

    // --- Admin Login ---

    @GetMapping("/login")
    public String showAdminLoginForm() {
        return "admin-login";
    }

    // --- Admin Dashboard ---

    @GetMapping("/dashboard")
    public String showAdminDashboard(Model model) {
        List<Party> parties = partyRepository.findAll();
        model.addAttribute("parties", parties);
        model.addAttribute("newParty", new Party()); // For the "Add Party" form
        return "admin-dashboard";
    }

    // --- Party Management ---

    @PostMapping("/party/add")
    public String addParty(@ModelAttribute("newParty") Party party) {
        partyRepository.save(party);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/party/remove")
    public String removeParty(@RequestParam("partyId") Long partyId) {
        partyRepository.deleteById(partyId);
        return "redirect:/admin/dashboard";
    }
}

