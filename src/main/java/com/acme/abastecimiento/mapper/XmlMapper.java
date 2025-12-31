package com.acme.abastecimiento.mapper;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Component
public class XmlMapper {

    private static final String SOAP_ENVELOPE_TEMPLATE = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
               <soapenv:Header/>
               <soapenv:Body>
                  <env:EnvioPedidoAcme>
                     <EnvioPedidoRequest>
                        <pedido>%s</pedido>
                        <Cantidad>%s</Cantidad>
                        <EAN>%s</EAN>
                        <Producto>%s</Producto>
                        <Cedula>%s</Cedula>
                        <Direccion>%s</Direccion>
                     </EnvioPedidoRequest>
                  </env:EnvioPedidoAcme>
               </soapenv:Body>
            </soapenv:Envelope>""";

    public String toSoapXml(PedidoRequest request) {
        PedidoRequest.EnvioPedidoData data = request.getEnviarPedido();

        String xml = String.format(SOAP_ENVELOPE_TEMPLATE,
                escapeXml(data.getNumPedido()),
                escapeXml(data.getCantidadPedido()),
                escapeXml(data.getCodigoEAN()),
                escapeXml(data.getNombreProducto()),
                escapeXml(data.getNumDocumento()),
                escapeXml(data.getDireccion())
        );

        log.debug("Generated SOAP XML: {}", xml);
        return xml;
    }

    public PedidoResponse fromSoapXml(String xml) {
        log.debug("Parsing SOAP XML response");

        String codigo = extractValue(xml, "Codigo");
        String mensaje = extractValue(xml, "Mensaje");

        PedidoResponse.EnvioPedidoRespuestaData respuestaData
                = new PedidoResponse.EnvioPedidoRespuestaData(codigo, mensaje);

        return new PedidoResponse(respuestaData);
    }

    private String extractValue(String xml, String tagName) {
        Pattern pattern = Pattern.compile("<" + tagName + ">([^<]*)</" + tagName + ">");
        Matcher matcher = pattern.matcher(xml);
        return matcher.find() ? matcher.group(1) : "";
    }

    private String escapeXml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
