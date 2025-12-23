import axios from 'axios';

const api = axios.create({
    baseURL: 'http://localhost:8080/api',
});

// Add a request interceptor to inject the Tenant ID
api.interceptors.request.use((config) => {
    const hospitalId = localStorage.getItem('hospital_id');
    if (hospitalId) {
        config.headers['X-Tenant-ID'] = hospitalId;
    }
    return config;
}, (error) => {
    return Promise.reject(error);
});

export default api;
