
Action: file_editor create /app/leetcode-clone/frontend/src/pages/ProblemView.js --file-text "import React, { useEffect, useMemo, useState } from \"react\";
import { useParams, useSearchParams } from \"react-router-dom\";
import Editor from \"@monaco-editor/react\";
import ReactMarkdown from \"react-markdown\";
import api from \"../services/api\";
import { useAuth } from \"../context/AuthContext\";

const LANGS = [
  { key: \"python\", label: \"Python 3\", monaco: \"python\" },
  { key: \"java\", label: \"Java 17\", monaco: \"java\" },
  { key: \"cpp\", label: \"C++ (GCC)\", monaco: \"cpp\" },
  { key: \"javascript\", label: \"JavaScript\", monaco: \"javascript\" },
];

export default function ProblemView() {
  const { id } = useParams();
  const [sp] = useSearchParams();
  const contestId = sp.get(\"contest\");
  const { user } = useAuth();

  const [problem, setProblem] = useState(null);
  const [lang, setLang] = useState(\"python\");
  const [code, setCode] = useState(\"\");
  const [tab, setTab] = useState(\"output\"); // output | tests | ai
  const [output, setOutput] = useState(\"\");
  const [running, setRunning] = useState(false);
  const [submitting, setSubmitting] = useState(false);
  const [submissionResult, setSubmissionResult] = useState(null);
  const [aiLoading, setAiLoading] = useState(false);
  const [aiText, setAiText] = useState(\"\");

  useEffect(() => {
    api.get(`/api/problems/${id}`).then((r) => {
      setProblem(r.data);
      const starter =
        r.data[`starterCode${lang === \"python\" ? \"Python\" : lang === \"java\" ? \"Java\" : lang === \"cpp\" ? \"Cpp\" : \"Js\"}`] || \"\";
      setCode(starter);
    });
    // eslint-disable-next-line
  }, [id]);

  useEffect(() => {
    if (!problem) return;
    const key = `starterCode${lang === \"python\" ? \"Python\" : lang === \"java\" ? \"Java\" : lang === \"cpp\" ? \"Cpp\" : \"Js\"}`;
    setCode(problem[key] || \"\");
  }, [lang, problem]);

  const monacoLang = useMemo(() => LANGS.find((l) => l.key === lang)?.monaco || \"python\", [lang]);

  const runSample = async () => {
    if (!problem) return;
    setRunning(true);
    setTab(\"output\");
    setOutput(\"Running…\");
    const sample = problem.sampleTests?.[0];
    try {
      const { data } = await api.post(\"/api/run\", {
        language: lang,
        code,
        stdin: sample ? sample.input : \"\",
      });
      const stdout = data.stdout || \"\";
      const stderr = data.stderr || data.compile_output || \"\";
      const status = data.status?.description || \"\";
      const expected = sample?.expectedOutput || \"\";
      let out = `Status: ${status}\n\n--- stdout ---\n${stdout}`;
      if (stderr) out += `\n\n--- stderr ---\n${stderr}`;
      if (sample) {
        out += `\n\n--- expected (sample 1) ---\n${expected}`;
        out += `\n\nMatch: ${stdout.trim() === expected.trim() ? \"✅ YES\" : \"❌ NO\"}`;
      }
      setOutput(out);
    } catch (e) {
      setOutput(\"Error: \" + (e.response?.data?.error || e.message));
    }
    setRunning(false);
  };

  const submit = async () => {
    if (!user) { alert(\"Please sign in to submit.\"); return; }
    setSubmitting(true);
    setTab(\"output\");
    setOutput(\"Submitting…\");
    setSubmissionResult(null);
    try {
      const body = { problemId: Number(id), language: lang, code };
      if (contestId) body.contestId = Number(contestId);
      const { data } = await api.post(\"/api/submissions\", body);
      setSubmissionResult(data);
      let out = `Verdict: ${data.status}\nPassed ${data.passedTests}/${data.totalTests} tests`;
      if (data.runtimeMs) out += `\nRuntime: ${data.runtimeMs} ms`;
      if (data.memoryKb) out += `\nMemory: ${data.memoryKb} KB`;
      if (data.output) out += `\n\n${data.output}`;
      setOutput(out);
    } catch (e) {
      setOutput(\"Submit failed: \" + (e.response?.data?.error || e.message));
    }
    setSubmitting(false);
  };

  const aiReview = async () => {
    setAiLoading(true);
    setTab(\"ai\");
    setAiText(\"\");
    try {
      const { data } = await api.post(\"/api/ai/review\", {
        code, language: lang,
        problemTitle: problem?.title || \"\",
        problemDescription: problem?.description || \"\",
      });
      setAiText(data.review || \"No review returned.\");
    } catch (e) {
      setAiText(\"Failed: \" + (e.response?.data?.error || e.message));
    }
    setAiLoading(false);
  };

  if (!problem) return <div className=\"container\">Loading…</div>;

  return (
    <div className=\"editor-shell\" data-testid=\"problem-view\">
      <div className=\"panel\">
        <div className=\"panel-header\">
          <h3 style={{ margin: 0, flex: 1 }}>
            {problem.id}. {problem.title}
          </h3>
          <span className={`diff ${problem.difficulty}`}>{problem.difficulty}</span>
        </div>
        <div className=\"panel-body markdown\" data-testid=\"problem-description\">
          <ReactMarkdown>{problem.description}</ReactMarkdown>
          {problem.sampleTests?.length > 0 && (
            <>
              <h3>Sample Tests</h3>
              {problem.sampleTests.map((t, i) => (
                <div key={i} style={{ marginBottom: 12 }}>
                  <div style={{ color: \"var(--text-dim)\", fontSize: 12 }}>Sample {i + 1} — Input:</div>
                  <pre style={{ background: \"#0b1120\", padding: 10, borderRadius: 6 }}>{t.input}</pre>
                  <div style={{ color: \"var(--text-dim)\", fontSize: 12 }}>Expected Output:</div>
                  <pre style={{ background: \"#0b1120\", padding: 10, borderRadius: 6 }}>{t.expectedOutput}</pre>
                </div>
              ))}
            </>
          )}
        </div>
      </div>

      <div className=\"panel\">
        <div className=\"panel-header\">
          <select className=\"select\" value={lang} onChange={(e) => setLang(e.target.value)} data-testid=\"lang-select\">
            {LANGS.map((l) => <option key={l.key} value={l.key}>{l.label}</option>)}
          </select>
          <div style={{ flex: 1 }} />
          <button className=\"btn\" onClick={runSample} disabled={running} data-testid=\"run-btn\">
            {running ? <span className=\"spinner\" /> : \"▶ Run\"}
          </button>
          <button className=\"btn\" onClick={aiReview} disabled={aiLoading} data-testid=\"ai-review-btn\">
            {aiLoading ? <span className=\"spinner\" /> : \"✦ AI Review\"}
          </button>
          <button className=\"btn primary\" onClick={submit} disabled={submitting} data-testid=\"submit-btn\">
            {submitting ? <span className=\"spinner\" /> : \"Submit\"}
          </button>
        </div>
        <div style={{ flex: 1, minHeight: 300 }}>
          <Editor
            height=\"100%\"
            language={monacoLang}
            value={code}
            onChange={(v) => setCode(v || \"\")}
            theme=\"vs-dark\"
            options={{ fontFamily: \"JetBrains Mono\", fontSize: 13, minimap: { enabled: false }, scrollBeyondLastLine: false }}
          />
        </div>
        <div className=\"tabs\">
          <button className={tab === \"output\" ? \"active\" : \"\"} onClick={() => setTab(\"output\")} data-testid=\"tab-output\">Output</button>
          <button className={tab === \"ai\" ? \"active\" : \"\"} onClick={() => setTab(\"ai\")} data-testid=\"tab-ai\">AI Review</button>
        </div>
        <div className=\"panel-body\" style={{ maxHeight: 260 }}>
          {tab === \"output\" && (
            <>
              {submissionResult && (
                <div style={{ marginBottom: 10 }}>
                  <span className={`status ${submissionResult.status}`} data-testid=\"verdict-badge\">{submissionResult.status}</span>
                  <span style={{ marginLeft: 10, color: \"var(--text-dim)\" }}>
                    {submissionResult.passedTests}/{submissionResult.totalTests} tests · {submissionResult.runtimeMs || 0}ms
                  </span>
                </div>
              )}
              <div className=\"output-box\" data-testid=\"output-box\">{output || \"Run or submit to see output.\"}</div>
            </>
          )}
          {tab === \"ai\" && (
            <div className=\"markdown\" data-testid=\"ai-review-content\">
              {aiLoading ? \"Analyzing…\" : <ReactMarkdown>{aiText || \"Click ✦ AI Review to get feedback.\"}</ReactMarkdown>}
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
"
Observation: Create successful: /app/leetcode-clone/frontend/src/pages/ProblemView.js