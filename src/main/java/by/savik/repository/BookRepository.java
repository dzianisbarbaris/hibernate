package by.savik.repository;

import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Optional;

public class BookRepository {
    private static final Logger logger = LogManager.getLogger(BookRepository.class);
    private final EntityManager em;

    @Inject
    public BookRepository(EntityManager em) {
        this.em = em;
    }

    public List<Book> findAllBooks() {
        return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
    }


    public Book autoUpdateBook(Long id, String newTitle, String newAuthor){
        logger.info("Updating book with ID: {}", id);
        Book book = em.find(Book.class, id);
        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            logger.info("Modified book in context: {}", book);
        }
        return book;
    }

    public void deleteBook(Long id){
        logger.info("Delete book with ID: {}", id);
        Book book = em.find(Book.class, id);
        if (book != null) {
            em.remove(book);
            logger.info("Deleted book: {}", book);
        }
    }

    public List<Book> findByTitle (String title){
        return em.createQuery("SELECT b From Book WHERE b.title LIKE title", Book.class)
                .setParameter("title", "%" + title + "%").getResultList();
    }

    public List<Book> findByAuthor (String author){
     return em.createNamedQuery("Book.findByAuthor", Book.class)
             .setParameter("author", author).getResultList();
    }

    public List<Book> findByTitleByQuery(String title){
        return em.createNamedQuery("Book.findByTitle", Book.class)
                .setParameter("title",title).getResultList();
    }

    public Book saveBookWithDetails(Book book, BookDetails bookDetails, List<Review> reviews){
        book.setBookDetails(bookDetails);
        book.setReviews(reviews);
        reviews.forEach(review -> review.setBook(book));
        //bookDetails.setBook(book);
        return em.merge(book);
    }

    public Optional<Book> findBookWithDetails(Long bookId){
        Book book = em.find(Book.class, bookId);
        return Optional.ofNullable(book);
    }

    public void updateBookDetails(Long bookId, String isbnNew){
        Book book = em.find(Book.class, bookId);
        if(book != null && book.getBookDetails() != null) {
            book.getBookDetails().setIsbn(isbnNew);
            em.merge(book);
        }
    }
}
