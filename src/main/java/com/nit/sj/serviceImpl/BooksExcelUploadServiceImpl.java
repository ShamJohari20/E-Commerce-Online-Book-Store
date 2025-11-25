package com.nit.sj.serviceImpl;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nit.sj.entity.BooksExcelFile;
import com.nit.sj.repository.BooksExcelFileRepo;
import com.nit.sj.service.BooksExcelUploadService;
import com.nit.sj.utility.Helper;

@Service
public class BooksExcelUploadServiceImpl implements BooksExcelUploadService {

	@Autowired
	BooksExcelFileRepo booksExcelFileRepo;

	@Override
	public void uploadExcelintoDB(MultipartFile file) throws IOException {

		List<BooksExcelFile> excelFilesSaveDatabase = Helper.excelFilesInsertDatabase(file.getInputStream());

		booksExcelFileRepo.saveAll(excelFilesSaveDatabase);

	}

}
