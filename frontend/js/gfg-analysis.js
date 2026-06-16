document.addEventListener(
    "DOMContentLoaded",
    async () => {

        const email =
            sessionStorage.getItem(
                "email"
            );

        if (!email) {

            window.location.href =
                "login.html";

            return;
        }

        try {

            const response =
                await fetch(
                    "http://localhost:8080/api/gfg/dashboard",
                    {
                        method:
                            "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body:
                            JSON.stringify({
                                email:
                                    email
                            })
                    }
                );

            const data =
                await response
                    .json();

            // ==================
            // TOPICS
            // ==================

            renderTopics(
                data.analytics
                    .weakTopics,
                "weakTopics"
            );

            renderTopics(
                data.analytics
                    .moderateTopics,
                "moderateTopics"
            );

            renderTopics(
                data.analytics
                    .strongTopics,
                "strongTopics"
            );

            // ==================
            // SCORES
            // ==================

            document
                .getElementById(
                    "consistencyScore"
                ).innerText =
                data.consistencyScore;

            document
                .getElementById(
                    "readinessScore"
                ).innerText =
                data.readinessScore;

            document
                .getElementById(
                    "acceptanceRate"
                ).innerText =
                "N/A";

            // ==================
            // LOGOUT
            // ==================

            document
                .getElementById(
                    "logoutBtn"
                )
                .addEventListener(
                    "click",
                    () => {

                        sessionStorage
                            .clear();

                        window.location.href =
                            "login.html";
                    }
                );

        } catch (
            error
        ) {

            console.error(
                error
            );

            alert(
                "Failed to load GFG analysis"
            );
        }
    }
);

function renderTopics(
    topics,
    containerId
) {

    const container =
        document
            .getElementById(
                containerId
            );

    container.innerHTML =
        "";

    topics.forEach(
        topic => {

            container
                .innerHTML += `

            <div class="topic-card">

                <h3>
                    ${topic.topicName}
                </h3>

                <p>
                    Solved:
                    ${topic.solvedCount}
                </p>

                <p>
                    ${topic.reason}
                </p>

                <div class="score">

                    ${topic.score}/100

                </div>

            </div>
            `;
        }
    );
}