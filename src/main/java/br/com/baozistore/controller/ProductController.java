package br.com.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.baozistore.model.Product;
import br.com.baozistore.service.ProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

import br.com.baozistore.dto.ErrorResponseDTO;

@Tag(
    name = "Products",
    description = "Operações para gerenciamento de produtos."
)
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(
    		ProductService productService) {
    	
        this.service = productService;
    }

    // ========================================================
    // GET All Products
    // ========================================================
    @Operation(
	    summary = "Listar produtos",
	    description = "Retorna todos os produtos cadastrados."
	)
	@ApiResponse(
	    responseCode = "200",
	    description = "Lista de produtos retornada com sucesso."
	)
    @GetMapping
    public List<Product> getProducts() {
        return service.findAll();
    }

    // ========================================================
    // GET Product by ID
    // ========================================================
    @Operation(
	    summary = "Consultar produto por ID",
	    description = "Busca um produto cadastrado utilizando seu identificador."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Produto encontrado."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Produto não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(
    		@PathVariable Long id) {
    	
    	Product product = service.findById(id);
    	
        return ResponseEntity.ok(product);
    }

    // ========================================================
    // POST Create Product
    // ========================================================
    @Operation(
	    summary = "Cadastrar produto",
	    description = "Registra um novo produto no catálogo da Baozi Store."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "201",
	        description = "Produto cadastrado com sucesso."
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
    public ResponseEntity<Product> postProduct(
    		@Valid @RequestBody Product product) {

        Product registeredProduct = service.create(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registeredProduct);
    }
    
    // ========================================================
    // PUT Update Product
    // ========================================================
    @Operation(
	    summary = "Atualizar produto",
	    description = "Atualiza os dados de um produto existente, incluindo seu preço e quantidade em estoque."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "200",
	        description = "Produto atualizado com sucesso."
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
	        description = "Produto não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @PutMapping("/{id}")
    public ResponseEntity<Product> putProduct(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {

        Product updatedProduct = service.update(id, product);

        return ResponseEntity.ok(updatedProduct);
    }

    // ========================================================
    // DELETE Delete Product
    // ========================================================
    @Operation(
	    summary = "Excluir produto",
	    description = "Remove um produto do catálogo, desde que não possua pedidos associados."
	)
	@ApiResponses({
	    @ApiResponse(
	        responseCode = "204",
	        description = "Produto excluído com sucesso."
	    ),
	    @ApiResponse(
	        responseCode = "404",
	        description = "Produto não encontrado.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    ),
	    @ApiResponse(
	        responseCode = "409",
	        description = "Produto possui pedidos associados e não pode ser excluído.",
	        content = @Content(
	            schema = @Schema(implementation = ErrorResponseDTO.class)
	        )
	    )
	})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
    		@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
