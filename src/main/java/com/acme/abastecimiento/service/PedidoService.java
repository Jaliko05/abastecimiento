package com.acme.abastecimiento.service;

import com.acme.abastecimiento.client.EnvioPedidoClient;
import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import com.acme.abastecimiento.mapper.XmlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PedidoService {

    private final XmlMapper xmlMapper;
    private final EnvioPedidoClient envioPedidoClient;

    public PedidoResponse procesarPedido(PedidoRequest request) {
        log.info("Procesando pedido: {}", request.getEnviarPedido().getNumPedido());

        String soapRequest = xmlMapper.toSoapXml(request);
        String soapResponse = envioPedidoClient.sendSoapRequest(soapRequest);
        PedidoResponse response = xmlMapper.fromSoapXml(soapResponse);

        log.info("Pedido procesado exitosamente con código: {}",
                response.getEnviarPedidoRespuesta().getCodigoEnvio());

        return response;
    }
}
