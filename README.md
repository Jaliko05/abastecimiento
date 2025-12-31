# API de Abastecimiento - ACME

## ¿Qué hace?

API REST que recibe pedidos en JSON y los transforma a XML SOAP para enviarlos a un sistema externo.

## Estructura

```
src/
├── controller/    # Endpoint REST
├── service/       # Lógica de negocio
├── mapper/        # Transformación JSON ↔ XML
├── client/        # Cliente HTTP SOAP
└── dto/           # Objetos de datos
```

## Cómo ejecutar

```bash
docker-compose up --build
```

La API estará en `http://localhost:8080`

## ⚠️ Nota sobre el servicio externo

Actualmente el servicio SOAP externo configurado **no está disponible (404)**. Para propósitos de demostración, cuando el servicio retorna 404, la API automáticamente usa una **respuesta simulada** que demuestra el flujo completo:

- ✅ Recibe JSON
- ✅ Transforma a XML SOAP
- ✅ Intenta llamar al servicio externo
- ⚠️ Si el servicio no está disponible (404), retorna respuesta simulada
- ✅ Parsea la respuesta XML
- ✅ Retorna JSON

Esto permite probar la API sin necesidad del servicio SOAP real.

## Ejemplo de uso

**Endpoint:** `POST /api/pedidos`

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

**Prueba con curl:**

```bash
curl -X POST http://localhost:8080/api/pedidos \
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

**Prueba con PowerShell:**

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/pedidos" `
  -Method POST `
  -ContentType "application/json" `
  -Body '{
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
