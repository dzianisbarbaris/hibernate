package by.savik.repository;

import by.savik.model.Author;
import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class BookRepositoryCriteria {
    private static final Logger logger = LogManager.getLogger(BookRepositoryCriteria.class);
    private final EntityManager em;

    @Inject
    public BookRepositoryCriteria(EntityManager em) {
        this.em = em;
    }

    //Задача 1: Найти книги, изданные после 1900 года
    public List<Book> findBooksBeforeYear(int year){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, BookDetails> bookDetails = book.join("bookDetails");
        query.select(book).where(cb.lessThan(bookDetails.get("publicationYear"), year)).orderBy(cb.desc(bookDetails.get("publicationYear")));
        return em.createQuery(query).getResultList();
    }

    //Задача 2: Найти книги Антона Чехова
    public List<Book> findBooksByAuthorName(String name){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, Author> author = book.join("authors");
        query.select(book).where(cb.equal(author.get("name"), name)).orderBy(cb.asc(author.get("name")));
        return em.createQuery(query).getResultList();
    }

    //Задача 3: Найти книги с рейтингом отзывов 4
    public List<Review> findReviewByRating(int rating){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Review> query = cb.createQuery(Review.class);
        Root<Review> review = query.from(Review.class);
        Join<Review, Book> book = review.join("book");
        query.select(review).where(cb.equal(review.get("rating"), rating));
        return em.createQuery(query).getResultList();
    }


   /* public List<Book> findBooksByAuthorName(String authorName){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, Author> author = book.join("authors");
        query.select(book).where(cb.equal(author.get("name"), authorName)).orderBy(cb.asc(book.get("title")));
        return em.createQuery(query).getResultList();
    }*/

    public List<Book> findBooksByYear(int year){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, BookDetails> bookDetails = book.join("bookDetails");
        query.select(book).where(cb.equal(bookDetails.get("publicationYear"), year));
        return em.createQuery(query).getResultList();
    }

    public List<Review> findReviewsByBookId(Long bookId){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Review> query = cb.createQuery(Review.class);
        Root<Review> review = query.from(Review.class);
        query.select(review).where(cb.equal(review.get("book").get("id"), bookId));
        return em.createQuery(query).getResultList();
    }

    public Long countReviewByBookId(Long bookId){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> query = cb.createQuery(Long.class);
        Root<Review> review = query.from(Review.class);
        query.select(cb.count(review)).where(cb.equal(review.get("book").get("id"), bookId));
        return em.createQuery(query).getSingleResult();
    }

    public List<Book> findBooksByIsbn(String isbn){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, BookDetails> bookDetails = book.join("bookDetails");
        query.select(book).where(cb.like(cb.lower(bookDetails.get("isbn")), "%" + isbn.toLowerCase() + "%"));
        return em.createQuery(query).getResultList();
    }

    public List<Book> findBooksWithoutReview(){
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Book> query = cb.createQuery(Book.class);
        Root<Book> book = query.from(Book.class);
        Join<Book, Review> reviews = book.join("reviews", JoinType.LEFT);
        query.select(book).where(reviews.isNull()).orderBy(cb.asc(book.get("title")));
        return em.createQuery(query).getResultList();
    }


}
