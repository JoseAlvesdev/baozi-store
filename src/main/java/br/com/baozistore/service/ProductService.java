package br.com.baozistore.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.baozistore.constants.ErrorMessages;
import br.com.baozistore.exception.ProductHasOrdersException;
import br.com.baozistore.exception.ProductNotFoundException;
import br.com.baozistore.model.Product;
import br.com.baozistore.repository.ProductRepository;
import br.com.baozistore.repository.OrderRepository;

@Service
public class ProductService {
	
	private ProductRepository repository;
	private OrderRepository orderRepository;
	
	ProductService(
			ProductRepository productRepository,
			OrderRepository orderRepository) {
		
		this.repository = productRepository;
		this.orderRepository = orderRepository;
	}
	
	// ========================================================
    // Find all records
    // ========================================================
	public List<Product> findAll() {
        return repository.findAll();
    }
	
	// ========================================================
    // Find by ID
    // ========================================================
	public Product findById(Long id) {

        return repository.findById(id)
        		.orElseThrow(() -> new ProductNotFoundException(
                		ErrorMessages.PRODUCT_NOT_FOUND));
    }
	
	// ========================================================
    // Create Product
    // ========================================================
	public Product create(Product product) {
		
		product.setCreatedAt(LocalDateTime.now());
		
		return repository.save(product);
	}
	
	// ========================================================
    // Update Product
    // ========================================================
	public Product update(Long id, Product product) {

	    Product productRegistered = recoverProduct(id);

	    productRegistered.setName(product.getName());
	    productRegistered.setPrice(product.getPrice());
	    productRegistered.setQuantity(product.getQuantity());

	    return repository.save(productRegistered);
	}
	
	// ========================================================
    // Delete Product
    // ========================================================
	@Transactional
	public void delete(Long id) {

        if (!repository.existsById(id))
            throw new ProductNotFoundException(
            		ErrorMessages.PRODUCT_NOT_FOUND);
        
        if (orderRepository.existsByCustomer_Id(id))
            throw new ProductHasOrdersException(
                    ErrorMessages.PRODUCT_HAS_ORDERS);

        repository.deleteById(id);
    }
	
	// --------------------------------------------------------
    // Product Lookup Helper
    // --------------------------------------------------------
	public Product recoverProduct(Long id) {
		
		return repository.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException(
	                    ErrorMessages.PRODUCT_NOT_FOUND));
	}
	
}
