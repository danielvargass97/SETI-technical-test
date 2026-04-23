package com.tech.test.seti.dto.request;

import lombok.Data;

@Data
public class SendOrderRequest {
    private PedidoData enviarPedido;

    @Data
    public static class PedidoData {
        private String numPedido;
        private String cantidadPedido;
        private String codigoEAN;
        private String nombreProducto;
        private String numDocumento;
        private String direccion;
    }
}