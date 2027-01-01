# Graph Report - autism-backend  (2026-12-29)

## Corpus Check
- Corpus is ~44,348 words - fits in a single context window. You may not need a graph.

## Summary
- 349 nodes · 897 edges · 13 communities (7 shown, 6 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 45 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Controladores REST y Auth
- Pruebas Versionadas MongoDB
- Entidades JPA Usuarios y Pacientes
- Configuración Application.yml
- Filtro y Servicio JWT Cookies
- Manejo Global de Errores API
- CRUD Pacientes Borrado Lógico
- DTOs y Validación Bean Validation
- Seguridad Spring Security y CORS
- Seeders Iniciales Admin y Pruebas
- Arranque Spring Boot Dual DB
- Pruebas de Contexto Spring
- Metadatos Maven Proyecto

## God Nodes (most connected - your core abstractions)
1. `PruebaDocument` - 35 edges
2. `UserEntity` - 26 edges
3. `AuthenticatedUser` - 22 edges
4. `UserService` - 20 edges
5. `PatientEntity` - 19 edges
6. `UserResponse` - 17 edges
7. `UserStatus` - 17 edges
8. `UserRole` - 16 edges
9. `PatientService` - 14 edges
10. `PruebaService` - 14 edges

## Surprising Connections (you probably didn't know these)
- `PatientService` --references--> `PatientRepository`  [EXTRACTED]
  src/main/java/com/example/demo/patients/service/PatientService.java → src/main/java/com/example/demo/patients/repository/PatientRepository.java
- `PatientService` --references--> `UserRepository`  [EXTRACTED]
  src/main/java/com/example/demo/patients/service/PatientService.java → src/main/java/com/example/demo/users/repository/UserRepository.java
- `PruebaController` --references--> `PruebaService`  [EXTRACTED]
  src/main/java/com/example/demo/pruebas/controller/PruebaController.java → src/main/java/com/example/demo/pruebas/service/PruebaService.java
- `PruebaSummaryResponse` --references--> `AgeRange`  [EXTRACTED]
  src/main/java/com/example/demo/pruebas/dto/PruebaSummaryResponse.java → src/main/java/com/example/demo/pruebas/document/PruebaDocument.java
- `PruebaSeeder` --references--> `PruebaRepository`  [EXTRACTED]
  src/main/java/com/example/demo/pruebas/service/PruebaSeeder.java → src/main/java/com/example/demo/pruebas/repository/PruebaRepository.java

## Import Cycles
- None detected.

## Communities (13 total, 6 thin omitted)

### Community 0 - "Controladores REST y Auth"
Cohesion: 0.10
Nodes (11): PruebaController, PruebaSummaryResponse, AdminUserController, AuthController, AuthUserResponse, LoginRequest, LoginResponse, UpdateUserStatusRequest (+3 more)

### Community 1 - "Pruebas Versionadas MongoDB"
Cohesion: 0.13
Nodes (11): PruebaDocument, AgeRange, CondicionNodo, Interpretacion, ItemPrueba, OpcionRespuesta, ReglaCondicion, Subescala (+3 more)

### Community 2 - "Entidades JPA Usuarios y Pacientes"
Cohesion: 0.11
Nodes (4): PatientEntity, PatientRepository, UserEntity, UserRepository

### Community 3 - "Configuración Application.yml"
Cohesion: 0.05
Nodes (39): email, last-name, name, password, app, cors, jwt, seed (+31 more)

### Community 4 - "Filtro y Servicio JWT Cookies"
Cohesion: 0.08
Nodes (3): CustomUserDetailsService, JwtAuthenticationFilter, JwtService

### Community 6 - "CRUD Pacientes Borrado Lógico"
Cohesion: 0.18
Nodes (5): PatientController, PatientRequest, PatientResponse, PatientService, AuthenticatedUser

### Community 7 - "DTOs y Validación Bean Validation"
Cohesion: 0.13
Nodes (8): CreateUserRequest, UpdateUserRequest, UserRole, ADMIN, PROFESIONAL, UserStatus, DISABLED, ENABLED

## Knowledge Gaps
- **5 isolated node(s):** `luisbravo.package:autism-backend`, `ADMIN`, `PROFESIONAL`, `ENABLED`, `DISABLED`
  These have ≤1 connection - possible missing edges. (Counts symbols only; 73 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **6 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `UserEntity` connect `Entidades JPA Usuarios y Pacientes` to `Controladores REST y Auth`, `Pruebas Versionadas MongoDB`, `Filtro y Servicio JWT Cookies`, `CRUD Pacientes Borrado Lógico`, `DTOs y Validación Bean Validation`, `Seeders Iniciales Admin y Pruebas`?**
  _High betweenness centrality (0.062) - this node is a cross-community bridge._
- **What connects `luisbravo.package:autism-backend`, `ADMIN`, `PROFESIONAL` to the rest of the system?**
  _5 weakly-connected nodes found - possible missing edges._
- **Should `Controladores REST y Auth` be split into smaller, more focused modules?**
  _Cohesion score 0.09545454545454546 - nodes in this community are weakly interconnected._
- **Why does `PruebaDocument` connect `Pruebas Versionadas MongoDB` to `Controladores REST y Auth`, `Seeders Iniciales Admin y Pruebas`, `Entidades JPA Usuarios y Pacientes`, `CRUD Pacientes Borrado Lógico`?**
  _High betweenness centrality (0.062) - this node is a cross-community bridge._
- **Should `Pruebas Versionadas MongoDB` be split into smaller, more focused modules?**
  _Cohesion score 0.13414634146341464 - nodes in this community are weakly interconnected._
- **Why does `AuthenticatedUser` connect `CRUD Pacientes Borrado Lógico` to `Controladores REST y Auth`, `Pruebas Versionadas MongoDB`, `Entidades JPA Usuarios y Pacientes`, `Filtro y Servicio JWT Cookies`, `DTOs y Validación Bean Validation`?**
  _High betweenness centrality (0.056) - this node is a cross-community bridge._
- **Should `Entidades JPA Usuarios y Pacientes` be split into smaller, more focused modules?**
  _Cohesion score 0.1076923076923077 - nodes in this community are weakly interconnected._