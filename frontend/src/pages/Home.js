Now the page components:
Action: file_editor create /app/leetcode-clone/frontend/src/pages/Home.js --file-text "import React from \"react\";
import { Link } from \"react-router-dom\";

export default function Home() {
  return (
    <>
      <div className=\"hero\">
        <div className=\"grid-bg\" />
        <div className=\"container\" style={{ padding: 0 }}>
          <h1>
            Sharpen your algorithms in a <span className=\"accent\">real online judge.</span>
          </h1>
          <p>
            CodeArena is a self-hosted competitive programming platform. Write code in Python, Java, C++ or JavaScript, run
            against real test cases via Judge0, join contests, climb the leaderboard — and get instant AI code reviews.
          </p>
          <div className=\"cta\">
            <Link to=\"/problems\" className=\"btn primary\" data-testid=\"hero-start-solving\">Start solving →</Link>
            <Link to=\"/contests\" className=\"btn\" data-testid=\"hero-view-contests\">View contests</Link>
          </div>
        </div>
      </div>

      <div className=\"container\">
        <div className=\"grid-cards\">
          <div className=\"card\">
            <h3 style={{ marginTop: 0 }}>Multi-language IDE</h3>
            <p style={{ color: \"var(--text-dim)\" }}>Monaco editor with Python, Java, C++, JavaScript & more. Same experience as VS Code.</p>
          </div>
          <div className=\"card\">
            <h3 style={{ marginTop: 0 }}>Judge0 execution</h3>
            <p style={{ color: \"var(--text-dim)\" }}>Sandboxed code execution against hidden and visible test cases with time & memory limits.</p>
          </div>
          <div className=\"card\">
            <h3 style={{ marginTop: 0 }}>Contests & Leaderboards</h3>
            <p style={{ color: \"var(--text-dim)\" }}>Timed contests with global rankings. Every accepted submission bumps your rating.</p>
          </div>
          <div className=\"card\">
            <h3 style={{ marginTop: 0 }}>AI Code Review</h3>
            <p style={{ color: \"var(--text-dim)\" }}>Get complexity analysis, edge-case suggestions and style feedback powered by GPT-4o.</p>
          </div>
        </div>
      </div>
    </>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/Home.js