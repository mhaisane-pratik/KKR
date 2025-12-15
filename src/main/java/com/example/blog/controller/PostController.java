package com.example.blog.controller;

import com.example.blog.entity.Post;
import com.example.blog.repository.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PostController {

    private final PostRepository repo;

    public PostController(PostRepository repo) {
        this.repo = repo;
    }

    // Redirect root to login
    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("posts", repo.findAll());
        return "dashboard";
    }

    // Add post
    @PostMapping("/post")
    public String addPost(@RequestParam String title,
                          @RequestParam String content,
                          @RequestParam String author) {

        Post post = new Post();
        post.setTitle(title);
        post.setContent(content);
        post.setAuthor(author);

        repo.save(post);
        return "redirect:/dashboard";
    }

    // Update post
    @PostMapping("/update")
    public String updatePost(@RequestParam Long id,
                             @RequestParam String title,
                             @RequestParam String content,
                             @RequestParam String author) {

        Post post = repo.findById(id).orElse(null);
        if (post != null) {
            post.setTitle(title);
            post.setContent(content);
            post.setAuthor(author);
            repo.save(post);
        }
        return "redirect:/dashboard";
    }

    // Delete post
    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/dashboard";
    }
}
