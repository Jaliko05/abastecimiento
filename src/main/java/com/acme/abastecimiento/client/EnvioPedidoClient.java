package com.acme.abastecimiento.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class EnvioPedidoClient {

    private final RestTemplate restTemplate;
    private final String soapEndpoint;

    public EnvioPedidoClient(RestTemplate restTemplate,
            @Value("${soap.envio.pedido.url}") String soapEndpoint) {
        this.restTemplate = restTemplate;
        this.soapEndpoint = soapEndpoint;
    }

    public String sendSoapRequest(String soapXml) {
        try {
            log.info("Sending SOAP request to: {}", soapEndpoint);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_XML);
            headers.set("SOAPAction", "EnvioPedidoAcme");

            HttpEntity<String> entity = new HttpEntity<>(soapXml, headers);
            ResponseEntity<String> response = restTemplate.exchange(
                    soapEndpoint,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            log.info("SOAP response received with status: {}", response.getStatusCode());
            return response.getBody();

        } catch (HttpClientErrorException.NotFound e) {
            log.warn("Servicio SOAP no disponible (404). Retornando respuesta simulada para demostración");
            return getSimulatedSoapResponse();
        } catch (RestClientException e) {
            log.error("Error calling SOAP service: {}", e.getMessage());
            throw new RuntimeException("Error al comunicarse con el servicio de envío", e);
        }
    }

    private String getSimulatedSoapResponse() {
        return """
                <?xml version="1.0" encoding="UTF-8"?>
                <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
                    <soap:Body>
                        <enviarPedidoRespuesta>
                            <Codigo>SIM-80375472</Codigo>
                            <Mensaje>Respuesta simulada - Servicio externo no disponible (estado: SIMULADO)</Mensaje>
                        </enviarPedidoRespuesta>
                    </soap:Body>
                </soap:Envelope>
                """;
    }
}
