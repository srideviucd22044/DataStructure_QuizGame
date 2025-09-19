let currentQuestionId = null;
let userId = "user1";  
let currentQuestion = null;
let currentHintIndex = 0;

// Fetch a random question
async function loadQuestion() {
    const res = await fetch("/api/questions/random");
    currentQuestion = await res.json();
    currentHintIndex = 0;  // reset hints

    if (currentQuestion) {
        currentQuestionId = currentQuestion.id;
        renderQuestion();
        document.getElementById("result").innerText = ""; // clear old result
        document.getElementById("answer").value = ""; // clear old input
    } else {
        document.getElementById("question-box").innerHTML = "<p>No questions available.</p>";
    }
}

// Render question with hints and images
function renderQuestion() {
    document.getElementById("question-box").innerHTML = `
        <p><b>Question:</b> ${currentQuestion.questionText}</p>
        <div id="hints">
            <p><b>Hint:</b> ${currentQuestion.hints[0]}</p>
        </div>
        <button onclick="showNextHint()">Next Hint</button>
        <div id="images">
            ${currentQuestion.hintImages.map(img => 
                `<img src="${img}" style="max-width:100px; filter: blur(8px);">`
            ).join("")}
        </div>
    `;
}

// Show next hint
function showNextHint() {
    if (currentHintIndex < currentQuestion.hints.length - 1) {
        currentHintIndex++;
        let hintsDiv = document.getElementById("hints");
        hintsDiv.innerHTML += `<p><b>Hint:</b> ${currentQuestion.hints[currentHintIndex]}</p>`;
    } else {
        alert("No more hints available!");
    }
}

// Submit answer
async function submitAnswer() {
    let answer = document.getElementById("answer").value;

    const res = await fetch("/submit", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            userId: userId,
            questionId: currentQuestionId,
            answer: answer
        })
    });

    const result = await res.text();
    document.getElementById("result").innerText = result;

    // If correct → remove blur from images
    if (result.includes("Correct")) {
        document.querySelectorAll("#images img").forEach(img => {
            img.style.filter = "none";
        });
    }
}

// Skip question without checking answer
function skipQuestion() {
    loadQuestion();
}

window.onload = loadQuestion;
