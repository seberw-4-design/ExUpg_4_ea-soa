# TimeEdit → Canvas (Proof of Concept)

## Syfte
Denna prototyp demonstrerar hur schemahändelser kan hämtas från TimeEdit
server-side i Java och exponeras via ett REST-API som grund för vidare
integration med Canvas.

## Teknik
- Java 21
- Spring Boot
- Maven
- REST API

## Funktionalitet
- Hämtar schema i JSON-format från TimeEdit
- Exponerar rådata via REST-endpoint
- Körs server-side

## Endpoints
- `GET /health`  
  Används för att verifiera att applikationen kör

- `GET /api/timeedit/raw`  
  Hämtar och returnerar JSON-data från TimeEdit

## Konfiguration
TimeEdit-URL konfigureras i `application.properties`:

```properties
timeedit.jsonUrl=https://cloud.timeedit.net/ltu/web/schedule1/XXXX.json


