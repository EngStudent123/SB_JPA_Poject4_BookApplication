package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Book;
import com.tka.service.BookService;

@RestController
public class BookController {
	@Autowired
	private BookService bservice;

	@GetMapping("/test")
	public String test() {
		return "hello";
	}

	// get all book
	@GetMapping("/get-all")
	public List<Book> getAllBook() {
		return bservice.getAllBook();
	}

	// add book
	@PostMapping("/add-book")
	public Book addBook(@RequestBody Book b) {
		return bservice.addBook(b);
	}

	// search programming books
	@GetMapping("/get-all-programming")
	public List<Book> getAllBookByCategory(@RequestParam(required = false) String cat) {

		return bservice.getAllBookByCategory(cat);
	}

	// search java book
	@GetMapping("/get-java-book/{s}")
	public List<Book> getBookByJava(@PathVariable String s) {
		return bservice.getBookByJava(s);
	}

	// search book by id
	@GetMapping("/book-by-id/{id}")
	public Book getBookById(@PathVariable int id) {
		return bservice.getBookById(id);
	}

	// search book by author
	@GetMapping("/book-by-author")
	public List<Book> getBookByAuthor(@RequestParam(required = false) String author) {
		return bservice.getBookByAuthor(author);
	}

	// highest price book
	@GetMapping("/highest-price-book")
	public Book getHighestPriceBook() {
		return bservice.getHighestPriceBook();
	}

	// highest-rating-book
	@GetMapping("/highest-rating-book")
	public List<Book> getHighestRatingBook() {
		return bservice.getHighestRatingBook();
	}

	// update book rating by id
	@PatchMapping("/update-book-rating")
	public Book updateBookRating(@RequestParam int id, @RequestParam int rate) {
		return bservice.updateBookRating(id, rate);
	}

	// update book price by id
	@PatchMapping("/update-book-price")
	public Book updateBookPrice(@RequestParam int id, @RequestParam int price) {
		return bservice.updateBookPrice(id, price);
	}

	// update book category by id
	@PatchMapping("/update-book-category")
	public Book updateBookCategory(@RequestParam int id, @RequestParam String category) {
		return bservice.updateBookCategory(id, category);
	}

	// delete book by id
	@DeleteMapping("delete-book-id/{id}")
	public String deleteBookByid(@PathVariable int id) {
		return bservice.deleteBookById(id);
	}

	// delete book by author
	@DeleteMapping("delete-book-author/{author}")
	public String deleteBookByAuthor(@PathVariable String author) {
		return bservice.deleteBookByAuthor(author);
	}

	// top 3 highest rating book
	@GetMapping("/top3-book")
	public List<Book> getTopHighestRatingBooks() {
		return bservice.getTopHighestRatingBooks();
	}

	// get premium books
	@GetMapping("/premium-books")
	public List<Book> getPremiumBooks() {
		return bservice.getPremiumBooks();
	}
}
