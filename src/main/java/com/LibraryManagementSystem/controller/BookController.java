package com.LibraryManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.LibraryManagementSystem.Exception.BookNotFoundException;
import com.LibraryManagementSystem.Model.Book;
import com.LibraryManagementSystem.Service.BookImp;

@RestController
@RequestMapping("/api/books")
public class BookController {

	private BookImp repo;

	@Autowired
	public void setRepo(BookImp repo) {
		this.repo = repo;
	}

	@GetMapping
	public ResponseEntity<List<Book>> getAllBooks() {
		return new ResponseEntity<List<Book>>(repo.fetchAllBooks(), HttpStatus.OK);
	}

	@PostMapping
	public ResponseEntity<String> addNewBook(@RequestBody Book book) {
		Book addedBook = repo.addNewBook(book);
		return new ResponseEntity<String>("Book is added By id :- " + addedBook.getId(), HttpStatus.CREATED);
	}

	@PostMapping("/ids")
	public ResponseEntity<List<Book>> FetchBooksByMultipleIDs(@RequestBody List<String> ids) {
		System.out.println("In ids");
		return new ResponseEntity<List<Book>>(repo.fetchAllBooksById(ids), HttpStatus.OK);
	}

	@GetMapping("/sort/price")
	public ResponseEntity<List<Book>> Getallbookssortedbyprice() {
		return new ResponseEntity<List<Book>>(repo.Getallbookssortedbyprice(), HttpStatus.OK);
	}

	@GetMapping("/sort/publishedYear")
	public ResponseEntity<List<Book>> GetAllBooksSortedByPublishedYear() {
		return new ResponseEntity<List<Book>>(repo.GetAllBooksSortedByPublishedYear(), HttpStatus.OK);
	}

	@GetMapping("/greaterthan/{price}")
	public ResponseEntity<?> findAllBookGT(@PathVariable("price") Double price) {
		try {
			return new ResponseEntity<List<Book>>(repo.findAllBookGT(price), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/genre/{genre}")
	public ResponseEntity<?> findAllBooksGenre(@PathVariable("genre") String genre) {
		try {
			return new ResponseEntity<List<Book>>(repo.findAllBookGenre(genre), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/title/{title}")
	public ResponseEntity<?> getBookByTitle(@PathVariable("title") String title) {
		try {
			return new ResponseEntity<Book>(repo.findByTitle(title), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/count/available")
	public ResponseEntity<Integer> countAvailable() {
		return new ResponseEntity<Integer>(repo.countAvailableBooks(), HttpStatus.OK);
	}

	@PutMapping("/{id}/price/{price}")
	public ResponseEntity<?> updatePriceById(@PathVariable("id") String id, @PathVariable("price") Double price) {
		try {
			return new ResponseEntity<Book>(repo.updateBookPriceById(id, price), HttpStatus.OK);
		} catch (BookNotFoundException e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
		}

	}

	@DeleteMapping("title/{title}")
	public ResponseEntity<String> deleteByTitle(@PathVariable("title") String title) {

		try {
			return new ResponseEntity<String>(repo.deletebookbytitle(title), HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);
		}
	}

}
