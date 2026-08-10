package com.Book.controller;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Book.entity.Book;
@RestController
public class BookController {
	 ArrayList<Book> books = new ArrayList<>();

	    @GetMapping("/book")
	    public ArrayList<Book> getBook() {
	        return books;
	    }

	    @PostMapping("/book")
	    public String addBook(@RequestBody Book book) {
	        books.add(book);
	        return "Book Added Successfully";
	    }
}
