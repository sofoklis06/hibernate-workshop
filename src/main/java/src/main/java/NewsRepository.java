import jakarta.persistence.*;
import java.util.List;

public class NewsRepository {

    private final EntityManager em;

    public NewsRepository(EntityManager em) {
        this.em = em;
    }

    public void save(News news) {
        em.getTransaction().begin();
        em.persist(news);
        em.getTransaction().commit();
    }

    public News findById(Long id) {
        return em.find(News.class, id);
    }

    public List<News> findAll() {
        return em.createQuery(
            "SELECT n FROM News n", News.class
        ).getResultList();
    }

    public List<News> searchPublished(String keyword) {
        return em.createQuery(
            "SELECT n FROM News n WHERE n.published = true " +
            "AND LOWER(n.title) LIKE LOWER(:keyword)",
            News.class
        ).setParameter("keyword", "%" + keyword + "%")
         .getResultList();
    }

    public void updateTitle(Long id, String title) {
        em.getTransaction().begin();

        News news = em.find(News.class, id);

        if (news != null) {
            news.setTitle(title);
        }

        em.getTransaction().commit();
    }
}
