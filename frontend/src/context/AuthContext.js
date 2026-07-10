
Action: file_editor create /app/leetcode-clone/frontend/src/context/AuthContext.js --file-text "import React, { createContext, useContext, useEffect, useState } from \"react\";
import api from \"../services/api\";

const AuthContext = createContext(null);

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(null);
  const [ready, setReady] = useState(false);

  useEffect(() => {
    const raw = localStorage.getItem(\"user\");
    if (raw) setUser(JSON.parse(raw));
    setReady(true);
  }, []);

  const login = async (email, password) => {
    const { data } = await api.post(\"/api/auth/login\", { email, password });
    localStorage.setItem(\"token\", data.token);
    localStorage.setItem(\"user\", JSON.stringify(data));
    setUser(data);
    return data;
  };

  const register = async (username, email, password) => {
    const { data } = await api.post(\"/api/auth/register\", { username, email, password });
    localStorage.setItem(\"token\", data.token);
    localStorage.setItem(\"user\", JSON.stringify(data));
    setUser(data);
    return data;
  };

  const logout = () => {
    localStorage.removeItem(\"token\");
    localStorage.removeItem(\"user\");
    setUser(null);
  };

  return (
    <AuthContext.Provider value={{ user, login, register, logout, ready }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);
"
Observation: Create successful: /app/leetcode-clone/frontend/src/context/AuthContext.js