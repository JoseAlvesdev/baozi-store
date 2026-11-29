package br.com.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import br.com.baozistore.dto.ErrorResponseDTO;
import br.com.baozistore.model.Customer;
import br.com.baozistore.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@Tag(
    name = "Customers",
    description = "Operações para gerenciamento de clientes."
)
@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(
    		CustomerService customerService) {
    	
        this.service = customerService;
    }

    // ========================================================
    // GET All Customers
    // ========================================================
    @Operation(
	    summary = "Listar clientes",
	    description = "Retorna todos os clientes cadastrados."
	)
	@ApiResponse(
	    responseCode = "200",
	    description = "Lista de clientes retornada com sucesso."
	)
    @GetMapping
    public List<Customer> getCustomers() {
        return service.findAll();
    }

    // ========================================================
    // GET Customer by ID
    // ========================================================
    @Operation(
	    summary = "Consultar cliente por ID",
	    description = "Busca um cliente cadastrado utilizando seu identificador."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Cliente encontrado."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Cliente não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(
    		@PathVariable Long id) {
    	
    	Customer customer = service.findById(id);

        return ResponseEntity.ok(customer);
    }

    // ========================================================
    // POST Create Customer
    // ========================================================
    @Operation(
	    summary = "Cadastrar cliente",
	    description = "Registra um novo cliente. A data de cadastro é definida automaticamente pelo sistema."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "201",
	        description = "Cliente cadastrado com sucesso."
	    ),
	    @ApiResponse(
	        responseCode = "400",
	        description = "Dados informados são inválidos.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @PostMapping
    public ResponseEntity<Customer> postCustomer(
    		@Valid @RequestBody Customer customer) {

        Customer registeredCustomer = service.create(customer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registeredCustomer);
    }
    
    // ========================================================
    // PUT Update Customer
    // ========================================================
    @Operation(
	    summary = "Atualizar cliente",
	    description = "Atualiza os dados de um cliente existente."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Cliente atualizado com sucesso."
	    ),
	    @ApiResponse(
	        responseCode = "400",
	        description = "Dados informados são inválidos.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Cliente não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @PutMapping("/{id}")
    public ResponseEntity<Customer> putCustomer(
            @PathVariable Long id,
            @Valid @RequestBody Customer customer) {

        Customer updatedCustomer = service.update(id, customer);

        return ResponseEntity.ok(updatedCustomer);
    }

    // ========================================================
    // DELETE Delete Customer
    // ========================================================
    @Operation(
	    summary = "Excluir cliente",
	    description = "Remove um cliente, desde que não possua pedidos associados."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "204",
	        description = "Cliente excluído com sucesso."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Cliente não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    ),
	    @ApiResponse(
	        responseCode = "409",
	        description = "Cliente possui pedidos associados e não pode ser excluído.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(
    		@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
