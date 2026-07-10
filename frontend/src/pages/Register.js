
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Register.js --file-text "import React, { useState } from \"react\";
import { useNavigate, Link } from \"react-router-dom\";
import { useAuth } from \"../context/AuthContext\";

export default function Register() {
  const { register } = useAuth();
  const nav = useNavigate();
  const [username, setUsername] = useState(\"\");
  const [email, setEmail] = useState(\"\");
  const [password, setPassword] = useState(\"\");
  const [err, setErr] = useState(\"\");

  const submit = async (e) => {
    e.preventDefault();
    setErr(\"\");
    try {
      await register(username, email, password);
      nav(\"/problems\");
    } catch (e) {
      setErr(e.response?.data?.error || \"Registration failed\");
    }
  };

  return (
    <div className=\"auth-page\">
      <form className=\"card\" onSubmit={submit} data-testid=\"register-form\">
        <h2>Create your account</h2>
        {err && <div style={{ color: \"var(--danger)\", marginBottom: 10 }} data-testid=\"register-error\">{err}</div>}
        <label style={{ fontSize: 13, color: \"var(--text-dim)\" }}>Username</label>
        <input className=\"input\" value={username} onChange={(e) => setUsername(e.target.value)} data-testid=\"register-username\" />
        <div style={{ height: 12 }} />
        <label style={{ fontSize: 13, color: \"var(--text-dim)\" }}>Email</label>
        <input className=\"input\" value={email} onChange={(e) => setEmail(e.target.value)} data-testid=\"register-email\" />
        <div style={{ height: 12 }} />
        <label style={{ fontSize: 13, color: \"var(--text-dim)\" }}>Password</label>
        <input type=\"password\" className=\"input\" value={password} onChange={(e) => setPassword(e.target.value)} data-testid=\"register-password\" />
        <div style={{ height: 18 }} />
        <button className=\"btn primary\" style={{ width: \"100%\" }} type=\"submit\" data-testid=\"register-submit\">Create account</button>
        <div style={{ marginTop: 14, color: \"var(--text-dim)\", fontSize: 13 }}>
          Already have one? <Link to=\"/login\">Sign in</Link>
        </div>
      </form>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Register.js