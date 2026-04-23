package com.tech.test.seti.model.soap;

import lombok.Data;
import jakarta.xml.bind.annotation.*;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class SoapOrderResponseData {

    @XmlElement(name = "Codigo")
    private String codigo;

    @XmlElement(name = "Mensaje")
    private String mensaje;
}