# 🚀 Gearify Backend

**Gearify** is a **multi-tenant equipment & maintenance management backend** built with **Spring Boot**.  
It supports **JWT authentication**, **Role + Permission based RBAC**, and **strict company-level data isolation**.

---

## 📌 Features

| Feature | Description |
|---------|-------------|
| Authentication | JWT-based stateless auth |
| Authorization | Role + Permission (RBAC) |
| Multi-Tenancy | Company-level isolation |
| Equipment Management | Track & assign assets |
| Team Management | Users can belong to multiple teams |
| Maintenance Requests | Full lifecycle tracking |

---

## 🧠 Core Concepts

### 🔐 Authentication

- Stateless JWT authentication
- Token passed in request headers

```
Authorization: Bearer <JWT_TOKEN>
```

---

### 👥 Roles

| Role | Access Level |
|------|--------------|
| SUPER_ADMIN | Global access (all companies) |
| COMPANY_ADMIN | Company-wide access |
| EMPLOYEE | Limited company access |

---

### 🔑 Permissions

| Module | Permissions |
|--------|-------------|
| Equipment | EQUIPMENT_READ, EQUIPMENT_CREATE, EQUIPMENT_UPDATE |
| Team | TEAM_READ, TEAM_CREATE, TEAM_UPDATE |
| Maintenance | REQUEST_READ, REQUEST_CREATE, REQUEST_UPDATE |

---

### 🏢 Multi-Tenancy Rules

| User Type | Data Access |
|-----------|-------------|
| SUPER_ADMIN | All companies |
| COMPANY_ADMIN | Own company only |
| EMPLOYEE | Own company only |
| Cross-company access | ❌ Blocked |

Tenant isolation is enforced **inside services**, not controllers.

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Java 17+ |
| Framework | Spring Boot |
| Security | Spring Security + JWT |
| ORM | Spring Data JPA |
| Database | PostgreSQL |
| Build Tool | Maven |

---

## 🔐 Authentication APIs

### 🔹 Login

```
POST /auth/login
```

**Request**

```json
{
  "email": "admin@company.com",
  "password": "password123"
}
```

**Response**

```json
{
  "token": "jwt-token"
}
```

---

## 🏢 Company APIs

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /companies | SUPER_ADMIN |
| GET | /companies/{id} | SUPER_ADMIN, COMPANY_ADMIN |
| POST | /companies | SUPER_ADMIN |

---

## 👤 User APIs

| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /users | SUPER_ADMIN |
| GET | /users/{companyId} | SUPER_ADMIN, COMPANY_ADMIN |
| GET | /users/user/{id} | SUPER_ADMIN |
| POST | /users | SUPER_ADMIN |

---

## 🛠 Equipment APIs

| Method | Endpoint | Permission |
|--------|----------|------------|
| POST | /equipments | EQUIPMENT_CREATE |
| GET | /equipments | EQUIPMENT_READ |
| GET | /equipments/{id} | EQUIPMENT_READ |

### Create Equipment

```json
{
  "name": "Generator A",
  "serialNumber": "GEN-001",
  "location": "Plant Room",
  "purchaseDate": "2024-01-10",
  "installationDate": "2024-01-15",
  "warrantyEndDate": "2027-01-10",
  "companyId": 1,
  "defaultTeamId": null
}
```

---

## 👥 Team APIs

| Method | Endpoint | Permission |
|--------|----------|------------|
| POST | /teams | TEAM_CREATE |
| GET | /teams | TEAM_READ |
| POST | /teams/{teamId}/users/{userId} | TEAM_UPDATE |

---

## 🧾 Maintenance Request APIs

| Method | Endpoint | Permission |
|--------|----------|------------|
| POST | /requests | REQUEST_CREATE |
| GET | /requests | REQUEST_READ |
| PATCH | /requests/{id}/status | REQUEST_UPDATE |

### Create Request

```json
{
  "title": "Generator overheating",
  "description": "Temperature too high",
  "priority": "HIGH",
  "equipmentId": 1
}
```

---

## 🔐 Security Notes

| Rule | Description |
|------|-------------|
| JWT refresh | Required after RBAC changes |
| Authorization | Enforced via @PreAuthorize |
| Tenant checks | Enforced inside services |

---

## 🧪 Development Tips

- Use Postman / Insomnia
- Seed roles & permissions before testing
- Restart app after RBAC changes

---

## 🚀 Future Enhancements

- Pagination & sorting
- Audit logging
- Notifications
- SLA tracking
- File uploads