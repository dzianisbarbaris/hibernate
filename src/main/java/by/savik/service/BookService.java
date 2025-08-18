package by.savik.service;

import by.savik.model.Author;
import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import by.savik.repository.BookRepository;
import com.google.inject.persist.Transactional;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class BookService {
    private final BookRepository repository;

    @Inject
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAllBooks() {
        return repository.findAllBooks();
    }

    @Transactional
    public void removeBook(Long id) {
        repository.deleteBook(id);
    }

    @Transactional
    public List<Book> findByTitleByQuery(String author){
        return repository.findByTitleByQuery(author);
    }

    @Transactional
    public Book saveBookWithDetails(Book book, BookDetails bookDetails, List<Review> reviews, Set<Author> authors){
        return repository.saveBookWithDetails(book, bookDetails, reviews, authors);
    }

    public Optional<Book> findBookWithDetails(Long bookId){
        return repository.findBookWithDetails(bookId);
    }

    @Transactional
    public void updateBookDetails(Long bookId, String isbnNew){
        repository.updateBookDetails(bookId, isbnNew);
    }

    @Transactional
    public List<Book> findBooksByAuthor(String authorName) {
    return repository.findBooksByAuthor(authorName);
    }

    @Transactional
    public List<Book> findBookByYear(int year){
        return repository.findBookByYear(year);
    }

    @Transactional
    public List<Book> findBookByIsbn (String isbn){
        return repository.findBookByIsbn(isbn);
    }

    @Transactional
    public List<Review> findReviewByBookId(Long id){
        return repository.findReviewByBookId(id);
    }

    @Transactional
    public List<Review> findReviewByRating(Integer rating){
        return repository.findReviewByRating(rating);
    }

    @Transactional
    public List<Book> findBookByKeyword(String keyword){
        return repository.findBookByKeyword(keyword);
    }

    @Transactional
    public long countReviewsByBookId(Long id){
        return repository.countReviewsByBookId(id);
    }

    @Transactional
    public List<Book> findBooksWithoutReview(){
        return repository.findBooksWithoutReview();
    }

    @Transactional
    public List<Book> findFirstFiveBooksByYear(){
        return repository.findFirstFiveBooksByYear();
    }
}
