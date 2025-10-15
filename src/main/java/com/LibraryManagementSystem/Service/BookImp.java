package com.LibraryManagementSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.LibraryManagementSystem.Config.UUIDConfig;
import com.LibraryManagementSystem.Exception.BookNotFoundException;
import com.LibraryManagementSystem.Model.Book;
import com.LibraryManagementSystem.Repo.IBookRepo;

@Service
public class BookImp implements IService {

	private IBookRepo repo;

	@Autowired
	public void setRepo(IBookRepo repo) {
		this.repo = repo;
	}

	@Override
	public Book addNewBook(Book book) {
		if (book.getId() == null) {
			book.setId(UUIDConfig.generateId());
		}
		return repo.save(book);
	}

	@Override
	public Book updateBookPriceById(String id, Double price) throws BookNotFoundException {
		Book book = repo.findById(id).orElseThrow(() -> new BookNotFoundException("Book Not found By ID"));
		book.setPrice(price);
		return repo.save(book);
	}

	@Override
	public String deletebookbytitle(String title) throws BookNotFoundException {
		int data = repo.deleteBookByTitle(title);
		if (data == 0) {
			throw new BookNotFoundException("Title is Not found");
		}
		return "Book deleted Successfully";
	}

	@Override
	public List<Book> fetchAllBooks() {
		return repo.findAll();
	}

	@Override
	public List<Book> fetchAllBooksById(List<String> ids) {
		return repo.findAllById(ids);
	}

	@Override
	public List<Book> Getallbookssortedbyprice() {
		return repo.findAll(Sort.by(Direction.ASC, "price"));
	}

	@Override
	public List<Book> GetAllBooksSortedByPublishedYear() {
		return repo.findAll(Sort.by(Direction.ASC, "publishedYear"));
	}

	@Override
	public List<Book> findAllBookGT(Double price) throws BookNotFoundException {
		List<Book> books = repo.findAllBooksGreaterThan(price);
		if (books == null) {
			throw new BookNotFoundException("This price Book is not found");
		}
		return books;
	}

	@Override
	public List<Book> findAllBookGenre(String genre) throws BookNotFoundException {
		List<Book> books = repo.findAllBooksSpecificGenre(genre);
		if (books == null) {
			throw new BookNotFoundException("This genre is not found");
		}
		return books;
	}

	@Override
	public Integer countAvailableBooks() {
		return repo.countTotalAvailableBooks();
	}

	@Override
	public Book findByTitle(String title) throws BookNotFoundException {
		Book book = repo.findBookByTitle(title);
		if(book == null)
			throw new BookNotFoundException("Invalid Title");
		return book;
	}

}
