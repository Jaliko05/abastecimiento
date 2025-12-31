package com.acme.abastecimiento.controller;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import com.acme.abastecimiento.service.PedidoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResponse> enviarPedido(@RequestBody PedidoRequest request) {
        log.info("Recibida solicitud de envío de pedido");
        PedidoResponse response = pedidoService.procesarPedido(request);
        return ResponseEntity.ok(response);
    }
}
