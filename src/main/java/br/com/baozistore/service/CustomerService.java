package br.com.baozistore.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.baozistore.constants.ErrorMessages;
import br.com.baozistore.exception.CustomerHasOrdersException;
import br.com.baozistore.exception.CustomerNotFoundException;
import br.com.baozistore.model.Customer;
import br.com.baozistore.repository.CustomerRepository;
import br.com.baozistore.repository.OrderRepository;


@Service
public class CustomerService {
	
	private CustomerRepository repository;
	private OrderRepository orderRepository;
	
	CustomerService(
			CustomerRepository customerRepository,
			OrderRepository orderRepository) {
		
		this.repository = customerRepository;
		this.orderRepository = orderRepository;
	}
	
	// ========================================================
    // Find all records
    // ========================================================
	public List<Customer> findAll() {
        return repository.findAll();
    }
	
	// ========================================================
    // Find by ID
    // ========================================================
	public Customer findById(Long id) {

        return repository.findById(id)
        		.orElseThrow(() -> new CustomerNotFoundException(
                		ErrorMessages.CUSTOMER_NOT_FOUND));
    }
	
	// ========================================================
    // Create Customer
    // ========================================================
	public Customer create(Customer customer) {
		
		customer.setRegisteredAt(LocalDate.now());
		
		return repository.save(customer);
	}
	
	// ========================================================
    // Update Customer
    // ========================================================
	public Customer update(Long id, Customer customer) {

	    Customer customerRegistered = recoverCustomer(id);

	    customerRegistered.setName(customer.getName());

	    return repository.save(customerRegistered);
	}
	
	// ========================================================
    // Delete Customer
    // ========================================================
	@Transactional
	public void delete(Long id) {

        if (!repository.existsById(id))
            throw new CustomerNotFoundException(
            		ErrorMessages.CUSTOMER_NOT_FOUND);
        
        if (orderRepository.existsByCustomer_Id(id))
            throw new CustomerHasOrdersException(
                    ErrorMessages.CUSTOMER_HAS_ORDERS);

        repository.deleteById(id);
    }
	
	// --------------------------------------------------------
	// Customer Lookup Helper
	// --------------------------------------------------------
	public Customer recoverCustomer(Long id) {
		
	    return repository.findById(id)
	            .orElseThrow(() -> new CustomerNotFoundException(
	                    ErrorMessages.CUSTOMER_NOT_FOUND));
	}
	
}
