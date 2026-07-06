
let currentResumeId = null;
async function uploadResume() {

    const file =
        document.getElementById(
            "resumeFile")
            .files[0];

    const formData =
        new FormData();

    formData.append(
        "file",
        file);

    const response =
        await fetch(
            "/api/resume/upload",
            {
                method: "POST",
                body: formData
            });

    const data =
        await response.json();
		
	currentResumeId = data.resumeId;

    document.getElementById(
        "score")
        .innerText =
        data.score;

    document.getElementById(
        "skills")
        .innerText =
        data.skills;

    document.getElementById(
        "education")
        .innerText =
        data.education;

    document.getElementById(
        "aiAnalysis")
        .innerText =
        data.aiAnalysis;
}

function showDashboard(data){

document.getElementById("dashboard").innerHTML = `

<div class="row mt-4">

<div class="col-md-6">
<div class="stat-card">

<h3>${data.score}</h3>
<p>Resume Score</p>

</div>
</div>

<div class="col-md-6">
<div class="stat-card">

<h3>${data.skills.length}</h3>
<p>Skills Found</p>

</div>
</div>

</div>

<div class="card section-card p-3">

<h4>Education</h4>

<p>${data.education}</p>

</div>

<div class="card section-card p-3">

<h4>Skills</h4>

<p>${data.skills}</p>

</div>

<div class="card section-card p-3">

<h4>Experience</h4>

<p>${data.experience}</p>

</div>

<div class="card section-card p-3">

<h4>AI Suggestions</h4>

<p>${data.aiAnalysis}</p>

</div>

<div class="card section-card p-3">

<h4>Premium Features</h4>

<button
class="btn btn-success me-2">

Upgrade Resume

</button>

<button
class="btn btn-dark">

Download Resume

</button>

</div>

`;
}


function displayResult(data){

    document.getElementById("result").innerHTML =
    `
    <div class="card p-4 shadow result-card">

        <h3>Resume Analysis</h3>

        <p>
            <b>Score:</b>
            ${data.score}
        </p>

        <p>
            <b>Experience:</b>
            ${data.experience}
        </p>

        <p>
            <b>Skills:</b>
            ${data.skills}
        </p>

        <p>
            <b>Education:</b>
            ${data.education}
        </p>

    </div>
    `;
}



async function loadDashboard() {

    const response =
        await fetch(
            "/api/dashboard/stats");

    const data =
        await response.json();

    document.getElementById(
        "totalResumes")
        .innerText =
        data.totalResumes;

    document.getElementById(
        "averageScore")
        .innerText =
        data.averageScore;

    document.getElementById(
        "highestScore")
        .innerText =
        data.highestScore;
}

loadDashboard();

async function payNow() {

    const response =
        await fetch(
            "/api/payment/create-order/"
            + currentResumeId,
            {
                method: "POST"
            });

    const order =
        await response.json();

    const options = {

        key: rzp_test_T5LYlf7zIrU6hT,

        amount: order.amount,

        currency: order.currency,

        name: "AI Resume Analyzer",

        description:
            "Premium Resume Upgrade",

        order_id: order.orderId,

        handler: async function (
                response) {

            await fetch(
                "/api/payment/verify"
                + "?resumeId="
                + currentResumeId
                + "&paymentId="
                + response.razorpay_payment_id,
                {
                    method: "POST"
                });
			document.getElementById(
				
				
				"premiumStatus")
				 .innerText =
				 "Premium Activated";

            alert(
                "Payment Successful");
			await fetch(
		        "/api/premium/"
		        + currentResumeId,
		        {
		            method: "POST"
		        });

		    window.location =
		        "/api/premium/download/"
		        + currentResumeId;

        }
    };

    const razorpay =
            new Razorpay(options);

    razorpay.open();
}

function downloadResume() {

    if (currentResumeId == null) {
        alert("Upload resume first.");
        return;
    }

    window.location =
        "/api/premium/download/"
        + currentResumeId;
}

async function generatePremiumResume() {

    await fetch(
        "/api/premium/"
        + currentResumeId,
        {
            method: "POST"
        });

    alert(
        "Premium Resume Generated!");
}				