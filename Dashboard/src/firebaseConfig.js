import { initializeApp } from 'firebase/app';
import { getAnalytics } from 'firebase/analytics';
import { getAuth, GoogleAuthProvider } from 'firebase/auth';
import { getDatabase } from 'firebase/database';
import { getStorage } from 'firebase/storage';

// From Firebase Console → Project settings → Your apps (or Dashboard/.env)
const firebaseConfig = {
  apiKey: import.meta.env.VITE_FIREBASE_API_KEY || 'AIzaSyA6SkgtZWE39ieQH1swYUnSXEdbFPrTf-c',
  authDomain: import.meta.env.VITE_FIREBASE_AUTH_DOMAIN || 'jalrakshak-dc076.firebaseapp.com',
  projectId: import.meta.env.VITE_FIREBASE_PROJECT_ID || 'jalrakshak-dc076',
  storageBucket: import.meta.env.VITE_FIREBASE_STORAGE_BUCKET || 'jalrakshak-dc076.appspot.com',
  messagingSenderId: import.meta.env.VITE_FIREBASE_MESSAGING_SENDER_ID || '454653778310',
  appId: import.meta.env.VITE_FIREBASE_APP_ID || '1:454653778310:web:2ec33bc7c096d723527407',
  measurementId: import.meta.env.VITE_FIREBASE_MEASUREMENT_ID || 'G-H6YVL455YC',
  databaseURL: import.meta.env.VITE_FIREBASE_DATABASE_URL || 'https://jalrakshak-dc076-default-rtdb.firebaseio.com/',
};

const app = initializeApp(firebaseConfig);
const analytics = typeof window !== 'undefined' ? getAnalytics(app) : null;
const auth = getAuth(app);
const database = getDatabase(app);
const storage = getStorage(app);
const googleProvider = new GoogleAuthProvider();

export { firebaseConfig, app, analytics, auth, database, storage, googleProvider };
export default firebaseConfig;
