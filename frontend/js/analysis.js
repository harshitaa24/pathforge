
document.addEventListener(
    "DOMContentLoaded",
    async () => {

    const email =
        sessionStorage.getItem(
            "email"
        );

    if(!email){

        window.location.href =
            "login.html";

        return;
    }

    const response =
        await fetch(
            "http://localhost:8080/analytics/dashboard",
            {
                method:"POST",

                headers:{
                    "Content-Type":
                        "application/json"
                },

                body:JSON.stringify({
                    email:email
                })
            }
        );

    const data =
        await response.json();

    renderTopics(
        data.topicAnalysis
            .weakTopics,
        "weakTopics"
    );

    renderTopics(
        data.topicAnalysis
            .moderateTopics,
        "moderateTopics"
    );

    renderTopics(
        data.topicAnalysis
            .strongTopics,
        "strongTopics"
    );

    document.getElementById(
        "acceptanceRate"
    ).innerText =
        data.leetCodeStats
            .acceptanceRate + "%";

    document.getElementById(
        "consistencyScore"
    ).innerText =
        data.consistency
            .consistencyScore;

    document.getElementById(
        "readinessScore"
    ).innerText =
        data.readiness
            .readinessScore;

    document.getElementById(
        "logoutBtn"
    ).addEventListener(
        "click",
        () => {

        sessionStorage.clear();

        window.location.href =
            "login.html";
    });

});

function renderTopics(
        topics,
        containerId){

    const container =
        document.getElementById(
            containerId
        );

    container.innerHTML = "";

    topics.forEach(topic => {

        container.innerHTML += `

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
    });
}
