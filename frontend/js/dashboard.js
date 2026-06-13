
document.addEventListener(
    "DOMContentLoaded",
    async () => {

    const email =
        sessionStorage.getItem(
            "email"
        );

    // If user not logged in

    if(!email){

        window.location.href =
            "login.html";

        return;
    }

    try {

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

        console.log(data);

        // PROFILE BADGE

        document.getElementById(
            "badgeName"
        ).innerText =
            data.profileBadge
                .badgeName;

        document.getElementById(
            "badgeDescription"
        ).innerText =
            data.profileBadge
                .description;

        // READINESS

        document.getElementById(
            "readinessScore"
        ).innerText =
            data.readiness
                .readinessScore;

        document.getElementById(
            "readinessStatus"
        ).innerText =
            data.readiness
                .status;

        // CONSISTENCY

        document.getElementById(
            "consistencyScore"
        ).innerText =
            data.consistency
                .consistencyScore;

        document.getElementById(
            "consistencyStatus"
        ).innerText =
            data.consistency
                .status;

        // QUICK STATS

        document.getElementById(
            "totalSolved"
        ).innerText =
            data.leetCodeStats
                .totalSolved;

        document.getElementById(
            "easySolved"
        ).innerText =
            data.leetCodeStats
                .easySolved;

        document.getElementById(
            "mediumSolved"
        ).innerText =
            data.leetCodeStats
                .mediumSolved;

        document.getElementById(
            "hardSolved"
        ).innerText =
            data.leetCodeStats
                .hardSolved;

        document.getElementById(
            "contestRating"
        ).innerText =
            Math.round(
                data.contestStats
                    .contestRating
            );

        document.getElementById(
            "currentStreak"
        ).innerText =
            data.calendar
                .currentStreak;


// PREMIUM DOUGHNUT CHART

new Chart(

    document.getElementById(
        "difficultyChart"
    ),

    {
        type:"doughnut",

        data:{

            labels:[
                "Easy",
                "Medium",
                "Hard"
            ],

            datasets:[{

                data:[
                    data.leetCodeStats.easySolved,
                    data.leetCodeStats.mediumSolved,
                    data.leetCodeStats.hardSolved
                ],

                backgroundColor:[
                    "#8B5CF6",
                    "#A855F7",
                    "#C084FC"
                ],

                borderWidth:0,
                hoverOffset:12
            }]
        },

        options:{

            cutout:"72%",

            plugins:{

                legend:{
                    position:"bottom",

                    labels:{
                        color:"#E5E7EB",
                        padding:25,
                        font:{
                            size:14
                        }
                    }
                }
            }
        }
    }
);

// REAL TOPIC RADAR

const strongTopics =
    data.topicAnalysis
        .strongTopics;

const moderateTopics =
    data.topicAnalysis
        .moderateTopics;

const weakTopics =
    data.topicAnalysis
        .weakTopics;

// Top categories

const labels = [];
const values = [];

// strong topics

strongTopics
    .slice(0,4)
    .forEach(topic => {

    labels.push(
        topic.topicName
    );

    values.push(
        topic.score
    );
});

// moderate topics

moderateTopics
    .slice(0,2)
    .forEach(topic => {

    labels.push(
        topic.topicName
    );

    values.push(
        topic.score
    );
});

// weak topic

if(weakTopics.length > 0){

    labels.push(
        weakTopics[0]
            .topicName
    );

    values.push(
        weakTopics[0]
            .score
    );
}

new Chart(

    document.getElementById(
        "topicChart"
    ),

    {
        type:"radar",

        data:{

            labels:labels,

            datasets:[{

                label:
                    "Skill Coverage",

                data:values,

                backgroundColor:
                    "rgba(139,92,246,0.25)",

                borderColor:
                    "#A855F7",

                borderWidth:3,

                pointBackgroundColor:
                    "#C084FC",

                pointRadius:5
            }]
        },

        options:{

            plugins:{

                legend:{
                    labels:{
                        color:"#E5E7EB"
                    }
                }
            },

            scales:{
                r:{

                    min:0,
                    max:100,

                    ticks:{
                        display:false
                    },

                    angleLines:{
                        color:
                        "rgba(255,255,255,0.1)"
                    },

                    grid:{
                        color:
                        "rgba(255,255,255,0.1)"
                    },

                    pointLabels:{
                        color:"#E5E7EB",
                        font:{
                            size:13
                        }
                    }
                }
            }
        }
    }
);



    } catch(error){

        console.error(error);

        alert(
            "Failed to load dashboard"
        );
    }

    // LOGOUT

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
