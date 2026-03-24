package com.tka.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.ProductDao;
import com.tka.model.Product;

@Service
public class ProductService {
	
	@Autowired
	ProductDao productDao;

	List<Product> productList; // new ArrayList();
	
	public ProductService() {
		if (productList == null)
			productList = new ArrayList<>();
	}
	

	public List<Product> getProducts() {
		return productDao.findAll();
	}

	public Product getProductById(int id) {
		return productDao.getById(id);
	}

	public Product addToCart(int id) {
		Product productFromDb = productDao.getById(id);
		for(Product p : productList) {
			if(p.getProductId() == id) {
		p.setQty(p.getQty() + 1); //
		
		return p ;
	}}
	
	productFromDb.setQty(1);
	productList.add(productFromDb);
	return productFromDb;
}

	public List<Product> getCartProducts() {
		return productList;
	}

	public double getTotalPrice() {
		double totalPrice = 0;
		for (Product product : productList) {
			totalPrice += product.getQty() * product.getPrice();
		}
		return totalPrice;
	}

	public double getTotalBill() {
		double totalBill = 0;
		for (Product product : productList) {
			totalBill += product.getQty() * product.getPrice();
		}
		return totalBill;
	}

}
