package com.acme.abastecimiento.mapper;

import com.acme.abastecimiento.dto.PedidoRequest;
import com.acme.abastecimiento.dto.PedidoResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class XmlMapperTest {

    private final XmlMapper xmlMapper = new XmlMapper();

    @Test
    void toSoapXml_debeGenerarXmlCorrectamente() {
        PedidoRequest.EnvioPedidoData data = new PedidoRequest.EnvioPedidoData(
                "75630275", "1", "00110000765191002104587",
                "Armario INVAL", "1113987400", "CR 72B 45 12 APT 301"
        );
        PedidoRequest request = new PedidoRequest(data);

        String xml = xmlMapper.toSoapXml(request);

        assertThat(xml).contains("<pedido>75630275</pedido>");
        assertThat(xml).contains("<Cantidad>1</Cantidad>");
        assertThat(xml).contains("<EAN>00110000765191002104587</EAN>");
        assertThat(xml).contains("<Producto>Armario INVAL</Producto>");
        assertThat(xml).contains("<Cedula>1113987400</Cedula>");
        assertThat(xml).contains("<Direccion>CR 72B 45 12 APT 301</Direccion>");
        assertThat(xml).contains("soapenv:Envelope");
    }

    @Test
    void fromSoapXml_debeExtraerDatosCorrectamente() {
        String xmlResponse = """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
                   <soapenv:Body>
                      <EnvioPedidoResponse>
                         <Codigo>80375472</Codigo>
                         <Mensaje>Entregado exitosamente al cliente</Mensaje>
                      </EnvioPedidoResponse>
                   </soapenv:Body>
                </soapenv:Envelope>""";

        PedidoResponse response = xmlMapper.fromSoapXml(xmlResponse);

        assertThat(response.getEnviarPedidoRespuesta().getCodigoEnvio()).isEqualTo("80375472");
        assertThat(response.getEnviarPedidoRespuesta().getEstado()).isEqualTo("Entregado exitosamente al cliente");
    }
}
