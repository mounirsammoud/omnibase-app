# Omnibase - System Functionalities (PlantUML)

This document contains PlantUML diagrams mapping out the key functionalities of the Omnibase application. You can copy these blocks into any PlantUML viewer (like the PlantUML VSCode extension or PlantText.com) to render them.

## 1. Global Use Case Diagram

This diagram provides a high-level overview of the actors (RH, Consultant, Admin) and what they can do within the application.

```plantuml
@startuml
left to right direction
skinparam packageStyle rectangle

actor "Consultant" as consultant
actor "Admin / RH" as admin

rectangle "Omnibase Application" {
  
  package "User Management" {
    usecase "Login / Authenticate" as UC_Login
    usecase "Manage Employees" as UC_ManageUsers
    usecase "View Profile" as UC_ViewProfile
  }

  package "Formations & Certifications" {
    usecase "View Formations" as UC_ViewFormations
    usecase "Manage Formations" as UC_ManageFormations
    usecase "View Certifications" as UC_ViewCertifications
    usecase "Generate Certification\nfrom Formation" as UC_GenCert
    usecase "Manage Certifications" as UC_ManageCertifications
  }

  package "Clients & Events" {
    usecase "Manage Clients & Contacts" as UC_ManageClients
    usecase "View & Join Events" as UC_Events
    usecase "Manage Events" as UC_ManageEvents
  }

  package "KPIs" {
    usecase "View Dashboards" as UC_ViewDashboards
  }
}

consultant --> UC_Login
consultant --> UC_ViewProfile
consultant --> UC_ViewFormations
consultant --> UC_ViewCertifications
consultant --> UC_Events

admin --> UC_Login
admin --> UC_ManageUsers
admin --> UC_ManageFormations
admin --> UC_ManageCertifications
admin --> UC_GenCert
admin --> UC_ManageClients
admin --> UC_ManageEvents
admin --> UC_ViewDashboards

@enduml
```

---

## 2. Global Domain Model (Class Diagram)

This represents the core database entities and their relationships.

```plantuml
@startuml
skinparam classAttributeIconSize 0

class User {
  - Long id
  - String fullName
  - String email
  - String password
  - FonctionEnum function
}

class Direction {
  - Long id
  - String name
}

class Client {
  - Long id
  - String name
}

class Event {
  - Long id
  - String title
  - LocalDate date
}

class Formation {
  - Long id
  - String titre
  - String organisme
  - LocalDate dateDebut
  - LocalDate dateFin
  - TypeFormation typeFormation
  - StatutFormation statut
}

class Certification {
  - Long id
  - String nom
  - String organisme
  - LocalDate dateObtention
  - LocalDate dateExpiration
  - StatutCertification statut
}

User "*" -- "1" Direction : belongs to >
Client "1" *-- "*" User : has contacts/team >
User "*" -- "*" Event : participates >
Formation "*" -- "*" User : participants >
Certification "*" -- "1" User : obtained by >
Certification "0..1" -- "1" Formation : linked to >

@enduml
```

---

## 3. Sequence Diagram: Authentication Flow

Details the login process involving the Angular Frontend, Spring Boot Security, and JWT Token generation.

```plantuml
@startuml
actor User
participant "Angular UI\n(UserService)" as Frontend
participant "AuthController" as Controller
participant "UserService" as BackendService
participant "AuthenticationManager" as AuthManager
database "PostgreSQL" as Database
participant "JwtTokenProvider" as JwtService

User -> Frontend: Enter credentials & Login
Frontend -> Controller: POST /users/login {email, password}
Controller -> BackendService: authenticate(userDto)
BackendService -> AuthManager: authenticate(UsernamePasswordAuthenticationToken)
AuthManager -> Database: loadUserByUsername(email)
Database --> AuthManager: User Details (hashed password)
AuthManager -> AuthManager: Verify bcrypt password
AuthManager --> BackendService: Authentication Success
BackendService -> JwtService: generateToken(Authentication)
JwtService --> BackendService: JWT String
BackendService --> Controller: UserDto (with JWT token)
Controller --> Frontend: 200 OK (UserDto)
Frontend -> Frontend: jwtDecode(token), Save to SessionStorage
Frontend --> User: Redirect to Dashboard
@enduml
```

---

## 4. Sequence Diagram: Formation to Certification Workflow

Details the specific business process of transforming a completed formation into a certification.

```plantuml
@startuml
actor "Admin / RH" as Admin
participant "Angular UI\n(FormationDetailView)" as UI
participant "CertificationController" as Controller
participant "CertificationService" as Service
database "PostgreSQL" as DB

Admin -> UI: View Formation (Status = TERMINEE)
Admin -> UI: Click "Générer une certification"
UI -> UI: Open CertificationCreate Modal\n(pre-filled with Formation data)
Admin -> UI: Confirm / Fill Details & Submit
UI -> Controller: POST /api/certifications/from-formation
Controller -> Service: createFromFormation(dto)
Service -> DB: Check if Formation exists
Service -> DB: Check if User/Consultant exists
Service -> Service: Instantiate Certification Entity
Service -> Service: Calculate Status (VALIDE, EXPIREE, etc.)
Service -> DB: save(certification)
DB --> Service: Saved Entity
Service --> Controller: CertificationDto
Controller --> UI: 200 OK (CertificationDto)
UI -> UI: Close Modal & Show Success Toast
UI --> Admin: Certification Generated
@enduml
```

---

## 5. State Diagram: Formation Lifecycle

Shows the automatic calculation of statuses based on dates.

```plantuml
@startuml

[*] --> PLANIFIEE : Created (Current Date < Date Début)
PLANIFIEE --> EN_COURS : Date Reaches Date Début
EN_COURS --> TERMINEE : Date Reaches Date Fin
TERMINEE --> [*]

state "Manual Override" as Manual {
  [*] --> ANNULEE : User cancels training
}
PLANIFIEE --> ANNULEE
EN_COURS --> ANNULEE

@enduml
```

---

## 6. State Diagram: Certification Lifecycle

Shows the automatic calculation of statuses based on obtained and expiration dates.

```plantuml
@startuml

[*] --> EN_ATTENTE : Created (Current Date < Date Obtention)
EN_ATTENTE --> VALIDE : Date Reaches Date Obtention
VALIDE --> EXPIREE : Date Reaches Date Expiration
EXPIREE --> [*]

state "Manual Override" as Manual {
  [*] --> ANNULEE : Admin invalidates certification
}
EN_ATTENTE --> ANNULEE
VALIDE --> ANNULEE

@enduml
```
