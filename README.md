# Seti Api

La aplicacion consulta un mock creado en esta [web](https://app.beeceptor.com/)

## Installation

1. Clona el proyecto
```bash
git clone https://github.com/alejandropulido7/prueba-tecnica-seti
```

2. En la raiz del proyecto ejecuta la construcción de la app
```bash
docker build -t seti-app .
```
3. En la raiz del proyecto ejecuta la creacion del contenedor
```bash
docker run -p 8080:8080 seti-app
```
El endpoint de la documentación no está disponible, asi que usé un mock de esta web [https://app.beeceptor.com/](https://app.beeceptor.com/). En caso de querer cambiar la url del API, debe ser tipo GET y ejecutar el contenedor asi:
```bash
docker run -e API_URL="https://mi-api.com" -p 8080:8080 seti-app    
```


## Usage

Ejecutar este curl en Postman o Insomnia
```python
curl --location 'http://localhost:8080/' \
--header 'Content-Type: application/json' \
--data '{
	"enviarPedido": {
		"numPedido": "75630275",
		"cantidadPedido": "1",
		"codigoEAN": "00110000765191002104587",
		"nombreProducto": "Armario INVAL",
		"numDocumento": "1113987400",
		"direccion": "CR 72B 45 12 APT 301"
	}
}
'
```
- Verificar que en los logs se muestra el JSON convertido a XML
- Si el servicio retorna error:
```
No es posible convertir a XML: Unexpected character '=' (code 61); expected a semi-colon after the reference for entity 'hl'....
```
Es porque la API no retorna el objeto XML correcto

## Author
[Alejandro Pulido](https://github.com/alejandropulido7)
