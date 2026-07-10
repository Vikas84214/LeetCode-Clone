
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Leaderboard.js --file-text "import React, { useEffect, useState } from \"react\";
import api from \"../services/api\";

export default function Leaderboard() {
  const [rows, setRows] = useState([]);
  useEffect(() => { api.get(\"/api/leaderboard\").then((r) => setRows(r.data)); }, []);
  return (
    <div className=\"container\">
      <h2 style={{ marginTop: 0 }}>Global Leaderboard</h2>
      <div className=\"card\" style={{ padding: 0 }}>
        <table data-testid=\"global-leaderboard\">
          <thead>
            <tr><th style={{ width: 60 }}>#</th><th>User</th><th>Rating</th><th>Solved</th></tr>
          </thead>
          <tbody>
            {rows.map((u, i) => (
              <tr key={u.username}>
                <td style={{ fontWeight: 700, color: i < 3 ? \"var(--accent)\" : \"var(--text-dim)\" }}>{i + 1}</td>
                <td>@{u.username}</td>
                <td>{u.rating}</td>
                <td>{u.totalSolved}</td>
              </tr>
            ))}
            {rows.length === 0 && <tr><td colSpan={4} style={{ color: \"var(--text-dim)\" }}>Nobody yet. Be first!</td></tr>}
          </tbody>
        </table>
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Leaderboard.js