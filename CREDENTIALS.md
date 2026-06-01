# Jeevan-Rakshak — Login & Database Credentials

## Web app login (Dashboard — http://localhost:5173)

| Role | Email | Password |
|------|-------|----------|
| **Administrator** | `admin@nagpur.gov.in` | `Admin@123` |
| **ASHA Worker** | `asha@nagpur.gov.in` | `Asha@123` |
| **Citizen** | `citizen@example.com` | `User@123` |

You can also **register** new accounts from the Login page.

---

## Database

**Default:** H2 (no MySQL setup needed). Backend starts with:

```bash
cd backend
mvn spring-boot:run
```

### MySQL (optional)

| Setting | Value |
|---------|-------|
| Host | `localhost` |
| Port | `3306` |
| Database | `jeevanrakshak` |
| Username | `jeevan` |
| Password | `Jeevan@123` |

Start with MySQL after running setup script:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

### First-time MySQL setup

**Option A — Run setup script (recommended)**

Double-click `backend/scripts/setup-mysql.bat` or run:

```bash
mysql -u root -p < backend/scripts/setup-mysql.sql
```

**Option B — Use root for first run only**

If you haven't created the `jeevan` user yet, start the backend with your MySQL root credentials:

```powershell
$env:MYSQL_USER="root"
$env:MYSQL_PASSWORD="YOUR_MYSQL_ROOT_PASSWORD"
cd backend
mvn spring-boot:run
```

The JDBC URL will auto-create the `jeevanrakshak` database. Then run the setup script to create the `jeevan` user for normal use.

Tables and demo users are created automatically on first startup.

---

## GIS app (http://localhost:3000)

No login required. **Firebase is not needed** — map data is stored in the browser (localStorage).

---

## Service URLs

| Service | URL |
|---------|-----|
| Dashboard (React) | http://localhost:5173 |
| Java API | http://localhost:8080/api |
| GIS Map | http://localhost:3000 |
