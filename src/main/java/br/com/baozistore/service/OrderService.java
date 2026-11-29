
package br.com.baozistore.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.baozistore.constants.ErrorMessages;
import br.com.baozistore.dto.OrderRequestDTO;
import br.com.baozistore.exception.InsufficientStockException;
import br.com.baozistore.exception.OrderNotFoundExeception;
import br.com.baozistore.model.Customer;
import br.com.baozistore.model.Order;
import br.com.baozistore.model.Product;
import br.com.baozistore.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final CustomerService customerService;
    private final ProductService productService;

    public OrderService(
            OrderRepository orderRepository,
            CustomerService customerService,
            ProductService productService) {

        this.repository = orderRepository;
        this.customerService = customerService;
        this.productService = productService;
    }
    
    // ========================================================
    // Find all records
    // ========================================================
	public List<Order> findAll() {
        return repository.findAll();
    }
	
	// ========================================================
    // Find by ID
    // ========================================================
	public Order findById(Long id) {

        return repository.findById(id)
        		.orElseThrow(() -> new OrderNotFoundExeception(
                		ErrorMessages.ORDER_NOT_FOUND));
    }
    
    // ========================================================
    // Create Order
    // ========================================================
	@Transactional
	public Order create(OrderRequestDTO orderRequestDTO) {

	    Long customerId = orderRequestDTO.getCustomerId();
	    Long productId = orderRequestDTO.getProductId();

	    // Recovers the informed customer
	    Customer customer = customerService.recoverCustomer(productId);

	    // Retrieve the specified product
	    Product product = productService.recoverProduct(productId);
	    
	    // Check if there is stock
	    if (!Boolean.TRUE.equals(product.getInStock()))
	        throw new InsufficientStockException(
	                ErrorMessages.PRODUCT_OUT_OF_STOCK);

	    Integer orderQuantity = orderRequestDTO.getQuantity();
	    Integer productQuantity = product.getQuantity();

	    // Check if there is enough quantity
	    if (orderQuantity > productQuantity)
	        throw new InsufficientStockException(
	                ErrorMessages.INSUFFICIENT_STOCK
	                + " Quantidade solicitada: " + orderQuantity
	                + ". Quantidade disponível: " + productQuantity + ".");

	    // Update inventory
	    product.setQuantity(productQuantity - orderQuantity);

	    Order order = new Order();

	    order.setCustomer(customer);
	    order.setProduct(product);
	    order.setQuantity(orderQuantity);
	    
	    return repository.save(order);
	}
	
	// ========================================================
    // Update Order
    // ========================================================
	@Transactional
	public Order update(Long id, OrderRequestDTO orderRequestDTO) {

	    // Retrieve the current order.
	    Order orderRegistered = recoverOrder(id);

	    // Recovers the informed customer
	    Customer customer = customerService.recoverCustomer(id);

	    // Retrieve the specified product
	    Product newProduct = productService.recoverProduct(orderRequestDTO.getProductId());

	    // Retrieves previous data
	    Product oldProduct = orderRegistered.getProduct();
	    Integer oldQuantity = orderRegistered.getQuantity();
	    Integer newQuantity = orderRequestDTO.getQuantity();

	    // Checks if the product in the order has been changed
	    if (oldProduct.getId().equals(newProduct.getId())) {

	        Integer difference = newQuantity - oldQuantity;

	        // Checks if there is sufficient stock for the increase
	        if (difference > 0 && newProduct.getQuantity() < difference)
	            throw new InsufficientStockException(
	                    ErrorMessages.INSUFFICIENT_STOCK);

	        // Adjusts inventory for the difference
	        newProduct.setQuantity(newProduct.getQuantity() - difference);

	    } else {

	    	// Returns the quantity from the previous order to stock
	        oldProduct.setQuantity(
	                oldProduct.getQuantity() + oldQuantity);

	        // Check the availability of the new product
	        if (!Boolean.TRUE.equals(newProduct.getInStock()))
	            throw new InsufficientStockException(
	                    ErrorMessages.PRODUCT_OUT_OF_STOCK);

	        if (newQuantity > newProduct.getQuantity())
	            throw new InsufficientStockException(
	                    ErrorMessages.INSUFFICIENT_STOCK);

	        // Discounts the quantity of the new product
	        newProduct.setQuantity(
	                newProduct.getQuantity() - newQuantity);
	    }

	    orderRegistered.setCustomer(customer);
	    orderRegistered.setProduct(newProduct);
	    orderRegistered.setQuantity(newQuantity);

	    return repository.save(orderRegistered);
	}
    
    // ========================================================
    // Delete Order
    // ========================================================
	@Transactional
	public void delete(Long id) {
		
	    Order order = recoverOrder(id);

	    // Retrieves the product associated with the order
	    Product product = order.getProduct();

	    Integer orderQuantity = order.getQuantity();
	    Integer productQuantity = product.getQuantity();

	    // Restores stock
	    product.setQuantity(productQuantity + orderQuantity);

	    repository.delete(order);
	}
	
	// --------------------------------------------------------
	// Order Lookup Helper
	// --------------------------------------------------------
	public Order recoverOrder(Long id) {
		
	    return repository.findById(id)
	            .orElseThrow(() -> new OrderNotFoundExeception(
	                    ErrorMessages.ORDER_NOT_FOUND));
	}
    
}
