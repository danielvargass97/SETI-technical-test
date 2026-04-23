package com.tech.test.seti.model.soap;

import lombok.Data;
import jakarta.xml.bind.annotation.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class SendOrderSoapResponse {

    @XmlElement(name = "EnvioPedidoResponse")
    private SoapOrderResponseData envioPedidoResponse;
}