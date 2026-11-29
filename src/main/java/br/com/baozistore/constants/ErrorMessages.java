package br.com.baozistore.constants;

public final class ErrorMessages {

    private ErrorMessages() {}
    
    public static final String CUSTOMER_NOT_FOUND =
    		"O cliente informado não foi encontrado.";

    public static final String PRODUCT_NOT_FOUND =
    		"O produto informado não foi encontrado.";
    
    public static final String ORDER_NOT_FOUND =
    		"O pedido informado não foi encontrado.";

    public static final String PRODUCT_OUT_OF_STOCK =
    		"O produto não possui estoque disponível.";
    
    public static final String INSUFFICIENT_STOCK =
            "Estoque insuficiente para atender à quantidade solicitada.";
    
    public static final String CUSTOMER_HAS_ORDERS =
            "Não é possível excluir o cliente, pois existem pedidos associados ao mesmo.";
    
    public static final String PRODUCT_HAS_ORDERS =
            "Não é possível excluir o produto, pois existem pedidos associados ao mesmo.";
}