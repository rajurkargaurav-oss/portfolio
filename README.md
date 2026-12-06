# gaurav-portfolio

Full-stack portfolio starter:
- Angular standalone frontend
- Spring Boot REST API (Java 17)
- PostgreSQL via Spring Data JPA
- JWT authentication with USER/ADMIN roles
- Public portfolio projects and contact form
- Admin project CRUD and upload endpoint
- Search/filter projects
- Basic admin analytics endpoint
- Payment integration intentionally scaffolded as a provider-neutral placeholder

## Local prerequisites
- Node.js 20+
- Java 17+
- Maven 3.9+
- PostgreSQL 15+

## 1. Database
Create a PostgreSQL database:
```sql
CREATE DATABASE gaurav_portfolio;
```
Set environment variables (or edit `backend/src/main/resources/application.yml`):
```bash
export DB_URL=jdbc:postgresql://localhost:5432/gaurav_portfolio
export DB_USERNAME=postgres
export DB_PASSWORD=your_password
export JWT_SECRET=replace-with-a-long-random-secret-at-least-32-characters
export ADMIN_EMAIL=admin@example.com
export ADMIN_PASSWORD=ChangeMe123!
```

## 2. Run backend
```bash
cd backend
mvn spring-boot:run
```
API: http://localhost:8080/api
Health: http://localhost:8080/actuator/health

On first run, an admin account is created from ADMIN_EMAIL / ADMIN_PASSWORD.
Change the default credentials immediately.

## 3. Run frontend
```bash
cd frontend
npm install
npm start
```
Open http://localhost:4200

## Main API routes
- `POST /api/auth/register` `{ "name":"Gaurav", "email":"...", "password":"..." }`
- `POST /api/auth/login` `{ "email":"...", "password":"..." }`
- `GET /api/projects?search=&category=`
- `GET /api/projects/{id}`
- `POST /api/contact`
- `POST /api/admin/projects` (ADMIN, multipart form: title, description, category, image)
- `PUT /api/admin/projects/{id}` (ADMIN)
- `DELETE /api/admin/projects/{id}` (ADMIN)
- `POST /api/admin/uploads` (ADMIN, multipart file)
- `GET /api/admin/analytics` (ADMIN)

## Deployment (free tiers change)
Suggested split deployment:
1. Push this folder to a GitHub repository.
2. Deploy `backend/` as a Docker web service on Render (free instance if currently offered).
3. Create a managed PostgreSQL database on Neon (free plan if available). Set `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `ADMIN_EMAIL`, `ADMIN_PASSWORD` in backend environment.
4. Deploy `frontend/` on Vercel. Set `API_URL` in `frontend/src/environments/environment.prod.ts` to the deployed backend URL plus `/api`, then redeploy.
5. Set backend `CORS_ALLOWED_ORIGINS` to the deployed Vercel URL.
6. Test register/login, project listing, admin upload and contact submission.

Free tiers may sleep, have quotas, or change. A local filesystem on free hosting may be ephemeral; use object storage (e.g. Cloudinary) for production uploads. Never commit secrets.

## Payment integration
The starter deliberately does not collect card details or simulate successful payments. Before enabling payments, choose a provider (e.g. Razorpay for India or Stripe where supported), create test-mode credentials, and implement server-side order creation + signature verification. Never trust a payment-success flag sent by the browser.
