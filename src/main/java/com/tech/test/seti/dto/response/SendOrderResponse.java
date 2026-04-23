package com.tech.test.seti.dto.response;

import lombok.Data;

@Data
public class SendOrderResponse {
    private OrderResponseData enviarPedidoRespuesta;

    @Data
    public static class OrderResponseData {
        private String codigoEnvio;
        private String estado;
    }
}