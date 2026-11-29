package br.com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.baozistore.model.Order;

@Repository
public interface OrderRepository extends JpaRepository <Order, Long> {
	
	boolean existsByCustomer_Id(Long customerId);

}
