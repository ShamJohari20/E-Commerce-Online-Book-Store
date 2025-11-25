package com.nit.sj.service;

import com.nit.sj.entity.CartModule;

public interface CartModuleService {

	public CartModule addToCart(Long custemerId, Long bookId, int quantity);

	public void deleteToCart(Long id);

}
