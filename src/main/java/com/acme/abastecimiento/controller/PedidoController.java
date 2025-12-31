package com.acme.abastecimiento.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import com.acme.abastecimiento.service.PedidoService;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> enviarPedido(@RequestBody PedidoRequest request) {
        PedidoResponse response = pedidoService.procesarPedido(request);
        return ResponseEntity.ok(response);
    }
}
