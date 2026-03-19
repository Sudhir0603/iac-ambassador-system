function registerAmbassador() {
    fetch('/api/ambassador/register', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({
            name: document.getElementById('name').value,
            email: document.getElementById('email').value,
            password: document.getElementById('password').value
        })
    })
    .then(res => res.json())
    .then(data => {
        document.getElementById('refDisplay').innerText = "Your Code: " + data.refCode;
    });
}

function registerStudent() {
    fetch('/api/student/register', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({
            name: document.getElementById('sname').value,
            email: document.getElementById('semail').value,
            college: document.getElementById('college').value,
            refCode: document.getElementById('refCode').value
        })
    })
    .then(res => res.json())
    .then(() => {
        alert("Student Registered!");
    });
}

function getCount() {
    fetch('/api/ambassador/dashboard/' + document.getElementById('code').value)
    .then(res => res.text())
    .then(data => {
        document.getElementById('result').innerText = data;
    });
}