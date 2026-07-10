
Action: file_editor create /app/leetcode-clone/frontend/src/services/api.js --file-text "import axios from \"axios\";

const API_BASE = process.env.REACT_APP_API_URL || \"http://localhost:8080\";

const api = axios.create({ baseURL: API_BASE });

api.interceptors.request.use((config) => {
  const token = localStorage.getItem(\"token\");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

export default api;
"
Observation: Create successful: /app/leetcode-clone/frontend/src/services/api.js