const BASE_URL = "http://localhost:8080";

async function signup(userData) {

    const response = await fetch(
        `${BASE_URL}/auth/signup`,
        {
            method: "POST",
            headers: {
                "Content-Type":
                    "application/json"
            },
            body: JSON.stringify(userData)
        }
    );

    return response.json();
}

async function login(userData) {

    const response = await fetch(
        `${BASE_URL}/auth/login`,
        {
            method: "POST",
            headers: {
                "Content-Type":
                    "application/json"
            },
            body: JSON.stringify(userData)
        }
    );

    return response.json();
}