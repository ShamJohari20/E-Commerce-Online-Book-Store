package com.nit.sj.service;

import java.util.List;

import com.nit.sj.entity.BooksModule;

public interface BooksService {

	BooksModule custmerSaveBooks(BooksModule booksModule);

	List<BooksModule> custmergetAllBooks();

	BooksModule getByCustmerBookid(Long id);

}
