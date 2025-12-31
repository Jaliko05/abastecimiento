package com.acme.abastecimiento.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {

    @JsonProperty("enviarPedidoRespuesta")
    private EnvioPedidoRespuestaData enviarPedidoRespuesta;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EnvioPedidoRespuestaData {

        private String codigoEnvio;
        private String estado;
    }
}
