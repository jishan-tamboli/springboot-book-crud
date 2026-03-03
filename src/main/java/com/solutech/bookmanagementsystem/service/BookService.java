package com.solutech.bookmanagementsystem.service;

import com.solutech.bookmanagementsystem.model.Book;
import com.solutech.bookmanagementsystem.repo.BookRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepo bookRepository;

    public BookService(BookRepo repo) {
        this.bookRepository = repo;
    }


    //--------------------------------------------------------------------------------------------

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }


    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Integer id){
        return bookRepository.findById(id);
    }

    public Optional<Book> updateBook(Integer id , Book updatedBook){
        return bookRepository.findById(id)
                .map(existingBook ->{
                   existingBook.setTitle(updatedBook.getTitle());
                   existingBook.setAuthor(updatedBook.getAuthor());
                   existingBook.setPrice(updatedBook.getPrice());
                   existingBook.setIsbn(updatedBook.getIsbn());
                   existingBook.setPublishDate(updatedBook.getPublishDate());
                   existingBook.setAvailable(updatedBook.isAvailable());

                   return bookRepository.save(existingBook);

                });
    }

    public void deleteBook(Integer id){
    bookRepository.deleteById(id);
    }




}
