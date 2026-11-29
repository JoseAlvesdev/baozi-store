package br.com.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import br.com.baozistore.dto.OrderRequestDTO;
import br.com.baozistore.model.Order;
import br.com.baozistore.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import br.com.baozistore.dto.ErrorResponseDTO;

@Tag(
    name = "Orders",
    description = "Operações para gerenciamento de pedidos."
)
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(
    		OrderService orderService) {
    	
        this.service = orderService;
    }

    // ========================================================
    // GET All Orders
    // ========================================================
    @Operation(
	    summary = "Listar pedidos",
	    description = "Retorna todos os pedidos cadastrados."
	)
	@ApiResponse(
	    responseCode = "200",
	    description = "Lista de pedidos retornada com sucesso."
	)
    @GetMapping
    public List<Order> getOrders() {
        return service.findAll();
    }

    // ========================================================
    // GET Order by ID
    // ========================================================
    @Operation(
	    summary = "Consultar pedido por ID",
	    description = "Busca um pedido cadastrado utilizando seu identificador."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Pedido encontrado."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Pedido não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(
    		@PathVariable Long id) {
    	
    	Order order = service.findById(id);
    	
        return ResponseEntity.ok(order);
    }

    // ========================================================
    // POST Create Order
    // ========================================================
    @Operation(
	    summary = "Registrar pedido",
	    description = "Registra um novo pedido, vinculando um cliente e um produto existentes. O estoque é atualizado automaticamente."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "201",
	        description = "Pedido registrado com sucesso."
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
	        description = "Cliente ou produto não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    ),
	    @ApiResponse(
	        responseCode = "409",
	        description = "Estoque insuficiente ou produto indisponível.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @PostMapping
    public ResponseEntity<Order> postOrder(
    		@Valid @RequestBody OrderRequestDTO orderRequestDTO) {

        Order orderRegistered = service.create(orderRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderRegistered);
    }
    
    // ========================================================
    // PUT Update Order
    // ========================================================
    @Operation(
	    summary = "Atualizar pedido",
	    description = "Atualiza os dados de um pedido existente, ajustando o estoque dos produtos envolvidos."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Pedido atualizado com sucesso."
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
	        description = "Pedido, cliente ou produto não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    ),
	    @ApiResponse(
	        responseCode = "409",
	        description = "Estoque insuficiente ou produto indisponível.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @PutMapping("/{id}")
    public ResponseEntity<Order> putOrder(
            @PathVariable Long id,
            @Valid @RequestBody OrderRequestDTO orderRequestDTO) {

        Order updatedOrder = service.update(id, orderRequestDTO);

        return ResponseEntity.ok(updatedOrder);
    }

    // ========================================================
    // DELETE Delete Order
    // ========================================================
    @Operation(
	    summary = "Excluir pedido",
	    description = "Exclui um pedido existente e restaura ao estoque a quantidade de produtos correspondente."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "204",
	        description = "Pedido excluído com sucesso."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Pedido não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
    		@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
