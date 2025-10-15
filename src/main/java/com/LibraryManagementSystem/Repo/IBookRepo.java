package com.LibraryManagementSystem.Repo;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.data.repository.query.Param;

import com.LibraryManagementSystem.Model.Book;

import jakarta.transaction.Transactional;

public interface IBookRepo extends JpaRepository<Book, String> {

	@Modifying
	@Transactional
	@Query("DELETE FROM Book b WHERE b.title = :title")
	public int deleteBookByTitle(@Param("title") String title);

	@Query("FROM Book b WHERE b.price > :price")
	public List<Book> findAllBooksGreaterThan(@Param("price") Double price);

	@Query("FROM Book b WHERE b.genre = :genre")
	public List<Book> findAllBooksSpecificGenre(@Param("genre") String genre);

	@Query("SELECT COUNT(b) FROM Book b WHERE b.isAvailable = true")
	public int countTotalAvailableBooks();

	@Query("FROM Book b WHERE b.title = :title")
	public Book findBookByTitle(@Param("title") String title);
}