const TOPICS = [
  { id: "variables", name: "Variables", icon: "x=", note: "values & types" },
  { id: "ipo", name: "IPO", icon: "I→O", note: "plan the program" },
  { id: "overflow", name: "Integer overflow", icon: "∞", note: "numeric limits" },
  { id: "declarations", name: "Declarations", icon: "int", note: "valid Java syntax" },
  { id: "output", name: "Predict output", icon: ">_", note: "trace the code" }
];

const EXERCISES = [
  {
    id: "var-1", topic: "variables", kicker: "Choose the type",
    prompt: "Which Java type is the best fit for whether a student passed a quiz?",
    type: "choice", choices: ["int", "boolean", "double", "char"], answer: "boolean",
    hint: "The value can only be true or false.",
    explain: "boolean stores exactly two logical values: true and false."
  },
  {
    id: "var-2", topic: "variables", kicker: "Read the variable",
    prompt: "What value is stored in total after this code runs?",
    code: "int score = 8;\nint bonus = 3;\nint total = score + bonus * 2;",
    type: "text", answer: ["14"], placeholder: "Type the final value",
    hint: "Java multiplies before it adds.",
    explain: "bonus * 2 is 6, then score + 6 gives 14."
  },
  {
    id: "ipo-1", topic: "ipo", kicker: "Identify the process",
    prompt: "A program reads a room’s length and width, then displays its area. Which item is the Process?",
    type: "choice", choices: ["Read length and width", "area = length * width", "Display area", "Name the program"], answer: "area = length * width",
    hint: "The process is the calculation or transformation.",
    explain: "Input is length and width, Process multiplies them, and Output displays area."
  },
  {
    id: "ipo-2", topic: "ipo", kicker: "Write the formula",
    prompt: "A discount program receives price and discountRate. Write the Java expression for the final price.",
    type: "text", answer: ["price-price*discountrate", "price-(price*discountrate)", "price*(1-discountrate)", "price*(1.0-discountrate)"], placeholder: "Example: value * rate",
    hint: "Subtract the discount amount (price × rate) from the original price.",
    explain: "price - (price * discountRate) subtracts the calculated discount from the original price."
  },
  {
    id: "over-1", topic: "overflow", kicker: "Cross the limit",
    prompt: "What is printed in Java?",
    code: "int n = Integer.MAX_VALUE;\nSystem.out.println(n + 1);",
    type: "text", answer: ["-2147483648", "integer.min_value", "integerminvalue"], placeholder: "Type the printed value",
    hint: "A 32-bit signed int wraps from its maximum to its minimum.",
    explain: "Integer.MAX_VALUE is 2,147,483,647. Adding 1 wraps to −2,147,483,648."
  },
  {
    id: "over-2", topic: "overflow", kicker: "Special division case",
    prompt: "What value is stored in i?",
    code: "int i = Integer.MIN_VALUE / -1;",
    type: "choice", choices: ["2147483648", "-2147483648", "0", "Java stops with an error"], answer: "-2147483648",
    hint: "The positive mathematical result is one larger than int can store.",
    explain: "The result overflows and remains Integer.MIN_VALUE (−2,147,483,648). Java does not throw an exception here."
  },
  {
    id: "decl-1", topic: "declarations", kicker: "Fix the declaration",
    prompt: "Which is a valid Java declaration for Baltimore’s population of 637,455?",
    type: "choice", choices: ["int population = 637_455;", "integer population = 637,455;", "int = population 637455;", "population int = 637455;"], answer: "int population = 637_455;",
    hint: "Java permits underscores inside numeric literals, but not commas.",
    explain: "int population = 637_455; uses a valid type, name, assignment, literal, and semicolon."
  },
  {
    id: "decl-2", topic: "declarations", kicker: "Write a declaration",
    prompt: "Declare a double named temperature and initialize it to 72.5.",
    type: "text", answer: ["doubletemperature=72.5;"], placeholder: "Type one line of Java",
    hint: "Use: type variableName = value;",
    explain: "double temperature = 72.5; declares and initializes a decimal-number variable."
  },
  {
    id: "out-1", topic: "output", kicker: "Integer division",
    prompt: "Predict the exact output.",
    code: "int x = 7;\nint y = 2;\nSystem.out.println(x / y);",
    type: "text", answer: ["3"], placeholder: "Type what is printed",
    hint: "When both operands are int, Java discards the decimal part.",
    explain: "7 / 2 uses integer division, so the result is 3—not 3.5."
  },
  {
    id: "out-2", topic: "output", kicker: "Trace the updates",
    prompt: "Predict the exact output.",
    code: "int x = 5;\nx++;\nx *= 2;\nSystem.out.println(x);",
    type: "choice", choices: ["10", "11", "12", "14"], answer: "12",
    hint: "First increase x by 1, then multiply the new value by 2.",
    explain: "x++ changes 5 to 6, and x *= 2 changes 6 to 12."
  }
];

const STORAGE_KEY = "neba-java-lab-v1";
const state = {
  topic: "variables",
  index: 0,
  answers: {},
  solved: new Set(),
  hints: new Set(),
  results: {},
  challenge: null
};

function normalize(value) {
  return String(value ?? "")
    .toLowerCase()
    .replace(/[\s_]/g, "")
    .replace(/[−–—]/g, "-")
    .replace(/\(([^()]*)\)/g, "$1")
    .trim();
}

function isCorrect(exercise, value) {
  const accepted = Array.isArray(exercise.answer) ? exercise.answer : [exercise.answer];
  return accepted.some(answer => normalize(answer) === normalize(value));
}

function saveState() {
  localStorage.setItem(STORAGE_KEY, JSON.stringify({
    answers: state.answers,
    solved: [...state.solved],
    hints: [...state.hints],
    results: state.results
  }));
}

function loadState() {
  try {
    const saved = JSON.parse(localStorage.getItem(STORAGE_KEY));
    if (!saved) return;
    state.answers = saved.answers || {};
    state.solved = new Set(saved.solved || []);
    state.hints = new Set(saved.hints || []);
    state.results = saved.results || {};
  } catch (_) {
    localStorage.removeItem(STORAGE_KEY);
  }
}

function topicExercises(topic = state.topic) {
  return EXERCISES.filter(exercise => exercise.topic === topic);
}

function currentExercise() {
  return topicExercises()[state.index];
}

function escapeHtml(value) {
  return String(value).replace(/[&<>'"]/g, char => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", "'": "&#39;", '"': "&quot;" }[char]));
}

function renderTopics() {
  const nav = document.querySelector("#topicNav");
  nav.innerHTML = TOPICS.map(topic => {
    const items = EXERCISES.filter(ex => ex.topic === topic.id);
    const complete = items.filter(ex => state.solved.has(ex.id)).length;
    return `<button class="topic-button ${topic.id === state.topic ? "active" : ""}" data-topic="${topic.id}" type="button" aria-current="${topic.id === state.topic ? "true" : "false"}">
      <span class="topic-icon">${topic.icon}</span>
      <span class="topic-name"><strong>${topic.name}</strong><small>${topic.note}</small></span>
      <span class="topic-status ${complete === items.length ? "complete" : ""}">${complete === items.length ? "✓" : `${complete}/${items.length}`}</span>
    </button>`;
  }).join("");

  nav.querySelectorAll("[data-topic]").forEach(button => button.addEventListener("click", () => {
    state.topic = button.dataset.topic;
    state.index = 0;
    renderAll();
  }));
}

function renderExercise() {
  const exercise = currentExercise();
  const exercises = topicExercises();
  const answer = state.answers[exercise.id] || "";
  const result = state.results[exercise.id];
  const topic = TOPICS.find(item => item.id === state.topic);
  document.querySelector("#topicBadge").textContent = topic.name;
  document.querySelector("#questionCount").textContent = `Question ${state.index + 1} of ${exercises.length}`;

  const input = exercise.type === "choice"
    ? `<div class="choices" role="group" aria-label="Answer choices">${exercise.choices.map(choice => {
        const selected = answer === choice;
        const checkedClass = result ? (choice === exercise.answer ? "correct" : selected ? "incorrect" : "") : "";
        return `<button type="button" class="choice-button ${selected ? "selected" : ""} ${checkedClass}" data-choice="${escapeHtml(choice)}">${escapeHtml(choice)}</button>`;
      }).join("")}</div>`
    : `<textarea class="answer-field" id="answerInput" rows="2" spellcheck="false" autocomplete="off" placeholder="${escapeHtml(exercise.placeholder || "Type your answer")}">${escapeHtml(answer)}</textarea>`;

  const feedback = result ? `<div class="feedback-box ${result}" role="status"><strong>${result === "correct" ? "Correct — nice work." : "Not quite yet."}</strong>${escapeHtml(exercise.explain)}</div>` : "";
  const hint = state.hints.has(exercise.id) ? `<div class="hint-box"><strong>Hint:</strong> ${escapeHtml(exercise.hint)}</div>` : "";

  document.querySelector("#exerciseCard").innerHTML = `
    <p class="question-kicker">${exercise.kicker}</p>
    <h3>${escapeHtml(exercise.prompt)}</h3>
    ${exercise.code ? `<pre class="code-block"><code>${escapeHtml(exercise.code)}</code></pre>` : ""}
    ${input}
    <div class="answer-actions">
      <button class="primary-button check-button" id="checkAnswer" type="button">Check answer</button>
      <button class="hint-button" id="showHint" type="button">${state.hints.has(exercise.id) ? "Hide hint" : "Show hint"}</button>
    </div>
    ${hint}${feedback}`;

  document.querySelectorAll("[data-choice]").forEach(button => button.addEventListener("click", () => {
    state.answers[exercise.id] = button.dataset.choice;
    delete state.results[exercise.id];
    saveState();
    renderExercise();
  }));

  const answerInput = document.querySelector("#answerInput");
  if (answerInput) {
    answerInput.addEventListener("input", event => {
      state.answers[exercise.id] = event.target.value;
      delete state.results[exercise.id];
      saveState();
    });
    answerInput.addEventListener("keydown", event => {
      if (event.key === "Enter" && !event.shiftKey) {
        event.preventDefault();
        checkGuidedAnswer();
      }
    });
  }

  document.querySelector("#checkAnswer").addEventListener("click", checkGuidedAnswer);
  document.querySelector("#showHint").addEventListener("click", () => {
    state.hints.has(exercise.id) ? state.hints.delete(exercise.id) : state.hints.add(exercise.id);
    saveState();
    renderExercise();
  });

  document.querySelector("#prevQuestion").disabled = state.index === 0;
  document.querySelector("#nextQuestion").disabled = state.index === exercises.length - 1;
  document.querySelector("#dotNav").innerHTML = exercises.map((_, index) => `<button type="button" data-index="${index}" class="${index === state.index ? "active" : ""}" aria-label="Go to question ${index + 1}"></button>`).join("");
  document.querySelectorAll("#dotNav [data-index]").forEach(dot => dot.addEventListener("click", () => {
    state.index = Number(dot.dataset.index);
    renderExercise();
  }));
}

function checkGuidedAnswer() {
  const exercise = currentExercise();
  const answer = state.answers[exercise.id];
  if (!String(answer || "").trim()) {
    showToast("Add an answer first.");
    return;
  }
  const correct = isCorrect(exercise, answer);
  state.results[exercise.id] = correct ? "correct" : "incorrect";
  if (correct) state.solved.add(exercise.id);
  saveState();
  renderAll();
  if (correct) showToast("Correct — progress saved.");
}

function renderProgress() {
  const solved = state.solved.size;
  const percent = Math.round((solved / EXERCISES.length) * 100);
  document.querySelector("#solvedCount").textContent = solved;
  document.querySelector("#totalCount").textContent = EXERCISES.length;
  document.querySelector("#progressPercent").textContent = `${percent}%`;
  document.querySelector("#progressRing").style.setProperty("--progress", `${percent * 3.6}deg`);
  document.querySelector("#progressBar").style.width = `${percent}%`;
  document.querySelector("#progressMessage").textContent = percent === 100
    ? "Every guided exercise is mastered. Try a mixed round."
    : percent >= 50 ? "Strong momentum—finish the remaining topics." : solved ? "Good start. Keep building the streak." : "Choose a topic and take your first rep.";
}

function renderAll() {
  renderTopics();
  renderExercise();
  renderProgress();
}

function shuffled(array) {
  return [...array].sort(() => Math.random() - 0.5);
}

function startChallenge() {
  state.challenge = { questions: shuffled(EXERCISES).slice(0, 5), index: 0, score: 0, answers: {}, checked: false };
  renderChallenge();
}

function renderChallenge() {
  const panel = document.querySelector("#challengePanel");
  const challenge = state.challenge;
  if (!challenge) return;
  if (challenge.index >= challenge.questions.length) {
    const percent = Math.round((challenge.score / challenge.questions.length) * 100);
    const message = percent === 100 ? "Perfect round." : percent >= 60 ? "Solid round—one more will sharpen it." : "Good diagnostic. Review the guided hints, then retry.";
    panel.innerHTML = `<div class="challenge-results">
      <div class="score-orb"><div><strong>${challenge.score}/5</strong><span>${percent}% correct</span></div></div>
      <h3>${message}</h3>
      <p>${percent === 100 ? "You handled all five topics under pressure." : "A fresh round will shuffle the practice bank again."}</p>
      <button class="primary-button" id="retryChallenge" type="button">Try another round <span>↻</span></button>
    </div>`;
    document.querySelector("#retryChallenge").addEventListener("click", startChallenge);
    return;
  }

  const exercise = challenge.questions[challenge.index];
  const answer = challenge.answers[exercise.id] || "";
  const input = exercise.type === "choice"
    ? `<div class="choices">${exercise.choices.map(choice => `<button type="button" class="choice-button ${answer === choice ? "selected" : ""}" data-challenge-choice="${escapeHtml(choice)}">${escapeHtml(choice)}</button>`).join("")}</div>`
    : `<textarea class="answer-field" id="challengeInput" rows="2" spellcheck="false" placeholder="${escapeHtml(exercise.placeholder || "Type your answer")}">${escapeHtml(answer)}</textarea>`;

  panel.innerHTML = `<div class="challenge-question">
    <div class="challenge-meta"><span>${TOPICS.find(t => t.id === exercise.topic).name}</span><span>${challenge.index + 1} / ${challenge.questions.length}</span></div>
    <div class="challenge-meter"><span style="width:${((challenge.index + 1) / challenge.questions.length) * 100}%"></span></div>
    <h3>${escapeHtml(exercise.prompt)}</h3>
    ${exercise.code ? `<pre class="code-block"><code>${escapeHtml(exercise.code)}</code></pre>` : ""}
    ${input}
    <div class="answer-actions"><button class="primary-button" id="submitChallenge" type="button">Lock answer <span>→</span></button></div>
  </div>`;

  document.querySelectorAll("[data-challenge-choice]").forEach(button => button.addEventListener("click", () => {
    challenge.answers[exercise.id] = button.dataset.challengeChoice;
    renderChallenge();
  }));
  const inputEl = document.querySelector("#challengeInput");
  if (inputEl) {
    inputEl.addEventListener("input", event => { challenge.answers[exercise.id] = event.target.value; });
    inputEl.addEventListener("keydown", event => {
      if (event.key === "Enter" && !event.shiftKey) { event.preventDefault(); submitChallengeAnswer(); }
    });
  }
  document.querySelector("#submitChallenge").addEventListener("click", submitChallengeAnswer);
}

function submitChallengeAnswer() {
  const challenge = state.challenge;
  const exercise = challenge.questions[challenge.index];
  const answer = challenge.answers[exercise.id];
  if (!String(answer || "").trim()) {
    showToast("Choose or type an answer first.");
    return;
  }
  if (isCorrect(exercise, answer)) challenge.score += 1;
  challenge.index += 1;
  renderChallenge();
}

let toastTimer;
function showToast(message) {
  const toast = document.querySelector("#toast");
  toast.textContent = message;
  toast.classList.add("show");
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => toast.classList.remove("show"), 1800);
}

document.querySelector("#prevQuestion").addEventListener("click", () => { state.index = Math.max(0, state.index - 1); renderExercise(); });
document.querySelector("#nextQuestion").addEventListener("click", () => { state.index = Math.min(topicExercises().length - 1, state.index + 1); renderExercise(); });
document.querySelector("#startChallenge").addEventListener("click", startChallenge);
document.querySelector("#resetProgress").addEventListener("click", () => {
  const shouldReset = window.confirm("Reset all guided-practice progress and saved answers?");
  if (!shouldReset) return;
  localStorage.removeItem(STORAGE_KEY);
  state.answers = {};
  state.solved.clear();
  state.hints.clear();
  state.results = {};
  state.topic = "variables";
  state.index = 0;
  renderAll();
  showToast("Progress reset.");
});

loadState();
renderAll();

window.JavaLab = { normalize, isCorrect, EXERCISES };
