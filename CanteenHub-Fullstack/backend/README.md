# CanteenHub Backend (Spring Boot + MySQL)

A REST API backend for the CanteenHub frontend, built with Spring Boot 3, Spring Data JPA,
Spring Security (JWT), and MySQL.

## 1. Prerequisites

- Java 17+
- Maven 3.9+ (or use an IDE like IntelliJ that bundles Maven)
- MySQL 8.x running locally (or update the connection URL for a remote instance)

## 2. Database setup

Create the database (the app will also auto-create it if `createDatabaseIfNotExist=true` works
with your MySQL user's privileges, but creating it manually is more reliable):

```sql
CREATE DATABASE canteenhub CHARACTER SET utf8mb4;
```

Update credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/canteenhub?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root
```

Tables are created automatically on startup (`spring.jpa.hibernate.ddl-auto=update`), and demo
data (4 vendors + menu items + staff accounts) is seeded automatically the first time the app
runs, via `DataSeeder`.

## 3. Run it

```bash
mvn spring-boot:run
```

or build a jar and run it:

```bash
mvn clean package
java -jar target/canteenhub-backend.jar
```

The API will be available at `http://localhost:8080`.

## 4. Demo accounts (seeded automatically)

| Role              | Email                                 | Password    |
|-------------------|----------------------------------------|-------------|
| Admin             | admin@canteenhub.in                    | admin123    |
| Canteen manager   | manager.south-central@canteenhub.in    | canteen123  |
| Canteen manager   | manager.snack-shack@canteenhub.in      | canteen123  |
| Canteen manager   | manager.spice-junction@canteenhub.in   | canteen123  |
| Canteen manager   | manager.chai-point@canteenhub.in       | canteen123  |

Regular customer accounts are created via `/api/auth/signup` — there's no seeded customer.

## 5. Auth model

There are two separate login flows, matching the frontend's `AuthContext` (customers) and
`StaffAuthContext` (admin/canteen staff):

- `POST /api/auth/signup`, `POST /api/auth/login` → customer JWT (`ROLE_USER`)
- `POST /api/staff/login` (body: `{ email, password, role: "admin" | "canteen" }`) → staff JWT
  (`ROLE_ADMIN` or `ROLE_CANTEEN`)

Send the token on every authenticated request:

```
Authorization: Bearer <token>
```

## 6. API overview

### Auth
- `POST /api/auth/signup` — `{ name, email, password, collegeId? }`
- `POST /api/auth/login` — `{ email, password }`
- `GET /api/auth/me` — current user (auth required)
- `PUT /api/auth/profile` — `{ name?, phone?, collegeId? }` (auth required)
- `POST /api/auth/addresses` — `{ label, details }` (auth required)
- `DELETE /api/auth/addresses/{addressId}` (auth required)

### Staff
- `POST /api/staff/login` — `{ email, password, role }`

### Vendors & menu (public)
- `GET /api/vendors`
- `GET /api/vendors/{id}`
- `GET /api/vendors/{id}/items`
- `GET /api/items`
- `GET /api/cuisines`

### Orders
- `POST /api/orders` — place an order (auth required, customer)
- `GET /api/orders` — my orders (auth required, customer)
- `GET /api/orders/{id}` — order detail / tracking (public)
- `GET /api/orders/vendor/{vendorId}` — canteen dashboard (staff only)
- `GET /api/orders/admin/all` — admin dashboard (staff only)
- `PATCH /api/orders/{id}/status` — `{ status }` (staff only)

### Complaints
- `POST /api/complaints` — raise a complaint (public)
- `GET /api/complaints/track/{id}` — track status (public)
- `GET /api/complaints` — list all (staff only)
- `PATCH /api/complaints/{id}/status` — `{ status }` (staff only)

### Wishlist (auth required, customer)
- `GET /api/wishlist`
- `POST /api/wishlist/toggle`
- `DELETE /api/wishlist/{itemId}`

### Employees (staff only)
- `POST /api/employees`
- `GET /api/employees?vendorId=...`
- `DELETE /api/employees/{id}`

### Reviews
- `POST /api/reviews` — add a review (public in this version — tighten to `auth required`
  if you want only logged-in customers to review)
- `GET /api/reviews/vendor/{vendorId}`
- `GET /api/reviews/item/{itemId}`
- `GET /api/reviews/vendor/{vendorId}/average?itemId=...`

### Notifications (auth required, customer)
- `GET /api/notifications`
- `PATCH /api/notifications/{id}/read`

## 7. Connecting the React frontend

The frontend currently keeps everything in `localStorage` via React Context (`AuthContext`,
`CartContext`, `OrdersContext`, etc.) — it isn't wired to this API yet. To connect them:

1. Add a small `api.ts` helper in `src/lib/` that wraps `fetch`, attaches the JWT from
   `localStorage`, and points at `http://localhost:8080/api`.
2. In each Context's `login`/`signup`/`placeOrder`/etc. functions, replace the
   `localStorage`/`setTimeout` mock logic with a call to the matching endpoint above.
3. Store the JWT (e.g. `canteenhub_token`) in `localStorage` on login/signup, and clear it on
   logout.

Ask if you'd like this wiring done as a follow-up — it touches most of the files under
`src/context/`.

## 8. Notes / things to double check before production

- **No Lombok**: this project deliberately avoids Lombok (all getters/setters/builders are
  plain Java) so it compiles cleanly in Eclipse/STS without needing the separate Lombok IDE
  installer. If you were hitting red errors in STS before, that's almost always why.
- Change `app.jwt.secret` in `application.properties` before deploying.
- CORS is currently open to `http://localhost:5173` and `http://localhost:3000` (Vite/CRA dev
  servers) — update `app.cors.allowed-origins` for your deployed frontend URL.
- `spring.jpa.hibernate.ddl-auto=update` is convenient for development but not recommended for
  production; use a migration tool (Flyway/Liquibase) for real deployments.

## 9. Payments (Razorpay)

Online payments (UPI / Card at checkout) go through a real Razorpay integration
(`com.razorpay:razorpay-java`), not a mock:

1. Sign up at https://dashboard.razorpay.com and grab your **Test Mode** Key Id + Key Secret
   from Settings → API Keys.
2. Set them either directly in `application.properties`:
   ```properties
   app.payment.razorpay.key-id=rzp_test_xxxxxxxxxxxx
   app.payment.razorpay.key-secret=xxxxxxxxxxxxxxxxxxxx
   ```
   or as environment variables before starting the app (these override the properties file):
   ```bash
   export RAZORPAY_KEY_ID=rzp_test_xxxxxxxxxxxx
   export RAZORPAY_KEY_SECRET=xxxxxxxxxxxxxxxxxxxx
   ```
3. That's it — `POST /api/payments/create-order` creates a real Razorpay Order, the frontend
   opens the actual Razorpay Checkout widget, and `POST /api/payments/verify` verifies the
   `razorpay_signature` returned by Checkout using Razorpay's HMAC verification (`Utils.verifyPaymentSignature`).
   "Pay at Counter" (COD) skips this flow entirely, same as before.
4. Use Razorpay's published test cards/UPI ids while in test mode — no real money moves.
   https://razorpay.com/docs/payments/payments/test-card-upi-details/
