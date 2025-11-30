package dev.parvati.uniqueblogs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Model m){
        m.addAttribute("appName", "Unique Blogs App");
        return "home";
    }
}
