package com.example.onlineExam.Controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.onlineExam.Models.User;
import com.example.onlineExam.Services.UserServices;

import jakarta.servlet.http.HttpSession;


@Controller
public class UserController {

        @GetMapping("/")
        public String loginPage() {
            return "login";
        }
        
        @PostMapping("/login")
        public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
            User user = UserServices.authenticate(username, password);

            if (user != null) {
                session.setAttribute("user", user);
                return "redirect:/dashboard";
            } else {
                return "login";
            }
        }

        @GetMapping("/logout")
        public String logout(HttpSession session) {
            session.invalidate();
            return "redirect:/";
        }
        
}
