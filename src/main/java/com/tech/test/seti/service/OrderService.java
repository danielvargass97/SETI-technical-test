package com.tech.test.seti.service;

import com.tech.test.seti.dto.request.SendOrderRequest;
import com.tech.test.seti.dto.response.SendOrderResponse;
import com.tech.test.seti.model.soap.*;
import jakarta.xml.bind.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.StringReader;
import java.io.StringWriter;

@Slf4j
@Service
public class OrderService {

    public SendOrderResponse processOrder(SendOrderRequest request) {
        // 1. Transform JSON to XML
        String xmlRequest = jsonToXml(request);
        log.info("XML Request generated: {}", xmlRequest);

        // 2. Mock external service call
        String xmlResponse = mockExternalService();
        log.info("XML Response received: {}", xmlResponse);

        // 3. Transform XML to JSON
        SendOrderResponse response = xmlToJson(xmlResponse);

        return response;
    }

    private String jsonToXml(SendOrderRequest request) {
        try {
            Envelope envelope = new Envelope();
            Body body = new Body();
            SendOrderSoap sendOrderSoap = new SendOrderSoap();
            SendOrderSoapRequest soapRequest = new SendOrderSoapRequest();

            // Mapping
            soapRequest.setPedido(request.getEnviarPedido().getNumPedido());
            soapRequest.setCantidad(request.getEnviarPedido().getCantidadPedido());
            soapRequest.setEan(request.getEnviarPedido().getCodigoEAN());
            soapRequest.setProducto(request.getEnviarPedido().getNombreProducto());
            soapRequest.setCedula(request.getEnviarPedido().getNumDocumento());
            soapRequest.setDireccion(request.getEnviarPedido().getDireccion());

            sendOrderSoap.setEnvioPedidoRequest(soapRequest);
            body.setEnvioPedidoAcme(sendOrderSoap);
            envelope.setBody(body);

            // Marshal to XML
            JAXBContext context = JAXBContext.newInstance(Envelope.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter writer = new StringWriter();
            marshaller.marshal(envelope, writer);

            return writer.toString();
        } catch (Exception e) {
            log.error("Error transforming JSON to XML", e);
            throw new RuntimeException("Error in JSON to XML transformation", e);
        }
    }

    private String mockExternalService() {
        // Mock XML response
        return """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
               <soapenv:Header/>
               <soapenv:Body>
                  <env:EnvioPedidoAcmeResponse>
                     <EnvioPedidoResponse>
                        <Codigo>80375472</Codigo>
                        <Mensaje>Entregado exitosamente al cliente</Mensaje>
                     </EnvioPedidoResponse>
                  </env:EnvioPedidoAcmeResponse>
               </soapenv:Body>
            </soapenv:Envelope>
            """;
    }

    private SendOrderResponse xmlToJson(String xml) {
        try {
            JAXBContext context = JAXBContext.newInstance(Envelope.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            Envelope envelope = (Envelope) unmarshaller.unmarshal(new StringReader(xml));

            SendOrderResponse response = new SendOrderResponse();
            SendOrderResponse.OrderResponseData data = new SendOrderResponse.OrderResponseData();

            SoapOrderResponseData soapData = envelope.getBody().getEnvioPedidoAcmeResponse().getEnvioPedidoResponse();            data.setCodigoEnvio(soapData.getCodigo());
            data.setEstado(soapData.getMensaje());

            response.setEnviarPedidoRespuesta(data);

            return response;
        } catch (Exception e) {
            log.error("Error transforming XML to JSON", e);
            throw new RuntimeException("Error in XML to JSON transformation", e);
        }
    }
}