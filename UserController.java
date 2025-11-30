package dev.parvati.uniqueblogs.controller;

import dev.parvati.uniqueblogs.model.User;
import dev.parvati.uniqueblogs.model.Blog;
import dev.parvati.uniqueblogs.service.ApiClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {
    private final ApiClientService api;
    public UserController(ApiClientService api){ this.api = api; }

    @GetMapping
    public String list(@RequestParam(required=false) String q,
                       @RequestParam(required=false) String sort,
                       Model m){
        List<User> users = api.searchUsers(q);
        users = api.sortUsers(users, sort);
        m.addAttribute("users", users);
        m.addAttribute("q", q);
        m.addAttribute("sort", sort);
        return "users/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Integer id, Model m){
        User u = api.fetchUser(id).orElse(null);
        if(u==null){
            m.addAttribute("error", "User not found");
            return "users/view";
        }
        List<Blog> posts = api.fetchPostsByUser(id);
        m.addAttribute("user", u);
        m.addAttribute("posts", posts);
        return "users/view";
    }
}
