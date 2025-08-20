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
            List<Book> booksBeforeYear = service.findBooksBeforeYear(1900);
            booksBeforeYear.forEach(logger::info);
            List<Book> booksByAuthorName = service.findBooksByAuthorName("Антон Чехов");
            booksByAuthorName.forEach(logger::info);
            List<Review> reviewByRating = service.findReviewByRating(4);
            reviewByRating.forEach(logger::info);

        } catch (Exception e) {
            logger.error("Ошибка в работе с БД", e);
        } finally {
            persistService.stop();
        }
    }
}
