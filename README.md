# Spring Boot Basics — Phone REST API

A small Spring Boot project for practicing REST controllers: path
variables, request bodies, and stream-based filtering over a list of
`phone` objects.

## Tech stack
- Java, Spring Boot (Spring Web)
- Maven (via the included Maven Wrapper — no local Maven install needed)

## Project structure
```
.
├── .mvn/wrapper/     # Maven wrapper files
├── src/              # application source
├── mvnw / mvnw.cmd   # Maven wrapper scripts (Unix / Windows)
├── pom.xml           # project dependencies & build config
```

## Run it
```bash
./mvnw spring-boot:run        # macOS/Linux
mvnw.cmd spring-boot:run      # Windows
```
The app starts on `http://localhost:8080` by default.

## Model

`phone`

| Field | Type |
|---|---|
| `id` | int |
| `brand` | String |
| `isWarranty` | boolean |
| `price` | double |
| `color` | String |
| `year` | int |
| `num` | long |

## Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/get` | Returns `"Hello World"` |
| GET | `/get1/{a}` | Returns `"{a} Mathi"` |
| GET | `/get2/{b}` | Returns `"{b} get2"` |
| GET | `/get2/{a}/{b}` | Returns all even numbers between `a` and `b` (inclusive) |
| GET | `/getphone/{s}` | Takes a list of `phone` in the request body, returns those matching brand `s` (case-insensitive) |
| GET | `/getwarranty` | Takes a list of `phone` in the request body, returns those with `isWarranty = true` |
| POST | `/getDistinct` | Takes a list of `phone` in the request body, returns distinct brand names (lowercased) |

### Example — `/get2/{a}/{b}`
```
GET /get2/1/10
→ [2, 4, 6, 8, 10]
```

### Example — `/getDistinct`
```
POST /getDistinct
Body: [
  { "brand": "Samsung" },
  { "brand": "samsung" },
  { "brand": "Apple" }
]
→ ["samsung", "apple"]
```

> Note: `/getphone/{s}` and `/getwarranty` are declared as `@GetMapping`
> but read a `@RequestBody`. Standard `GET` requests aren't expected to
> carry a body, so these need a client that allows sending a body on GET
> (e.g. Postman) rather than a browser address bar.

## Testing
Use Postman or `curl` to hit the endpoints above; there's no database, so
`phone` data is passed in directly via the request body each time.
