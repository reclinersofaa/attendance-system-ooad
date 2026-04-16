document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll(".fade-in").forEach(function (el) {
        requestAnimationFrame(function () {
            el.classList.add("ready");
        });
    });

    const startDateInput = document.querySelector("input[name='startDate']");
    const endDateInput = document.querySelector("input[name='endDate']");
    if (startDateInput && endDateInput) {
        startDateInput.addEventListener("change", function () {
            endDateInput.min = startDateInput.value;
            if (endDateInput.value && endDateInput.value < startDateInput.value) {
                endDateInput.value = startDateInput.value;
            }
        });
    }

    document.querySelectorAll("[data-confirm]").forEach(function (btn) {
        btn.addEventListener("click", function (event) {
            const question = btn.getAttribute("data-confirm");
            if (question && !window.confirm(question)) {
                event.preventDefault();
            }
        });
    });
});
