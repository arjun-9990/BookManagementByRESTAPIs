package com.LibraryManagementSystem.Service;

import java.util.List;

import com.LibraryManagementSystem.Exception.BookNotFoundException;
import com.LibraryManagementSystem.Model.Book;

public interface IService {
	public Book addNewBook(Book book);

	public Book updateBookPriceById(String id, Double price) throws BookNotFoundException;

	public String deletebookbytitle(String title) throws BookNotFoundException;

	public List<Book> fetchAllBooks();

	public List<Book> fetchAllBooksById(List<String> ids);

	public List<Book> Getallbookssortedbyprice();

	public List<Book> GetAllBooksSortedByPublishedYear();

	public List<Book> findAllBookGT(Double price) throws BookNotFoundException;

	public List<Book> findAllBookGenre(String genre) throws BookNotFoundException;

	public Integer countAvailableBooks();

	public Book findByTitle(String title) throws BookNotFoundException;
}
