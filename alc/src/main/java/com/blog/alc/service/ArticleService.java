package com.blog.alc.service;

import com.blog.alc.model.Article;
import com.blog.alc.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

//    Lister tous les articles
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

//    Obtenir un article par son ID
    public Optional<Article> getArticleById(Long id)  {
        return articleRepository.findById(id);
    }

//    Créer un nouvel article
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

//    Modifier un article
    public Article updateArticle(Article updated) {
        return articleRepository.findById(updated.getId())
            .map(article -> {
                article.setTitre(updated.getTitre());
                article.setAuteur(updated.getAuteur());
                article.setContenu(updated.getContenu());
                return articleRepository.save(article);
            })
            .orElseThrow(() -> new RuntimeException("Article not found"));
    }

//    Supprimer un article
    public void deliteAricle(Long id) {
        Article article= getArticleById(id).get();
        articleRepository.delete(article);
}

//    Rechercher des articles par auteur, treba da nam izbaci listu pri pretrazi
    public List<Article> rechercherParAuteur(String auteur) {
        return articleRepository.findByAuteur(auteur);
    }
}
