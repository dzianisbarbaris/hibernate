package by.savik.service;

import by.savik.model.Book;
import by.savik.repository.BookRepository;
import com.google.inject.persist.Transactional;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

public class BookService {
    private final BookRepository repository;

    @Inject
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAllBooks() {
        return repository.findAllBooks();
    }

    public Optional<Book> findBookById (Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Book saveBook(Book book) {
        return repository.saveBook(book);
    }

    @Transactional
    public Optional<Book> updateBook(Long id, String newTitle){
        Optional<Book> byId = repository.findById(id);
        if(byId.isPresent()){
            Book book = byId.get();
            book.setTitle(newTitle);
            Book save = repository.saveBook(book);
            return Optional.of(save);
        }
        return Optional.empty();
    }

    @Transactional
    public Book autoUpdateBook(Long id, String newTitle, String newAuthor){
        return repository.autoUpdateBook(id, newTitle, newAuthor);
    }

    @Transactional
    public void removeBook(Long id) {
        repository.deleteBook(id);
    }

    @Transactional
    public List<Book> findByAuthor(String author){
        return repository.findByAuthor(author);
    }

    @Transactional
    public List<Book> findByTitleByQuery(String author){
        return repository.findByTitleByQuery(author);
    }
}
