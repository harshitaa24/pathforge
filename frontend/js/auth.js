document.addEventListener(
    "DOMContentLoaded",
    () => {

        const signupForm =
            document.getElementById(
                "signupForm"
            );

        const loginForm =
            document.getElementById(
                "loginForm"
            );

        // SIGNUP

        if (signupForm) {

            signupForm.addEventListener(
                "submit",
                async (e) => {

                    e.preventDefault();

                    const name =
                        document
                            .getElementById(
                                "name"
                            ).value;

                    const email =
                        document
                            .getElementById(
                                "email"
                            ).value;

                    const password =
                        document
                            .getElementById(
                                "password"
                            ).value;

                    const leetcodeUsername =
                        document
                            .getElementById(
                                "leetcodeUsername"
                            ).value;

                    const platform =
                        document
                            .getElementById(
                                "platform"
                            ).value;

                    const response =
                        await signup({
                            name,
                            email,
                            password,
                            leetcodeUsername,
                            platform
                        });

                    if (response.success) {

                        sessionStorage
                            .setItem(
                                "email",
                                email
                            );
                            

                        alert(
                            "Signup successful 🚀"
                        );

                        window.location.href =
                            "dashboard.html";

                    } else {

                        alert(
                            response.message
                        );
                    }
                }
            );
        }

        // LOGIN

        if (loginForm) {

            loginForm.addEventListener(
                "submit",
                async (e) => {

                    e.preventDefault();

                    const email =
                        document
                            .getElementById(
                                "email"
                            ).value;

                    const password =
                        document
                            .getElementById(
                                "password"
                            ).value;

                    const response =
                        await login({
                            email,
                            password
                        });

                    if (response.success) {

                        sessionStorage
                            .setItem(
                                "email",
                                email
                            );

                        alert(
                            "Login successful 🚀"
                        );

                        if (
                            response.platform ===
                            "GFG"
                        ) {

                            window.location.href =
                                "gfg-dashboard.html";

                        } else {

                            window.location.href =
                                "dashboard.html";
                        }

                    } else {

                        alert(
                            response.message
                        );
                    }
                }
            );
        }
    }
);