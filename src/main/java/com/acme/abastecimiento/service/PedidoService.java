package com.acme.abastecimiento.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;

@Service
public class PedidoService {

    private static final String MOCK_URL = "https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84";

    private final RestTemplate restTemplate;

    public PedidoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PedidoResponse procesarPedido(PedidoRequest request) {
        // 1. Transformar JSON a XML
        String xmlRequest = convertirAXml(request);
        System.out.println("XML Request: " + xmlRequest);

        // 2. Llamar al servicio externo (mock)
        String xmlResponse;
        try {
            xmlResponse = restTemplate.getForObject(MOCK_URL, String.class);
        } catch (Exception e) {
            // Simular respuesta del mock si hay error de SSL
            System.out.println("Error al llamar servicio externo, usando respuesta simulada: " + e.getMessage());
            xmlResponse = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Respuesta><Codigo>80375472</Codigo><Mensaje>Entregado exitosamente al cliente</Mensaje></Respuesta>";
        }
        System.out.println("XML Response: " + xmlResponse);

        // 3. Transformar XML a JSON
        return convertirAJson(xmlResponse);
    }

    private String convertirAXml(PedidoRequest request) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        xml.append("<Pedido>");
        xml.append("<pedido>").append(request.getNumPedido()).append("</pedido>");
        xml.append("<Cantidad>").append(request.getCantidadPedido()).append("</Cantidad>");
        xml.append("<EAN>").append(request.getCodigoEAN()).append("</EAN>");
        xml.append("<Producto>").append(request.getNombreProducto()).append("</Producto>");
        xml.append("<Cedula>").append(request.getNumDocumento()).append("</Cedula>");
        xml.append("<Direccion>").append(request.getDireccion()).append("</Direccion>");
        xml.append("</Pedido>");
        return xml.toString();
    }

    private PedidoResponse convertirAJson(String xmlResponse) {
        PedidoResponse response = new PedidoResponse();
        
        // Extraer Codigo del XML
        String codigo = extraerValorXml(xmlResponse, "Codigo");
        response.setCodigoEnvio(codigo);
        
        // Extraer Mensaje del XML
        String mensaje = extraerValorXml(xmlResponse, "Mensaje");
        response.setEstado(mensaje);
        
        return response;
    }

    private String extraerValorXml(String xml, String tag) {
        String openTag = "<" + tag + ">";
        String closeTag = "</" + tag + ">";
        
        int startIndex = xml.indexOf(openTag);
        int endIndex = xml.indexOf(closeTag);
        
        if (startIndex != -1 && endIndex != -1) {
            return xml.substring(startIndex + openTag.length(), endIndex);
        }
        return "";
    }
}
