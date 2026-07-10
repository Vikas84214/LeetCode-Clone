
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Contests.js --file-text "import React, { useEffect, useState } from \"react\";
import { Link } from \"react-router-dom\";
import api from \"../services/api\";

export default function Contests() {
  const [list, setList] = useState([]);
  useEffect(() => { api.get(\"/api/contests\").then((r) => setList(r.data)); }, []);
  return (
    <div className=\"container\">
      <h2 style={{ marginTop: 0 }}>Contests</h2>
      <div className=\"grid-cards\" data-testid=\"contests-grid\">
        {list.map((c) => {
          const now = Date.now();
          const start = new Date(c.startTime).getTime();
          const end = new Date(c.endTime).getTime();
          const state = now < start ? \"Upcoming\" : now > end ? \"Ended\" : \"Live\";
          const color = state === \"Live\" ? \"var(--success)\" : state === \"Upcoming\" ? \"var(--accent-2)\" : \"var(--text-dim)\";
          return (
            <div className=\"card\" key={c.id} data-testid={`contest-card-${c.id}`}>
              <div style={{ display: \"flex\", justifyContent: \"space-between\", alignItems: \"center\" }}>
                <h3 style={{ margin: 0 }}>{c.title}</h3>
                <span style={{ color, fontWeight: 700, fontSize: 13 }}>● {state}</span>
              </div>
              <p style={{ color: \"var(--text-dim)\" }}>{c.description}</p>
              <div style={{ color: \"var(--text-dim)\", fontSize: 13, marginBottom: 12 }}>
                {new Date(c.startTime).toLocaleString()} → {new Date(c.endTime).toLocaleString()}
              </div>
              <div style={{ color: \"var(--text-dim)\", fontSize: 13, marginBottom: 12 }}>{c.problemCount} problems</div>
              <Link to={`/contests/${c.id}`} className=\"btn primary\" data-testid={`contest-open-${c.id}`}>Open →</Link>
            </div>
          );
        })}
        {list.length === 0 && <div style={{ color: \"var(--text-dim)\" }}>No contests yet.</div>}
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Contests.js