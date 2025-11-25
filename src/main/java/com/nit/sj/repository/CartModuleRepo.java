package com.nit.sj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.sj.entity.BooksModule;
import com.nit.sj.entity.CartModule;
import com.nit.sj.entity.Customer;

public interface CartModuleRepo extends JpaRepository<CartModule, Long>{

	CartModule findByCustomerAndBooksModule(Customer customer, BooksModule booksModule);


}
