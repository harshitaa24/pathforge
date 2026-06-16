document.addEventListener(
    "DOMContentLoaded",
    () => {

        const platform =
            sessionStorage.getItem(
                "platform"
            );

        const dashboardLink =
            document.getElementById(
                "dashboardLink"
            );

        const analysisLink =
            document.getElementById(
                "analysisLink"
            );

        const roadmapLink =
            document.getElementById(
                "roadmapLink"
            );

        // ==================
        // GFG USER
        // ==================

        if (
            platform ===
            "GFG"
        ) {

            if (
                dashboardLink
            ) {

                dashboardLink.href =
                    "gfg-dashboard.html";
            }

            if (
                analysisLink
            ) {

                analysisLink.href =
                    "gfg-analysis.html";
            }

            if (
                roadmapLink
            ) {

                roadmapLink.href =
                    "roadmap.html";
            }
        }

        // ==================
        // LEETCODE USER
        // ==================

        else {

            if (
                dashboardLink
            ) {

                dashboardLink.href =
                    "dashboard.html";
            }

            if (
                analysisLink
            ) {

                analysisLink.href =
                    "analysis.html";
            }

            if (
                roadmapLink
            ) {

                roadmapLink.href =
                    "roadmap.html";
            }
        }
    }
);