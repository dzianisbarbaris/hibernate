package by.savik.repository;

import by.savik.model.Author;
import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Optional;
import java.util.Set;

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

    public List<Book> findByTitleByQuery(String title){
        return em.createNamedQuery("Book.findByTitle", Book.class)
                .setParameter("title",title).getResultList();
    }

    public Book saveBookWithDetails(Book book, BookDetails bookDetails, List<Review> reviews, Set<Author> authors){
        book.setBookDetails(bookDetails);
        book.setAuthors(authors);
        authors.forEach(author -> author.getBooks().add(book));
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

    public List<Book> findBookWithDetailsByIsbn(String isbn){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE b.bookDetails.isbn = :isbn ORDER BY b.details.publicationYear DESC", Book.class);
        query.setParameter("isbn", isbn);
        return query.getResultList();
    }

    public long countBooksAfterYear(int year){
        TypedQuery<Long> query = em.createQuery("SELECT COUNT b FROM Book b WHERE b.details.publicationYear > :year", Long.class);
        query.setParameter("year", year);
        return query.getSingleResult();
    }

    public List<Review> findReviewByBookId2(Long id){
        TypedQuery<Review> query = em.createQuery("SELECT r from Review r WHERE r.book.id = :id", Review.class);
        query.setParameter("id", id);
        return query.getResultList();
    }

    public List<Author> findAuthorsByBookId(Long bookId){
        TypedQuery<Author> query = em.createQuery("SELECT a FROM Author a JOIN a.books b WHERE b.id = :bookId", Author.class);
        query.setParameter("bookId", bookId);
        return query.getResultList();
    }

    public List<Book> findBooksByAuthor(String authorName) {
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.authors a WHERE a.name = :authorName ORDER BY b.title", Book.class);
        query.setParameter("authorName", authorName);
        return query.getResultList();
    }

    public List<Book> findBookByYear(int year){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE b.bookDetails.publicationYear = :year", Book.class);
        query.setParameter("year", year);
        return query.getResultList();
    }

    public List<Book> findBookByIsbn (String isbn){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE LOWER (b.bookDetails.isbn) LIKE LOWER(:isbn)", Book.class);
        query.setParameter("isbn", "%" + isbn + "%");
        return query.getResultList();
    }

    public List<Review> findReviewByBookId(Long id){
        TypedQuery<Review> query = em.createQuery("SELECT r FROM Review r WHERE r.book.id = :id", Review.class);
        query.setParameter("id", id);
        return query.getResultList();
    }

    public List<Review> findReviewByRating(Integer rating){
        TypedQuery<Review> query = em.createQuery("SELECT r FROM Review r WHERE r.rating = :rating", Review.class);
        query.setParameter("rating", rating);
        return query.getResultList();
    }

    public List<Book> findBookByKeyword(String keyWord){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b WHERE LOWER (b.title) LIKE LOWER (:keyWord) ORDER BY b.title", Book.class);
        query.setParameter("keyWord", "%" + keyWord + "%");
        return query.getResultList();
    }

    public long countReviewsByBookId(Long id){
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(r) FROM Review r WHERE r.book.id = :id", Long.class);
        query.setParameter("id", id);
        return query.getSingleResult();
    }

    public List<Book> findBooksWithoutReview(){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b LEFT JOIN b.reviews r WHERE r IS NULL ORDER BY b.title", Book.class);
        return query.getResultList();
    }

    public List<Book> findFirstFiveBooksByYear(){
        TypedQuery<Book> query = em.createQuery("SELECT b FROM Book b JOIN b.bookDetails d ORDER BY d.publicationYear DESC ", Book.class)
                .setMaxResults(5);
        return query.getResultList();
    }

}
