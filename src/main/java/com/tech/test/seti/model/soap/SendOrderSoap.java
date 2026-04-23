package com.tech.test.seti.model.soap;

import lombok.Data;
import jakarta.xml.bind.annotation.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class SendOrderSoap {

    @XmlElement(name = "EnvioPedidoRequest")
    private SendOrderSoapRequest envioPedidoRequest;
}