
let questions = [];
let currentIndex = 0;
let selectedAnswer = null;
let score = 0;
let interval;

let userId = localStorage.getItem("userId");

// ---------------- LOAD QUESTIONS ----------------
function loadQuestions() {

    fetch("http://localhost:8080/quiz/questions")
        .then(res => res.json())
        .then(data => {

            questions = data;

            if (!questions || questions.length === 0) {
                document.getElementById("question").innerText = "No questions found!";
                return;
            }

            showQuestion();
            startTimer();
        })
        .catch(err => {
            console.log("Error loading questions:", err);
        });
}

// ---------------- SHOW QUESTION ----------------
function showQuestion() {

    let q = questions[currentIndex];

    document.getElementById("question").innerText = q.question;

    let optionsDiv = document.getElementById("options");
    optionsDiv.innerHTML = "";

    selectedAnswer = null;

    let options = [q.option1, q.option2, q.option3, q.option4];

    options.forEach(opt => {

        let div = document.createElement("div");
        div.className = "option";
        div.innerText = opt;

        div.onclick = () => {

            document.querySelectorAll(".option")
                .forEach(o => o.classList.remove("selected"));

            div.classList.add("selected");
            selectedAnswer = opt;
        };

        optionsDiv.appendChild(div);
    });
}

// ---------------- TIMER ----------------
function startTimer() {

    clearInterval(interval);

    let time = 10;

    interval = setInterval(() => {

        time--;

        document.getElementById("timer").innerText = "Time: " + time;

        if (time <= 0) {
            nextQuestion();
        }

    }, 1000);
}

// ---------------- NEXT BUTTON ----------------
function nextQuestion() {

    clearInterval(interval);

    let q = questions[currentIndex];

    // check answer
    if (selectedAnswer === q.correctAnswer) {
        score++;
    }

    currentIndex++;
    selectedAnswer = null;

    // if quiz finished
    if (currentIndex >= questions.length) {
        finishQuiz();
        return;
    }

    showQuestion();
    startTimer();
}

// ---------------- FINAL SUBMIT ----------------
function finishQuiz() {

    clearInterval(interval);

    document.getElementById("question").innerText = "Quiz Finished!";
    document.getElementById("options").innerHTML = "";
    document.getElementById("timer").innerText = "";

    fetch(`http://localhost:8080/quiz/submit?userId=${userId}&marks=${score}`, {
        method: "POST"
    })
    .then(res => res.text())
    .then(data => {

        console.log("Final Score Submitted:", data);

        setTimeout(() => {
            window.location.href = "/leaderboard.html";
        }, 1000);

    })
    .catch(err => {
        console.log("Submit error:", err);
    });
}

// ---------------- INIT ----------------
loadQuestions();