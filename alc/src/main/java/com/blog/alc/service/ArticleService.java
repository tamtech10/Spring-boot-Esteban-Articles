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
        createArticle(new Article( "titre1", "abc", "contenuA"));
        createArticle(new Article( "titre2", "bbc", "contenuB"));
        createArticle(new Article("titre3", "cbc", "contenuC"));
        createArticle(new Article("titre4", "dbc", "contenuD"));
        createArticle(new Article( "titre5", "ebc", "contenuE"));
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
