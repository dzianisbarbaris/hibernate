package by.savik;

import by.savik.config.BookModule;
import by.savik.model.Author;
import by.savik.model.Book;
import by.savik.model.BookDetails;
import by.savik.model.Review;
import by.savik.service.BookService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.persist.PersistService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class BookApplication {
    private static final Logger logger = LogManager.getLogger(BookApplication.class);
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new BookModule());
        PersistService persistService = injector.getInstance(PersistService.class);
        persistService.start();

        BookService service = injector.getInstance(BookService.class);

        try {
//            Book book1 = new Book("Мир и мир");
//            BookDetails bookDetails = new BookDetails("978-625-754344-5-77", 1869);
//            List<Review> reviews = Arrays.asList(new Review("Отличная книга", 5), new Review("Странная книга", 4));
//            Set<Author> authors = Set.of(new Author("Лев толстой"));
//            service.saveBookWithDetails(book1, bookDetails, reviews, authors);
//            logger.info("Created Book with ID: {}", book1.getId());;
//            logger.info("Книги сохранены");
//            Optional<Book> bookWithDetails = service.findBookWithDetails(2L);
//            List<Book> books = service.findAllBooks();
//            books.forEach(logger::info);
            List<Book> booksByAuthor = service.findBooksByAuthor("Лев Толстой");
            booksByAuthor.forEach(logger::info);
            List<Book> booksByYear = service.findBookByYear(1869);
            booksByYear.forEach(logger::info);
            List<Book> bookByIsbn = service.findBookByIsbn("123456");
            bookByIsbn.forEach(logger::info);
            List<Review> reviewsByBookName = service.findReviewByBookId(1L);
            reviewsByBookName.forEach(logger::info);
            List<Review> reviewsByRating = service.findReviewByRating(5);
            reviewsByRating.forEach(logger::info);
            List<Book> booksByKeyword = service.findBookByKeyword("война");
            booksByKeyword.forEach(logger::info);
            long l = service.countReviewsByBookId(2L);
            logger.info(l);
            List<Book> booksWithoutReview = service.findBooksWithoutReview();
            booksWithoutReview.forEach(logger::info);
            List<Book> firstFiveBooksByYear = service.findFirstFiveBooksByYear();
            firstFiveBooksByYear.forEach(logger::info);

        } catch (Exception e){
        logger.error("Ошибка в работе с БД", e);
        }
        finally {
            persistService.stop();
        }
    }
}
