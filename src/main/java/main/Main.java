package main;

import entity.Article;
import dao.ArticleDao;

public class Main {

    public static void main(String[] args) {
        ArticleDao articleDAO = new ArticleDao();

        // Ajouter un article
        Article article = new Article();
        article.setDescription("desc article 1");
        article.setBrand("marque article1");
        article.setPrice(100);
        articleDAO.save(article);

        // Lire les articles
        articleDAO.getAll().forEach(art -> 
            System.out.println(art.getDescription()));
    }
}