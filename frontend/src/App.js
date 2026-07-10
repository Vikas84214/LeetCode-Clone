
Action: file_editor create /app/leetcode-clone/frontend/src/App.js --file-text "import React from \"react\";
import { Routes, Route, Link, useLocation, Navigate } from \"react-router-dom\";
import Home from \"./pages/Home\";
import Problems from \"./pages/Problems\";
import ProblemView from \"./pages/ProblemView\";
import Contests from \"./pages/Contests\";
import ContestView from \"./pages/ContestView\";
import Leaderboard from \"./pages/Leaderboard\";
import Login from \"./pages/Login\";
import Register from \"./pages/Register\";
import Submissions from \"./pages/Submissions\";
import { useAuth } from \"./context/AuthContext\";

function Nav() {
  const { user, logout } = useAuth();
  const { pathname } = useLocation();
  const is = (p) => (pathname === p ? \"active\" : \"\");
  return (
    <div className=\"nav\" data-testid=\"main-nav\">
      <Link to=\"/\" className=\"brand\" data-testid=\"brand-link\">
        <span className=\"brand-mark\">C</span>
        CodeArena
      </Link>
      <div className=\"links\">
        <Link to=\"/problems\" className={is(\"/problems\")} data-testid=\"nav-problems\">Problems</Link>
        <Link to=\"/contests\" className={is(\"/contests\")} data-testid=\"nav-contests\">Contests</Link>
        <Link to=\"/leaderboard\" className={is(\"/leaderboard\")} data-testid=\"nav-leaderboard\">Leaderboard</Link>
        {user && <Link to=\"/submissions\" className={is(\"/submissions\")} data-testid=\"nav-submissions\">My Submissions</Link>}
      </div>
      <div className=\"spacer\" />
      {user ? (
        <>
          <span className=\"user\" data-testid=\"nav-username\">@{user.username} · {user.rating || 1200}</span>
          <button className=\"btn ghost\" onClick={logout} data-testid=\"nav-logout\">Logout</button>
        </>
      ) : (
        <>
          <Link to=\"/login\" className=\"btn ghost\" data-testid=\"nav-login\">Sign in</Link>
          <Link to=\"/register\" className=\"btn primary\" data-testid=\"nav-register\">Create account</Link>
        </>
      )}
    </div>
  );
}

function Protected({ children }) {
  const { user, ready } = useAuth();
  if (!ready) return null;
  if (!user) return <Navigate to=\"/login\" replace />;
  return children;
}

export default function App() {
  return (
    <>
      <Nav />
      <Routes>
        <Route path=\"/\" element={<Home />} />
        <Route path=\"/problems\" element={<Problems />} />
        <Route path=\"/problems/:id\" element={<ProblemView />} />
        <Route path=\"/contests\" element={<Contests />} />
        <Route path=\"/contests/:id\" element={<ContestView />} />
        <Route path=\"/leaderboard\" element={<Leaderboard />} />
        <Route path=\"/submissions\" element={<Protected><Submissions /></Protected>} />
        <Route path=\"/login\" element={<Login />} />
        <Route path=\"/register\" element={<Register />} />
      </Routes>
      <div className=\"footer\">CodeArena · Spring Boot · React · Judge0 · PostgreSQL</div>
    </>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/App.js