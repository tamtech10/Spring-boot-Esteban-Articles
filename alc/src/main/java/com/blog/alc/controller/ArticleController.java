package com.blog.alc.controller;

import com.blog.alc.model.Article;
import com.blog.alc.service.ArticleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Controller
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

//@GetMapping
//    public List<Article> getAllArticle() {  ovo vraca JSON a nama treba da vraca sablon index.html
//        return service.getAllArticles();
//    }

    //Liste tous les articles *
@GetMapping ("/")     //ova metoda ce nam vratiti index,
    public String getIndex(Model model) {
    model.addAttribute("articles", service.getAllArticles());
    return "index";
}

//    Rechercher des articles par auteur
@GetMapping("/recherche")
public String recherche(String auteur, Model model) {
    model.addAttribute("articles", service.rechercherParAuteur(auteur));
    return "index";
}

    // GET /nouveau — afficher formulaire de création *
    @GetMapping("/nouveau")
    public String nouveauFormulaire(Model model) {
        model.addAttribute("article", new Article());
        return "form-article";
    }

    // POST /nouveau — créer un article *
    @PostMapping("/nouveau")
    public String createArticle(@ModelAttribute Article article) {
        article.setCreationDateTime(new Date());
        service.createArticle(article);
        return "redirect:/";
    }

    //Voir un article *
@GetMapping("/detail/{id}")
    public String getDetails(@PathVariable Long id, Model model) {
    model.addAttribute("article", service.getArticleById(id));
    return "details";
    }

    //Formulaire de modification
@GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        Optional<Article> article = service.getArticleById(id);
        if (article.isPresent()) {
            model.addAttribute("article", article.get());
            return "form-article";
        }
    return "redirect:/";
    }

    //Modifier un article
    @PostMapping("/{id}/modifier")
    public String modifierArticle(@PathVariable Long id, @ModelAttribute Article article) {
        article.setId(id);
        service.updateArticle(article);
        return "redirect:/";
    }

    //Supprimer un article
    @GetMapping("/{id}/supprimer")
    public String supprimerArticle(@PathVariable Long id) {
        service.deliteAricle(id);
        return "redirect:/";
    }

//    Rechercher des articles par auteur


}
