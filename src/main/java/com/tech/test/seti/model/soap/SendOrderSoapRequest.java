package com.tech.test.seti.model.soap;

import lombok.Data;
import jakarta.xml.bind.annotation.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class SendOrderSoapRequest {

    @XmlElement(name = "pedido")
    private String pedido;

    @XmlElement(name = "Cantidad")
    private String cantidad;

    @XmlElement(name = "EAN")
    private String ean;

    @XmlElement(name = "Producto")
    private String producto;

    @XmlElement(name = "Cedula")
    private String cedula;

    @XmlElement(name = "Direccion")
    private String direccion;
}