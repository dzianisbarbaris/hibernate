package by.savik.config;

import by.savik.repository.BookRepository;
import com.google.inject.AbstractModule;
import com.google.inject.persist.jpa.JpaPersistModule;
import com.google.inject.persist.jpa.JpaPersistOptions;

public class BookModule extends AbstractModule {

    @Override
    protected void configure() {
        JpaPersistOptions options = JpaPersistOptions.builder()
                .setAutoBeginWorkOnEntityManagerCreation(true).build();
        install(new JpaPersistModule("book-pu", options));
        bind(BookModule.class);
        bind(BookRepository.class);
    }
}
