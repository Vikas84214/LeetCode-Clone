
Action: file_editor create /app/leetcode-clone/frontend/src/pages/ContestView.js --file-text "import React, { useEffect, useState } from \"react\";
import { useParams, Link } from \"react-router-dom\";
import api from \"../services/api\";

export default function ContestView() {
  const { id } = useParams();
  const [c, setC] = useState(null);
  const [board, setBoard] = useState([]);

  useEffect(() => {
    api.get(`/api/contests/${id}`).then((r) => setC(r.data));
    api.get(`/api/contests/${id}/leaderboard`).then((r) => setBoard(r.data));
  }, [id]);

  if (!c) return <div className=\"container\">Loading…</div>;

  return (
    <div className=\"container\">
      <h2 style={{ marginTop: 0 }} data-testid=\"contest-title\">{c.title}</h2>
      <p style={{ color: \"var(--text-dim)\" }}>{c.description}</p>
      <div style={{ color: \"var(--text-dim)\", fontSize: 13, marginBottom: 22 }}>
        {new Date(c.startTime).toLocaleString()} → {new Date(c.endTime).toLocaleString()}
      </div>

      <div style={{ display: \"grid\", gridTemplateColumns: \"2fr 1fr\", gap: 20 }}>
        <div className=\"card\" style={{ padding: 0 }}>
          <table>
            <thead>
              <tr><th>#</th><th>Problem</th><th>Difficulty</th><th></th></tr>
            </thead>
            <tbody>
              {c.problems.map((p) => (
                <tr key={p.id} data-testid={`contest-problem-${p.id}`}>
                  <td>{p.id}</td>
                  <td>{p.title}</td>
                  <td><span className={`diff ${p.difficulty}`}>{p.difficulty}</span></td>
                  <td><Link to={`/problems/${p.id}?contest=${c.id}`} className=\"btn\">Solve</Link></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>

        <div className=\"card\">
          <h3 style={{ marginTop: 0 }}>Contest Leaderboard</h3>
          <table data-testid=\"contest-leaderboard\">
            <thead>
              <tr><th>#</th><th>User</th><th>Solved</th></tr>
            </thead>
            <tbody>
              {board.map((r, i) => (
                <tr key={r.username}>
                  <td>{i + 1}</td>
                  <td>@{r.username}</td>
                  <td>{r.solved}</td>
                </tr>
              ))}
              {board.length === 0 && <tr><td colSpan={3} style={{ color: \"var(--text-dim)\" }}>No submissions yet.</td></tr>}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/ContestView.js