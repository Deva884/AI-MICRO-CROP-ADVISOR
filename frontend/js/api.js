const API_BASE_URL = 'http://localhost:8081/api';

const api = {
    async register(userData) {
        const response = await fetch(`${API_BASE_URL}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(userData)
        });
        return response.json();
    },

    async login(credentials) {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(credentials)
        });

        if (response.ok) {
            const data = await response.json();
            // Basic student-level session management
            localStorage.setItem('user', JSON.stringify(data));
            return data;
        } else {
            throw new Error('Invalid credentials');
        }
    },

    async makePrediction(data) {
        const user = JSON.parse(localStorage.getItem('user'));
        if (!user) throw new Error('Not authenticated');

        const payload = { ...data, userId: user.userId };

        const response = await fetch(`${API_BASE_URL}/predictions/predict`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            return response.json();
        } else {
            const text = await response.text();
            throw new Error(text);
        }
    },

    async getHistory() {
        const user = JSON.parse(localStorage.getItem('user'));
        if (!user) throw new Error('Not authenticated');

        const response = await fetch(`${API_BASE_URL}/predictions/history/${user.userId}`);

        if (response.ok) {
            return response.json();
        } else {
            throw new Error('Failed to fetch history');
        }
    },

    logout() {
        localStorage.removeItem('user');
        window.location.href = 'index.html';
    },

    getUser() {
        return JSON.parse(localStorage.getItem('user'));
    }
};
