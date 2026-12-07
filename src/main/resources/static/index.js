const themeButton = document.querySelector(".theme-toggle");
const lessons = [...document.querySelectorAll(".lesson")];
const progressFill = document.querySelector(".progress-fill");
const progressLabel = document.querySelector(".progress-label");
const challengeButton = document.querySelector(".next-button");
const challengePrompt = document.querySelector("#challenge-prompt");

const challengeIdeas = [
    "Add a second endpoint that says good morning. What URL would you give it?",
    "Make your app introduce itself. What would you want a visitor to know first?",
    "Try a different response for /hello. Small changes are how great apps begin."
];
let nextIdea = 0;

themeButton.addEventListener("click", () => {
    const isLight = document.body.classList.toggle("light");
    themeButton.setAttribute("aria-label", `Switch to ${isLight ? "dark" : "light"} theme`);
    themeButton.textContent = isLight ? "☾" : "☼";
});

lessons.forEach((lesson) => {
    lesson.addEventListener("click", () => {
        const isDone = lesson.classList.toggle("done");
        lesson.setAttribute("aria-pressed", String(isDone));
        const completed = lessons.filter((item) => item.classList.contains("done")).length;
        progressFill.style.width = `${(completed / lessons.length) * 100}%`;
        progressLabel.textContent = `${completed} / ${lessons.length} complete`;
    });
});

challengeButton.addEventListener("click", () => {
    challengePrompt.textContent = challengeIdeas[nextIdea];
    nextIdea = (nextIdea + 1) % challengeIdeas.length;
});
