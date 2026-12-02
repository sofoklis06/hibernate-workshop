import jakarta.persistence.*;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("newsPU");

        EntityManager em = emf.createEntityManager();

        try {
            NewsRepository repository = new NewsRepository(em);

            // Create published news
            News news = new News();
            news.setTitle("Technology News");
            news.setContent("New technology developments");
            news.setPublished(true);

            repository.save(news);

            // Create draft news
            News draft = new News();
            draft.setTitle("Draft News");
            draft.setContent("Unpublished article");
            draft.setPublished(false);

            repository.save(draft);

            // Search published news
            System.out.println("Search results:");

            for (News n : repository.searchPublished("Technology")) {
                System.out.println(n.getTitle());
            }

            // Update draft title
            repository.updateTitle(
                draft.getId(), "Updated Draft News"
            );

            // Display all news
            System.out.println("All news:");

            for (News n : repository.findAll()) {
                System.out.println(
                    n.getId() + " - " + n.getTitle()
                );
            }

        } finally {
            em.close();
            emf.close();
        }
    }
}
