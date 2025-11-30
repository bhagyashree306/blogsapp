package dev.parvati.uniqueblogs.controller;

import dev.parvati.uniqueblogs.model.Blog;
import dev.parvati.uniqueblogs.model.Comment;
import dev.parvati.uniqueblogs.service.ApiClientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/blogs")
public class BlogController {

    private final ApiClientService api;

    public BlogController(ApiClientService api){
        this.api = api;
    }

    @GetMapping
    public String list(@RequestParam(required=false) String q,
                       @RequestParam(required=false) String sort,
                       Model m){
        List<Blog> blogs = api.searchBlogs(q);
        blogs = api.sortBlogs(blogs, sort);
        m.addAttribute("blogs", blogs);
        m.addAttribute("q", q);
        m.addAttribute("sort", sort);
        return "blogs/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Integer id, Model m){
        List<Blog> all = api.fetchAllBlogs();
        Blog b = all.stream().filter(x -> id.equals(x.getId())).findFirst().orElse(null);
        if(b==null){
            m.addAttribute("error", "Blog not found");
            return "blogs/view";
        }
        List<Comment> comments = api.fetchCommentsForPost(id);
        m.addAttribute("blog", b);
        m.addAttribute("comments", comments);
        return "blogs/view";
    }
}
