# Create a New Firebase Project for Jeevan-Rakshak

Follow these steps once. You need a **Google account** (Gmail).

---

## Step 1: Create Firebase project

1. Open **https://console.firebase.google.com/**
2. Click **Create a project** (or **Add project**)
3. Project name: `jeevan-rakshak` (or any name)
4. Disable Google Analytics if you want (optional) → **Create project**

---

## Step 2: Register web apps

### A) Dashboard (main app)

1. On project home, click **Web** icon `</>`
2. App nickname: `jeevan-dashboard`
3. Check **Firebase Hosting** only if you deploy later
4. Click **Register app**
5. Copy the `firebaseConfig` object

Create `Dashboard/.env`:

```env
VITE_FIREBASE_API_KEY=...
VITE_FIREBASE_AUTH_DOMAIN=...
VITE_FIREBASE_PROJECT_ID=...
VITE_FIREBASE_STORAGE_BUCKET=...
VITE_FIREBASE_MESSAGING_SENDER_ID=...
VITE_FIREBASE_APP_ID=...
VITE_FIREBASE_MEASUREMENT_ID=...
VITE_FIREBASE_DATABASE_URL=https://YOUR-PROJECT-default-rtdb.firebaseio.com/
```

### B) GIS app (`gisTracking-main`)

1. **Add another web app** in the same project (or use a second Firebase project)
2. Nickname: `jeevan-gis`
3. Copy config into `gisTracking-main/.env` (use `REACT_APP_` prefix):

```env
REACT_APP_FIREBASE_API_KEY=...
REACT_APP_FIREBASE_AUTH_DOMAIN=...
REACT_APP_FIREBASE_PROJECT_ID=...
REACT_APP_FIREBASE_STORAGE_BUCKET=...
REACT_APP_FIREBASE_MESSAGING_SENDER_ID=...
REACT_APP_FIREBASE_APP_ID=...
REACT_APP_FIREBASE_MEASUREMENT_ID=...
```

---

## Step 3: Enable Firebase products

### Realtime Database (Dashboard – optional legacy features)

1. **Build** → **Realtime Database** → **Create Database**
2. Region: choose nearest (e.g. `asia-southeast1`)
3. Start in **test mode** for development
4. Rules (test mode example):

```json
{
  "rules": {
    ".read": true,
    ".write": true
  }
}
```

Copy the database URL into `VITE_FIREBASE_DATABASE_URL`.

### Firestore (GIS map data)

1. **Build** → **Firestore Database** → **Create database**
2. Start in **test mode**
3. Rules for development:

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if true;
    }
  }
}
```

Collections used by GIS app (created automatically when you upload from the map):

| Collection | Purpose |
|------------|---------|
| `waternetwork` | Map nodes / water network points |
| `pipelines` | Polylines / pipelines |

### Storage (images / files)

1. **Build** → **Storage** → **Get started**
2. Test mode for development

### Authentication (if using Firebase login later)

1. **Build** → **Authentication** → **Get started**
2. Enable **Email/Password**

> **Note:** The main Dashboard login uses the **Java backend + JWT**. Firebase Auth is optional for Editor/ColorPicker/legacy features.

---

## Step 4: Update Dashboard `firebaseConfig.js`

Either use `.env` (recommended) — already wired if you set `VITE_FIREBASE_*` — or paste config directly in `Dashboard/src/firebaseConfig.js`.

Restart after changing `.env`:

```bash
cd Dashboard
npm run dev
```

---

## Step 5: Restart GIS app

```bash
cd gisTracking-main
# copy .env.example to .env and fill values
npm start
```

Open **http://localhost:3000** — map uploads go to Firestore.

---

## Security (before production)

- Lock down Realtime Database, Firestore, and Storage rules
- Do not commit `.env` files to Git
- Use environment variables in hosting (Vercel, etc.)

---

## Quick checklist

- [ ] Firebase project created
- [ ] Web app registered (Dashboard + GIS)
- [ ] Firestore enabled
- [ ] Realtime Database enabled (optional)
- [ ] Storage enabled (optional)
- [ ] `Dashboard/.env` filled
- [ ] `gisTracking-main/.env` filled
- [ ] Apps restarted
