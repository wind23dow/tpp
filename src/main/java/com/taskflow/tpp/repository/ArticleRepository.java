package com.taskflow.tpp.repository;
import com.taskflow.tpp.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ArticleRepository extends JpaRepository<Article, Long> {}