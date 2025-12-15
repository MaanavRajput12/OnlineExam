package com.example.onlineExam.Controllers;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.onlineExam.Models.Question;
import com.example.onlineExam.Services.ExamServices;

import jakarta.servlet.http.HttpSession;



@Controller
public class ExamController {
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {
        if (session.getAttribute("user")== null){
            return "redirect:/";
        } else {
            return "dashboard";
        }
    }

    @GetMapping("/exam")
    public String exam(Model model){
        List<Question> questions= ExamServices.getQuestions();
        model.addAttribute("questions", questions);
        return "exam";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam int q1, @RequestParam int q2, @RequestParam int q3, Model model){
        int score=0;
        if (q1==2) score++;
        if (q2==1) score++;
        if (q3==1) score++;
        model.addAttribute("score", score);
        return "result";
    }
    
    
}
