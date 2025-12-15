package com.blog.alc.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Article {

    @Id
    @GeneratedValue
    private Long id;
    private String titre;
    private String auteur;
    private String contenu;

    @Temporal(TemporalType.TIMESTAMP)
    private Date creationDateTime;

    public Date getCreationDateTime() {
        return creationDateTime;
    }

    public void setCreationDateTime(Date creationDateTime) {
        this.creationDateTime = creationDateTime;
    }

    public Article() {
    }

    public Article(Long id, String titre, String auteur, String contenu) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.contenu = contenu;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }
}
