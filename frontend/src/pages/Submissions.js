
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Submissions.js --file-text "import React, { useEffect, useState } from \"react\";
import api from \"../services/api\";

export default function Submissions() {
  const [rows, setRows] = useState([]);
  useEffect(() => { api.get(\"/api/submissions/me\").then((r) => setRows(r.data)); }, []);
  return (
    <div className=\"container\">
      <h2 style={{ marginTop: 0 }}>My Submissions</h2>
      <div className=\"card\" style={{ padding: 0 }}>
        <table data-testid=\"my-submissions\">
          <thead>
            <tr><th>Problem</th><th>Language</th><th>Status</th><th>Tests</th><th>Runtime</th><th>When</th></tr>
          </thead>
          <tbody>
            {rows.map((s) => (
              <tr key={s.id}>
                <td>{s.problemTitle}</td>
                <td>{s.language}</td>
                <td><span className={`status ${s.status}`}>{s.status}</span></td>
                <td>{s.passedTests}/{s.totalTests}</td>
                <td>{s.runtimeMs || 0} ms</td>
                <td style={{ color: \"var(--text-dim)\" }}>{new Date(s.createdAt).toLocaleString()}</td>
              </tr>
            ))}
            {rows.length === 0 && <tr><td colSpan={6} style={{ color: \"var(--text-dim)\" }}>No submissions yet.</td></tr>}
          </tbody>
        </table>
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Submissions.js