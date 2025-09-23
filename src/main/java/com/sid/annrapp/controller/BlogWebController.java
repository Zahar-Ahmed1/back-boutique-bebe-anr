package com.sid.annrapp.controller;

import com.sid.annrapp.model.Blog;
import com.sid.annrapp.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/blogs")
public class BlogWebController {

    @Autowired
    private BlogRepository blogRepository;

    // Get all blogs
    @GetMapping
    public String getAllBlogs(Model model) {
        List<Blog> blogs = blogRepository.findAll();
        model.addAttribute("blogs", blogs);
        return "blog-list";
    }

    // Get blog by ID
    @GetMapping("/{id}")
    public String getBlogById(@PathVariable Long id, Model model) {
        Optional<Blog> blog = blogRepository.findById(id);
        if (blog.isPresent()) {
            model.addAttribute("blog", blog.get());
            return "blog-details";
        } else {
            return "redirect:/blogs";
        }
    }

    // Show form to create a new blog
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("blog", new Blog());
        model.addAttribute("isNew", true);
        return "blog-form";
    }

    // Create a new blog
    @PostMapping
    public String createBlog(@ModelAttribute Blog blog, 
                           @RequestParam(required = false) String tagsText) {
        // Set creation and update dates
        if (blog.getCreatedAt() == null) {
            blog.setCreatedAt(new Date());
        }
        blog.setUpdatedAt(new Date());

        // Process tags
        processTags(blog, tagsText);

        blogRepository.save(blog);
        return "redirect:/blogs";
    }

    // Show form to edit a blog
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Blog> blog = blogRepository.findById(id);
        if (blog.isPresent()) {
            model.addAttribute("blog", blog.get());
            model.addAttribute("isNew", false);
            return "blog-form";
        } else {
            return "redirect:/blogs";
        }
    }

    // Update a blog
    @PostMapping("/{id}")
    public String updateBlog(@PathVariable Long id, @ModelAttribute Blog blog,
                           @RequestParam(required = false) String tagsText) {
        if (!blogRepository.existsById(id)) {
            return "redirect:/blogs";
        }

        blog.setId(id);
        blog.setUpdatedAt(new Date());

        // Process tags
        processTags(blog, tagsText);

        blogRepository.save(blog);
        return "redirect:/blogs/" + id;
    }

    // Helper method to process tags
    private void processTags(Blog blog, String tagsText) {
        // Process tags (comma separated)
        if (tagsText != null && !tagsText.trim().isEmpty()) {
            List<String> tags = Arrays.asList(tagsText.split(","))
                    .stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            blog.setTags(tags);
        }
    }

    // Delete a blog
    @GetMapping("/{id}/delete")
    public String deleteBlog(@PathVariable Long id) {
        if (blogRepository.existsById(id)) {
            blogRepository.deleteById(id);
        }
        return "redirect:/blogs";
    }

    // Get blogs by category
    @GetMapping("/category/{category}")
    public String getBlogsByCategory(@PathVariable String category, Model model) {
        List<Blog> blogs = blogRepository.findByCategory(category);
        model.addAttribute("blogs", blogs);
        model.addAttribute("filterType", "category");
        model.addAttribute("filterValue", category);
        return "blog-list";
    }

    // Get blogs by author
    @GetMapping("/author/{author}")
    public String getBlogsByAuthor(@PathVariable String author, Model model) {
        List<Blog> blogs = blogRepository.findByAuthor(author);
        model.addAttribute("blogs", blogs);
        model.addAttribute("filterType", "author");
        model.addAttribute("filterValue", author);
        return "blog-list";
    }

    // Get blogs by tag
    @GetMapping("/tag/{tag}")
    public String getBlogsByTag(@PathVariable String tag, Model model) {
        List<Blog> blogs = blogRepository.findByTagsContaining(tag);
        model.addAttribute("blogs", blogs);
        model.addAttribute("filterType", "tag");
        model.addAttribute("filterValue", tag);
        return "blog-list";
    }
}