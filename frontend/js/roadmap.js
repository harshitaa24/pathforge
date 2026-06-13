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

    try {

        const response =
            await fetch(
                "http://localhost:8080/recommendation/generate",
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

        const roadmap =
            await response.json();

        const container =
            document.getElementById(
                "roadmapContainer"
            );

        roadmap.forEach(phase => {

            let resourcesHtml = "";

            phase.resources
                .forEach(resource => {

                resourcesHtml += `

                <a class="resource-link"
                   href="${resource.url}"
                   target="_blank">

                   → ${resource.title}

                </a>
                `;
            });

            container.innerHTML += `

            <div class="phase-card">

                <div class="phase">
                    📍 ${phase.phase}
                </div>

                <div class="topic">
                    ${phase.topic}
                </div>

                <div class="goal-box">

                    <h4>
                        🎯 Goal
                    </h4>

                    <p>
                        ${phase.goal}
                    </p>

                </div>

                <div class="why-box">

                    <h4>
                        🤔 Why?
                    </h4>

                    <p>
                        ${phase.why}
                    </p>

                </div>

                <div class="resource-box">

                    <h4>
                        📚 Resources
                    </h4>

                    ${resourcesHtml}

                </div>

            </div>
            `;
        });

    } catch(error){

        console.error(error);

        alert(
            "Failed to load roadmap"
        );
    }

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