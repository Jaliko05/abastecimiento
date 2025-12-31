# 🚚 API de Abastecimiento - ACME

API REST para el ciclo de abastecimiento de la compañía ACME. Permite a la tienda Carrera 70 enviar pedidos mediante JSON y realiza la transformación a XML para comunicarse con el sistema de envíos.

## 📋 Descripción

Este servicio actúa como middleware de integración:

- Recibe peticiones **JSON** (REST)
- Transforma a **XML** (SOAP)
- Llama al servicio de envíos
- Transforma la respuesta **XML** a **JSON**

## 🛠️ Tecnologías

- Java 21
- Spring Boot 4.0.1
- Maven
- Docker

## 📦 Estructura del Proyecto

```
src/main/java/com/acme/abastecimiento/
├── AbastecimientoApplication.java    # Clase principal
├── config/
│   └── AppConfig.java                # Configuración RestTemplate
├── controller/
│   └── PedidoController.java         # Endpoint REST
├── dto/
│   ├── PedidoRequest.java            # DTO entrada JSON
│   └── PedidoResponse.java           # DTO salida JSON
└── service/
    └── PedidoService.java            # Lógica de transformación
```

## 🔄 Mapeo de Campos

### Entrada (JSON → XML)

| REST (JSON)    | SOAP (XML) |
| -------------- | ---------- |
| numPedido      | pedido     |
| cantidadPedido | Cantidad   |
| codigoEAN      | EAN        |
| nombreProducto | Producto   |
| numDocumento   | Cedula     |
| direccion      | Direccion  |

### Salida (XML → JSON)

| SOAP (XML) | REST (JSON) |
| ---------- | ----------- |
| Codigo     | codigoEnvio |
| Mensaje    | estado      |

## 🚀 Ejecución Local

### Requisitos

- Java 21+
- Maven 3.8+

### Ejecutar

```bash
./mvnw spring-boot:run
```

## 🐳 Ejecución con Docker

### Construir imagen

```bash
docker build -t abastecimiento-api .
```

### Ejecutar contenedor

```bash
docker run -p 8080:8080 abastecimiento-api
```

### Con Docker Compose

```bash
docker-compose up -d
```

## 📡 Uso de la API

### Endpoint

```
POST http://localhost:8080/api/pedidos
Content-Type: application/json
```

### Request Body

```json
{
  "numPedido": "75630275",
  "cantidadPedido": 1,
  "codigoEAN": "00110000765191002104587",
  "nombreProducto": "Armario INVAL",
  "numDocumento": "1113987400",
  "direccion": "CR 72B 45 12 APT 301"
}
```

### Response

```json
{
  "codigoEnvio": "80375472",
  "estado": "Entregado exitosamente al cliente"
}
```

### Ejemplo con cURL

```bash
curl -X POST http://localhost:8080/api/pedidos \
  -H "Content-Type: application/json" \
  -d '{"numPedido":"75630275","cantidadPedido":1,"codigoEAN":"00110000765191002104587","nombreProducto":"Armario INVAL","numDocumento":"1113987400","direccion":"CR 72B 45 12 APT 301"}'
```

### Ejemplo con PowerShell

```powershell
$body = @{
    numPedido="75630275"
    cantidadPedido=1
    codigoEAN="00110000765191002104587"
    nombreProducto="Armario INVAL"
    numDocumento="1113987400"
    direccion="CR 72B 45 12 APT 301"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/pedidos" -Method POST -ContentType "application/json" -Body $body
```

## 👤 Autor

Desarrollado para ACME - Ejercicio práctico de integración REST/SOAP
