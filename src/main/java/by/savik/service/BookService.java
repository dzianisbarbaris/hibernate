package by.savik.service;

import by.savik.model.Author;
import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import by.savik.repository.BookRepository;
import by.savik.repository.BookRepositoryCriteria;
import com.google.inject.persist.Transactional;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class BookService {
    private final BookRepository repository;
    private final BookRepositoryCriteria repositoryCriteria;

    @Inject
    public BookService(BookRepository repository, BookRepositoryCriteria repositoryCriteria) {
        this.repository = repository;
        this.repositoryCriteria = repositoryCriteria;
    }
    @Transactional
    public List<Book> findBooksBeforeYear(int year){
        return repositoryCriteria.findBooksBeforeYear(year);
    }
    @Transactional
    public List<Book> findBooksByAuthorName(String name){
        return repositoryCriteria.findBooksByAuthorName(name);
    }
    @Transactional
    public List<Review> findReviewByRating(int rating){
        return repositoryCriteria.findReviewByRating(rating);
    }

    
}
