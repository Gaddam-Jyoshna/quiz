function startGame() {

    let username = document.getElementById("name").value;

    if (!username) {
        alert("Please enter name");
        return;
    }

    // IMPORTANT: send as request param, NOT JSON
    fetch("http://localhost:8080/user/create?username=" + username, {
        method: "POST"
    })
    .then(res => {
        if (!res.ok) {
            throw new Error("Failed to create user");
        }
        return res.json();
    })
    .then(user => {

        console.log("User created:", user);

        // store user details
        localStorage.setItem("userId", user.id);
        localStorage.setItem("username", user.username);

        // go to quiz page
        window.location.href = "/quiz.html";
    })
    .catch(err => {
        console.log("Error:", err);
        alert("Backend not working or API issue");
    });
}