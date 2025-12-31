package com.acme.abastecimiento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequest {

    @JsonProperty("enviarPedido")
    private EnvioPedidoData enviarPedido;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EnvioPedidoData {

        private String numPedido;
        private String cantidadPedido;
        private String codigoEAN;
        private String nombreProducto;
        private String numDocumento;
        private String direccion;
    }
}
