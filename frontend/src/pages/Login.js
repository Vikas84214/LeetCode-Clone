
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Login.js --file-text "import React, { useState } from \"react\";
import { useNavigate, Link } from \"react-router-dom\";
import { useAuth } from \"../context/AuthContext\";

export default function Login() {
  const { login } = useAuth();
  const nav = useNavigate();
  const [email, setEmail] = useState(\"\");
  const [password, setPassword] = useState(\"\");
  const [err, setErr] = useState(\"\");

  const submit = async (e) => {
    e.preventDefault();
    setErr(\"\");
    try {
      await login(email, password);
      nav(\"/problems\");
    } catch (e) {
      setErr(e.response?.data?.error || \"Login failed\");
    }
  };

  return (
    <div className=\"auth-page\">
      <form className=\"card\" onSubmit={submit} data-testid=\"login-form\">
        <h2>Welcome back</h2>
        <p style={{ color: \"var(--text-dim)\", marginTop: 0 }}>Sign in to submit code and enter contests.</p>
        {err && <div style={{ color: \"var(--danger)\", marginBottom: 10 }} data-testid=\"login-error\">{err}</div>}
        <label style={{ fontSize: 13, color: \"var(--text-dim)\" }}>Email</label>
        <input className=\"input\" value={email} onChange={(e) => setEmail(e.target.value)} data-testid=\"login-email\" />
        <div style={{ height: 12 }} />
        <label style={{ fontSize: 13, color: \"var(--text-dim)\" }}>Password</label>
        <input type=\"password\" className=\"input\" value={password} onChange={(e) => setPassword(e.target.value)} data-testid=\"login-password\" />
        <div style={{ height: 18 }} />
        <button className=\"btn primary\" style={{ width: \"100%\" }} type=\"submit\" data-testid=\"login-submit\">Sign in</button>
        <div style={{ marginTop: 14, color: \"var(--text-dim)\", fontSize: 13 }}>
          No account? <Link to=\"/register\">Create one</Link>
        </div>
        <div style={{ marginTop: 10, color: \"var(--text-dim)\", fontSize: 12 }}>
          Demo: demo@leetclone.dev / demo123
        </div>
      </form>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Login.js