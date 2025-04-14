document.addEventListener("DOMContentLoaded", () => {
    const closeButton = document.getElementById("close");
    const dialog = document.getElementById("successModal");

    function openCheck(dialog) {
        if (dialog.open) {
            console.log("Dialog open");
            dialog.close();
            dialog.showModal();
            //close then open to trigger ::backdrop css
        }
    }

    openCheck(dialog);

    // Form cancel button closes the dialog box
    closeButton.addEventListener("click", () => {
        dialog.close();
    });
})
