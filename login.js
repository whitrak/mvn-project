document.addEventListener("DOMContentLoaded", () => {

    const form = document.getElementById("loginForm");
    const errorMsg = document.getElementById("errorMsg");

    form.addEventListener("submit", function(event) {
        event.preventDefault();

        const user = document.getElementById("username").value.trim();
        const pass = document.getElementById("password").value.trim();

        // username & password bisa kamu ganti nanti (atau ambil dari database)
        const validUser = "admin";
        const validPass = "123";

        if (user === validUser && pass === validPass) {
            // simpan login status
            localStorage.setItem("isLoggedIn", "true");

            // redirect ke halaman utama
            window.location.href = "/"; 
        } else {
            errorMsg.style.display = "block";
            errorMsg.textContent = "Username atau password salah!";
        }
    });

});
