function loadLeaderboard() {

    fetch("http://localhost:8080/quiz/leaderboard")
        .then(res => res.json())
        .then(data => {

            let div = document.getElementById("leaderboard");

            div.innerHTML = "";

            data.forEach((user, index) => {
                div.innerHTML += `<p>${index + 1}. ${user.username} - ${user.score}</p>`;
            });
        });
}

loadLeaderboard();