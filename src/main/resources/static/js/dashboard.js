document.addEventListener("DOMContentLoaded", function () {
  const canvas = document.getElementById("demandChart");
  if (!canvas || typeof Chart === "undefined") return;
  new Chart(canvas, {
    type: "line",
    data: {
      labels: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
      datasets: [{
        label: "Illustrative demand (units)",
        data: [28, 34, 31, 42, 48, 45, 56],
        borderColor: "#087f8c",
        backgroundColor: "rgba(8,127,140,.12)",
        fill: true,
        tension: .35
      }]
    },
    options: { responsive: true, plugins: { legend: { display: true } }, scales: { y: { beginAtZero: true } } }
  });
});
