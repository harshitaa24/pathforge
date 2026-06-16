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
                        method: "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body: JSON.stringify({
                            email: email
                        })
                    }
                );

            const data =
                await response.json();

            console.log(data);

            // ==================
            // STATS CARDS
            // ==================

            document
                .getElementById(
                    "totalSolved"
                ).innerText =
                data.total;

            document
                .getElementById(
                    "easySolved"
                ).innerText =
                data.easy;

            document
                .getElementById(
                    "mediumSolved"
                ).innerText =
                data.medium;

            document
                .getElementById(
                    "hardSolved"
                ).innerText =
                data.hard;

            document
                .getElementById(
                    "primaryLanguage"
                ).innerText =
                data.primaryLanguage;

            document
                .getElementById(
                    "currentStreak"
                ).innerText =
                data.currentStreak;

            // ==================
            // DIFFICULTY CHART
            // ==================

            const difficultyCtx =
                document
                    .getElementById(
                        "difficultyChart"
                    );

            new Chart(
                difficultyCtx,
                {
                    type:
                        "doughnut",

                    data: {

                        labels: [
                            "Easy",
                            "Medium",
                            "Hard"
                        ],

                        datasets: [
                            {
                                data: [
                                    data.easy,
                                    data.medium,
                                    data.hard
                                ]
                            }
                        ]
                    }
                }
            );

            // ==================
            // TOPIC COVERAGE
            // ==================

            const allowedTopics = [

                "Arrays",
                "Strings",
                "Linked List",
                "Binary Trees",
                "Binary Search Trees",
                "Graphs",
                "Dynamic Programming",
                "Recursion",
                "Stack and Queues",
                "Binary Search",
                "Greedy",
                "Heap",
                "Trie",
                "Backtracking"
            ];

            const filteredTopics =
                data.topicStats.filter(
                    topic =>

                        allowedTopics.includes(
                            topic.topic
                        )
                );

            const topicLabels =
                filteredTopics.map(
                    topic =>
                        topic.topic
                );

            const topicData =
                filteredTopics.map(
                    topic =>
                        topic.solvedCount
                );

            const topicCtx =
                document
                    .getElementById(
                        "topicChart"
                    );

            new Chart(
    topicCtx,
    {
        type: "radar",

        data: {

            labels:
                topicLabels,

            datasets: [
                {
                    label:
                        "Skill Coverage",

                    data:
                        topicData,

                    fill:
                        true,

                    tension:
                        0.3,

                    pointRadius:
                        5,

                    borderWidth:
                        3
                }
            ]
        },

        options: {

            responsive:
                true,

            maintainAspectRatio:
                false,

            plugins: {

                legend: {
                    labels: {
                        font: {
                            size: 14
                        }
                    }
                }
            },

            scales: {

                r: {

                    beginAtZero:
                        true,

                    suggestedMax:
                        Math.max(
                            ...topicData
                        ) + 5,

                    ticks: {
                        color:
                        "white",

                        display:
                            false
                    },

                    pointLabels: {
                        color:
                        "white",

                        font: {
                            size: 14
                        }
                    },

                    grid: {

                        circular:
                            true,

                        color:
        "rgba(255,255,255,0.25)"
                    }
                }
            }
        }
    }
);

        } catch (error) {

            console.error(
                error
            );

            alert(
                "Failed to load GFG data"
            );
        }

    }
);