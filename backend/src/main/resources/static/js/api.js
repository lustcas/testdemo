const api = {
    baseUrl: 'http://localhost:8080',
    
    async get(url) {
        const response = await fetch(`${this.baseUrl}${url}`, {
            method: 'GET',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            }
        });
        return this.handleResponse(response);
    },
    
    async post(url, data) {
        const response = await fetch(`${this.baseUrl}${url}`, {
            method: 'POST',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });
        return this.handleResponse(response);
    },
    
    async put(url, data) {
        const response = await fetch(`${this.baseUrl}${url}`, {
            method: 'PUT',
            credentials: 'include',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(data)
        });
        return this.handleResponse(response);
    },
    
    async delete(url) {
        const response = await fetch(`${this.baseUrl}${url}`, {
            method: 'DELETE',
            credentials: 'include'
        });
        return this.handleResponse(response);
    },
    
    async upload(url, formData) {
        const response = await fetch(`${this.baseUrl}${url}`, {
            method: 'POST',
            credentials: 'include',
            body: formData
        });
        return this.handleResponse(response);
    },
    
    async handleResponse(response) {
        const result = await response.json();
        if (result.code !== 200) {
            throw new Error(result.message || '请求失败');
        }
        return result;
    }
};