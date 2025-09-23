package com.sid.annrapp.repository;

import com.sid.annrapp.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {
    List<Blog> findByCategory(String category);
    List<Blog> findByAuthor(String author);
    List<Blog> findByTitleContaining(String keyword);
    List<Blog> findByTagsContaining(String tag);
}