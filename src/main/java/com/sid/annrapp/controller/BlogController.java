package com.sid.annrapp.controller;

import com.sid.annrapp.model.Blog;
import com.sid.annrapp.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blogs")
@CrossOrigin(origins = "*")
public class BlogController {

    @Autowired
    private BlogRepository blogRepository;

    // Get all blogs
    @GetMapping
    public ResponseEntity<List<Blog>> getAllBlogs() {
        List<Blog> blogs = blogRepository.findAll();
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }

    // Get blog by ID
    @GetMapping("/{id}")
    public ResponseEntity<Blog> getBlogById(@PathVariable Long id) {
        Optional<Blog> blog = blogRepository.findById(id);
        return blog.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Create a new blog
    @PostMapping
    public ResponseEntity<Blog> createBlog(@RequestBody Blog blog) {
        // Set creation and update dates
        if (blog.getCreatedAt() == null) {
            blog.setCreatedAt(new Date());
        }
        blog.setUpdatedAt(new Date());
        
        Blog savedBlog = blogRepository.save(blog);
        return new ResponseEntity<>(savedBlog, HttpStatus.CREATED);
    }

    // Update a blog
    @PutMapping("/{id}")
    public ResponseEntity<Blog> updateBlog(@PathVariable Long id, @RequestBody Blog blog) {
        if (!blogRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        blog.setId(id);
        blog.setUpdatedAt(new Date());
        Blog updatedBlog = blogRepository.save(blog);
        return new ResponseEntity<>(updatedBlog, HttpStatus.OK);
    }

    // Delete a blog
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteBlog(@PathVariable Long id) {
        if (!blogRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        
        blogRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // Get blogs by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Blog>> getBlogsByCategory(@PathVariable String category) {
        List<Blog> blogs = blogRepository.findByCategory(category);
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }

    // Get blogs by author
    @GetMapping("/author/{author}")
    public ResponseEntity<List<Blog>> getBlogsByAuthor(@PathVariable String author) {
        List<Blog> blogs = blogRepository.findByAuthor(author);
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }

    // Get blogs by title containing keyword
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<Blog>> getBlogsByTitleContaining(@PathVariable String keyword) {
        List<Blog> blogs = blogRepository.findByTitleContaining(keyword);
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }

    // Get blogs by tag
    @GetMapping("/tag/{tag}")
    public ResponseEntity<List<Blog>> getBlogsByTag(@PathVariable String tag) {
        List<Blog> blogs = blogRepository.findByTagsContaining(tag);
        return new ResponseEntity<>(blogs, HttpStatus.OK);
    }
}