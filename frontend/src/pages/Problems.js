
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Problems.js --file-text "import React, { useEffect, useState } from \"react\";
import { Link } from \"react-router-dom\";
import api from \"../services/api\";

export default function Problems() {
  const [items, setItems] = useState([]);
  const [q, setQ] = useState(\"\");
  const [diff, setDiff] = useState(\"ALL\");

  useEffect(() => {
    api.get(\"/api/problems\").then((r) => setItems(r.data)).catch(() => setItems([]));
  }, []);

  const filtered = items.filter((p) =>
    (diff === \"ALL\" || p.difficulty === diff) &&
    p.title.toLowerCase().includes(q.toLowerCase())
  );

  return (
    <div className=\"container\">
      <h2 style={{ marginTop: 0 }}>Problem Set</h2>
      <div style={{ display: \"flex\", gap: 12, marginBottom: 20 }}>
        <input
          className=\"input\"
          placeholder=\"Search problems…\"
          value={q}
          onChange={(e) => setQ(e.target.value)}
          data-testid=\"problems-search\"
          style={{ maxWidth: 320 }}
        />
        <select className=\"select\" value={diff} onChange={(e) => setDiff(e.target.value)} data-testid=\"problems-difficulty\">
          <option value=\"ALL\">All difficulties</option>
          <option value=\"EASY\">Easy</option>
          <option value=\"MEDIUM\">Medium</option>
          <option value=\"HARD\">Hard</option>
        </select>
      </div>
      <div className=\"card\" style={{ padding: 0 }}>
        <table data-testid=\"problems-table\">
          <thead>
            <tr>
              <th style={{ width: 60 }}>#</th>
              <th>Title</th>
              <th style={{ width: 120 }}>Difficulty</th>
              <th>Tags</th>
            </tr>
          </thead>
          <tbody>
            {filtered.map((p) => (
              <tr key={p.id} data-testid={`problem-row-${p.id}`}>
                <td>{p.id}</td>
                <td><Link to={`/problems/${p.id}`}>{p.title}</Link></td>
                <td><span className={`diff ${p.difficulty}`}>{p.difficulty}</span></td>
                <td style={{ color: \"var(--text-dim)\" }}>{p.tags}</td>
              </tr>
            ))}
            {filtered.length === 0 && (
              <tr><td colSpan={4} style={{ textAlign: \"center\", color: \"var(--text-dim)\", padding: 30 }}>No problems.</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Problems.js