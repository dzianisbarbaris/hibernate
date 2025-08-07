package by.savik;

import by.savik.config.BookModule;
import by.savik.model.Book;
import by.savik.service.BookService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.persist.PersistService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class BookApplication {
    private static final Logger logger = LogManager.getLogger(BookApplication.class);
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new BookModule());
        PersistService persistService = injector.getInstance(PersistService.class);
        persistService.start();

        BookService service = injector.getInstance(BookService.class);

        try {
            Book book1 = new Book("Война и мир", "Лев Толстой");
            Book book2 = new Book("Преступление и наказание", "Фёдор Достоевский");
            service.saveBook(book1);
            logger.info("Created Book with ID: {}", book1.getId());
            service.saveBook(book2);
            logger.info("Created Book with ID: {}", book2.getId());
            logger.info("Книги сохранены");
            List<Book> books = service.findAllBooks();
            books.forEach(logger::info);

            service.autoUpdateBook(book1.getId(), "Новое название книги", "Новый автор книги");
            books.forEach(logger::info);

            logger.info("Searching Book by Author: {}", book2.getAuthor());
            List<Book> byAuthor = service.findByAuthor(book2.getAuthor());
            byAuthor.forEach(logger::info);
        } catch (Exception e){
        logger.error("Ошибка в работе с БД", e);
        }
        finally {
            persistService.stop();
        }
    }
}
