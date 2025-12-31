package com.acme.abastecimiento.controller;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import com.acme.abastecimiento.service.PedidoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PedidoService pedidoService;

    @Test
    void enviarPedido_debeRetornarRespuestaExitosa() throws Exception {
        PedidoRequest.EnvioPedidoData pedidoData = new PedidoRequest.EnvioPedidoData(
                "75630275", "1", "00110000765191002104587",
                "Armario INVAL", "1113987400", "CR 72B 45 12 APT 301"
        );
        PedidoRequest request = new PedidoRequest(pedidoData);

        PedidoResponse.EnvioPedidoRespuestaData respuestaData
                = new PedidoResponse.EnvioPedidoRespuestaData("80375472", "Entregado exitosamente al cliente");
        PedidoResponse response = new PedidoResponse(respuestaData);

        when(pedidoService.procesarPedido(any())).thenReturn(response);

        mockMvc.perform(post("/api/pedidos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.enviarPedidoRespuesta.codigoEnvio").value("80375472"))
                .andExpect(jsonPath("$.enviarPedidoRespuesta.estado").value("Entregado exitosamente al cliente"));
    }
}
