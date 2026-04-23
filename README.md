# SETI Order Service - API REST con transformación JSON/XML

API REST desarrollada en Spring Boot que recibe pedidos en formato JSON, los transforma a XML SOAP, simula el envío a un sistema externo y retorna la respuesta transformada a JSON.

## 📋 Requisitos

- Java 17+
- Docker & Docker Compose
- Gradle 8.x

## 🚀 Ejecución

### Con Docker (Recomendado)

```bash
docker-compose up --build
```

La API estará disponible en: `http://localhost:8080`

### Sin Docker

```bash
./gradlew bootRun
```

## 🔧 Endpoints

### POST `/api/enviar-pedido`

**Request:**
```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

**Response:**
```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

## 🧪 Prueba con cURL

```bash
curl -X POST http://localhost:8080/api/enviar-pedido \
  -H "Content-Type: application/json" \
  -d '{
    "enviarPedido": {
      "numPedido": "75630275",
      "cantidadPedido": "1",
      "codigoEAN": "00110000765191002104587",
      "nombreProducto": "Armario INVAL",
      "numDocumento": "1113987400",
      "direccion": "CR 72B 45 12 APT 301"
    }
  }'
```

## 📊 Flujo de Transformación

1. **Recepción**: API recibe JSON del cliente
2. **Transformación JSON → XML**: Mapeo a estructura SOAP
3. **Simulación**: Mock del servicio externo (retorna XML)
4. **Transformación XML → JSON**: Parseo de respuesta SOAP
5. **Respuesta**: Retorna JSON al cliente

## 🗂️ Estructura del Proyecto
```
src/main/java/com/tech/test/seti/
├── controller/         # REST Controllers
├── service/           # Lógica de negocio y transformaciones
├── dto/               # DTOs para JSON
│   ├── request/
│   └── response/
└── model/             # Modelos SOAP con JAXB
└── soap/
```
## 🛠️ Tecnologías

- Spring Boot 3.x
- Java 17
- Gradle
- JAXB (Jakarta XML Binding)
- Lombok
- Docker

## 📝 Mapeo de Campos

### JSON → XML (Request)
| JSON              | XML SOAP    |
|-------------------|-------------|
| numPedido         | pedido      |
| cantidadPedido    | Cantidad    |
| codigoEAN         | EAN         |
| nombreProducto    | Producto    |
| numDocumento      | Cedula      |
| direccion         | Direccion   |

### XML → JSON (Response)
| XML SOAP | JSON         |
|----------|--------------|
| Codigo   | codigoEnvio  |
| Mensaje  | estado       |

## 📦 Build

```bash
./gradlew clean build
```

## 🐳 Docker Commands

```bash
# Build
docker-compose build

# Run
docker-compose up

# Stop
docker-compose down

# Logs
docker-compose logs -f
```

## 👤 Autor

Daniel Vargas Ordoñez

Prueba técnica - ACME Order Service