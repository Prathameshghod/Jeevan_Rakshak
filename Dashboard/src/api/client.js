import axios from 'axios';

const API_BASE = import.meta.env.VITE_API_URL || '/api';
const API_ORIGIN = import.meta.env.VITE_API_ORIGIN
  || (typeof window !== 'undefined' ? window.location.origin : 'http://localhost:8080');

const api = axios.create({
  baseURL: API_BASE,
  headers: { 'Content-Type': 'application/json' },
});

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('authToken');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401 && !error.config?.url?.includes('/auth/login')) {
      localStorage.removeItem('authToken');
      localStorage.removeItem('userId');
      localStorage.removeItem('userEmail');
      localStorage.removeItem('userRole');
      localStorage.removeItem('userName');
      localStorage.removeItem('userZone');
      if (window.location.pathname !== '/login') {
        window.location.href = '/login';
      }
    }
    return Promise.reject(error);
  }
);

export const resolveUploadUrl = (path) => {
  if (!path) return '';
  if (path.startsWith('http')) return path;
  return `${API_ORIGIN}${path}`;
};

export const authApi = {
  login: (email, password) => api.post('/auth/login', { email, password }),
  register: (data) => api.post('/auth/register', data),
  me: () => api.get('/auth/me'),
};

export const complaintsApi = {
  list: () => api.get('/complaints'),
  create: (data) => api.post('/complaints', data),
  update: (id, data) => api.put(`/complaints/${id}`, data),
  updateStatus: (id, data) => api.patch(`/complaints/${id}/status`, data),
  delete: (id) => api.delete(`/complaints/${id}`),
  uploadImage: (file) => {
    const formData = new FormData();
    formData.append('file', file);
    return api.post('/complaints/upload', formData, {
      headers: { 'Content-Type': 'multipart/form-data' },
    });
  },
};

export const healthReportsApi = {
  list: () => api.get('/health-reports'),
  mine: () => api.get('/health-reports/mine'),
  create: (data) => api.post('/health-reports', data),
};

export const dashboardApi = {
  stats: () => api.get('/dashboard/stats'),
};

export const saveAuthSession = (authResponse) => {
  const { token, userId, email, name, role, zone } = authResponse.data;
  localStorage.setItem('authToken', token);
  localStorage.setItem('userId', String(userId));
  localStorage.setItem('userEmail', email);
  localStorage.setItem('userName', name);
  localStorage.setItem('userRole', role);
  localStorage.setItem('userZone', zone || '');
};

export const clearAuthSession = () => {
  localStorage.removeItem('authToken');
  localStorage.removeItem('userId');
  localStorage.removeItem('userEmail');
  localStorage.removeItem('userRole');
  localStorage.removeItem('userName');
  localStorage.removeItem('userZone');
};

export default api;
