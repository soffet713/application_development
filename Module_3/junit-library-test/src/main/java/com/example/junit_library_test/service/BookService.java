package com.example.junit_library_test.service;

import com.example.junit_library_test.model.Book;

import java.util.HashMap;
import java.util.Map;

public class BookService {
	private final Map<Long, Book> books = new HashMap<>();

	public Book saveBook(Book book) {
		books.put(book.getId(), book);
		return book;
	}

	public Book getBookById(Long id) {
		return books.get(id);
	}

	public void deleteBook(Long id) {
		books.remove(id);
	}
}
