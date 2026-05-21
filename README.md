# Financial System

金融商品喜好紀錄系統

---

## Tech Stack

### Frontend
- Vue 3
- Element Plus
- Axios
- Pinia

### Backend
- Spring Boot
- Spring Data JPA
- Maven

### Database
- MySQL
- Stored Procedure

---

## Features

### Product
- 查詢產品
- 新增產品
- 編輯產品
- 刪除產品

### LikeList
- 查詢喜好清單
- 新增喜好商品
- 編輯喜好商品
- 刪除喜好商品

---

## RESTful API

### Product API
- GET /api/products
- POST /api/products
- PUT /api/products/{id}
- DELETE /api/products/{id}

### LikeList API
- GET /api/likes
- POST /api/likes
- PUT /api/likes/{id}
- DELETE /api/likes/{id}

---

## Database Scripts

請依序執行：

1. DB/ddl.sql
2. DB/procedure.sql
3. DB/dml.sql

---

## Transaction

更新產品時，會同步更新 LikeList 的總金額與手續費。

---

## Security

- 使用 JPA 防止 SQL Injection
- Vue Template 預設防止 XSS
