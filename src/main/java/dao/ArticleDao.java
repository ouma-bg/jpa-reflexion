package dao;

import entity.Article;
import jakarta.persistence.*;
import java.util.List;

public class ArticleDao {

    private EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory("exemple");

    public void save(Article art) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(art);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) transaction.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Article> getAll() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT art FROM Article art", Article.class)
                 .getResultList();
    }
}