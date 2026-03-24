package com.tka.controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tka.model.Product;
import com.tka.model.User;
import com.tka.service.ProductService;

import jakarta.servlet.http.HttpSession;



@Controller
public class ProductController {

    private final User user;
	
	@Autowired
	ProductService productService;

    ProductController(User user) {
        this.user = user;
    }

	@GetMapping("/products")
	public String getProducts(Model model) {
		List<Product> products = productService.getProducts();
		model.addAttribute("products", products);
		return "allProductsDetails";
	}

	@GetMapping("/shop-products")
	public String shopProduct(Model model) {
		List<Product> products = productService.getProducts();
		model.addAttribute("products", products);
		return "shop";
	}

	@GetMapping("/cart-products")
	public String  cartProducts(Model model) {
		List<Product> cartProducts = productService.getCartProducts();
		model.addAttribute("cartProducts", cartProducts);
		model.addAttribute("totalPrice", productService.getTotalPrice());
		return "cart";
	}
 
	@PostMapping("/add-to-cart/{productId}")
	public String addToCart(@PathVariable int productId, Model model) {
		Product product = productService.addToCart(productId);
		System.err.println(" add-to-cart Prod >> " + product);
		model.addAttribute("msg", product.getProductName() + " : added to cart successful...");
		
		List<Product> products = productService.getProducts();
		model.addAttribute("products", products);
		return "shop";// redirect same page
	}

	@GetMapping("/buy-now")
	public String buyProducts( Model model) {
		List<Product> cartProducts = productService.getCartProducts();
		model.addAttribute("cartProducts", cartProducts);
		model.addAttribute("totalPrice", productService.getTotalPrice());
		model.addAttribute("totalBill", productService.getTotalBill());
		return "bill";
	}
	
	@GetMapping("/cart")
	public String viewCart() {
	    return "cart";
	}
	
	//correct
	//@PostMapping("/remove-from-cart/{id}")
	//public String removeFromCart(@PathVariable("id") int id, HttpSession session) {

	//    List<Product> cart = (List<Product>) session.getAttribute("cart");

	//    if(cart != null){
	//        cart.removeIf(p -> p.getProductId() == id);
	//    }

	 //   session.setAttribute("cart", cart);

	  //  return "redirect:/cart";
	//}
	
	
	
	
	
	    
	
	@PostMapping("/remove-from-cart/{id}")
	public String removeFromCart(@PathVariable("id") int id, HttpSession session) {

	    List<Product> cart = (List<Product>) session.getAttribute("cart");

	    if (cart != null) {

	        Iterator<Product> iterator = cart.iterator();

	        while (iterator.hasNext()) {
	            Product p = iterator.next();

	            if (p.getProductId() == id) {
	                iterator.remove();   // removes ONLY that product
	                break;               // stop after removing one
	            }
	        }
	    }

	    session.setAttribute("cart", cart);

	    return "redirect:/cart";
	}
    }


    
	
	


