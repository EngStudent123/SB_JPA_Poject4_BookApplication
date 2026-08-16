package com.tka.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.BookDao;
import com.tka.entity.Book;

@Service
public class BookService {
	@Autowired
	private BookDao bdao;

	// get all book logic
	public List<Book> getAllBook() {

		List<Book> allBook = bdao.findAll();

		return allBook;
	}

	// add book logic
	public Book addBook(Book b) {
		if (b == null) {
			throw new RuntimeException("Book cannot be null...!");
		}

		if (b.getName() == null || b.getName().trim().isEmpty()) {
			throw new RuntimeException("Book name cannot be null...!");
		}

		if (b.getAuthor() == null || b.getAuthor().trim().isEmpty()) {
			throw new RuntimeException("author name cannot be null...!");
		}

		if (b.getCategory() == null || b.getCategory().trim().isEmpty()) {
			throw new RuntimeException("Book category cannot be null...!");
		}

		if (b.getPrice() < 0 || b.getPrice() > 2000) {
			throw new RuntimeException("Invalid book price ...!");
		}

		if (b.getRating() < 0 || b.getRating() > 5) {
			throw new RuntimeException("Invalid book rating ...!");
		}

		if (b.getPublication() == null || b.getPublication().trim().isEmpty()) {
			throw new RuntimeException("Book publication cannot be null...!");
		}

		bdao.save(b);

		return b;
	}

	// search book by category
	public List<Book> getAllBookByCategory(String cat) {
		if (cat == null) {
			throw new RuntimeException("category cannot be null please enter category..!");
		}

		List<Book> allBook = bdao.findAll();
		List<Book> program_book = new ArrayList<>();

		for (Book b : allBook) {
			if (b.getCategory() != null && cat.equalsIgnoreCase(b.getCategory())) {
				program_book.add(b);
			}
		}

		if (program_book.isEmpty()) {
			throw new RuntimeException("No found in " + cat);
		}
		return program_book;
	}

	
	// serch java book logic
	public List<Book> getBookByJava(String s) {
		if (s == null) {
			throw new RuntimeException(" Enter valid name...! ");
		}

		List<Book> allBook = bdao.findAll();
		List<Book> list = new ArrayList<>();
		String s1 = s.toLowerCase();

		for (Book b : allBook) {
			if ( b.getName() != null && b.getName().toLowerCase().contains(s1)) {
				list.add(b);
			}
		}
		if (list.isEmpty()) {
			throw new RuntimeException("No book found...!");
		}

		return list;
	}

// search book by id
	public Book getBookById(int id) {

		Book b = bdao.findById(id).orElse(null);
		if (b != null) {
			return b;
		} else {
			throw new RuntimeException("Id not found...!");
		}
	}

	// search book by author name
	public List<Book> getBookByAuthor(String author) {
		if (author == null) {
			throw new RuntimeException("Please enter author name...!");
		}

		List<Book> allBook = bdao.findAll();
		List<Book> book_author = new ArrayList<>();

		for (Book b : allBook) {
			if (b.getAuthor() != null && author.equalsIgnoreCase(b.getAuthor())) {
				book_author.add(b);
			}
		}
		if (book_author.isEmpty()) {
			throw new RuntimeException("No Books found..!");
		}

		return book_author;
	}

	// search highest price book
	public Book getHighestPriceBook() {

		List<Book> allBook = bdao.findAll();
		int high = 0;
		Book book = new Book();
		for (Book b : allBook) {
			if (b.getPrice() > high) {
				high = b.getPrice();
				book = b;
			}
		}
		return book;
	}

	// search highest rating books
	public List<Book> getHighestRatingBook() {
		List<Book> allBook = bdao.findAll();
		List<Book> high_rate_book = new ArrayList<>();

		int high = 0;

		for (Book b : allBook) {
			if (b.getRating() > high) {
				high = b.getRating();
			}

		}

		for (Book b : allBook) {

			if (b.getRating() == high) {
				high_rate_book.add(b);

			}

		}
		return high_rate_book;

	}

	// update book rate by id
	public Book updateBookRating(int id, int rate) {

		Book b = bdao.findById(id).orElse(null);
		if (b == null) {
			throw new RuntimeException("Id not found...!");

		}

		if (rate > 0 && rate <= 5) {
			b.setRating(rate);
			bdao.save(b);
		}
		return b;
	}

	// update book price id
	public Book updateBookPrice(int id, int price) {
		Book b = bdao.findById(id).orElse(null);
		if (b == null) {
			throw new RuntimeException("Id not found...!");

		}

		if (price > 0 && price <= 2000) {
			b.setPrice(price);
			bdao.save(b);
		}
		return b;
	}

	// update book category by id
	public Book updateBookCategory(int id, String category) {

		Book b = bdao.findById(id).orElse(null);
		if (b == null) {
			throw new RuntimeException("Id not found...!");

		}

		if (category != null && !category.trim().isEmpty()) {
			b.setCategory(category);
			bdao.save(b);
		}
		return b;
	}

	// delete book by id
	public String deleteBookById(int id) {
		Book b = bdao.findById(id).orElse(null);
		if (b == null) {
			throw new RuntimeException("Id not found...!");
		}

		bdao.deleteById(id);
		return "Book Deleted Successfully";
	}

// delete book author name
	public String deleteBookByAuthor(String author) {

		List<Book> allBook = bdao.findAll();
		boolean isDelete = false;
		for (Book b : allBook) {
			if (b.getAuthor() != null && author.equalsIgnoreCase(b.getAuthor())) {
				bdao.delete(b);
				isDelete = true;
			}
		}
		if (isDelete == true)
			return "Book Deleted Successfully....!";
		else
			return "No such Book found...!";
	}

	// top 3 high rating books
	public List<Book> getTopHighestRatingBooks() {
		List<Book> allBook = bdao.findAll();

		allBook.sort((b1, b2) -> b2.getRating() - b1.getRating());

		return allBook.stream().limit(3).toList();
	}

	// find premium book login
	public List<Book> getPremiumBooks() {
		List<Book> allBook = bdao.findAll();
		List<Book> premium_book = new ArrayList<>();

		for (Book b : allBook) {
			if (b.getPrice() > 1000 && b.getRating() > 4) {
				premium_book.add(b);
			}
		}
		if (premium_book.isEmpty()) {
			throw new RuntimeException("No books found....!");
		}
		return premium_book;
	}

}
