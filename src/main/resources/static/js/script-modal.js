document.addEventListener("DOMContentLoaded", () => {
    const closeButton = document.getElementById("close");
    let dialog = document.getElementById("successModal");

    if(dialog === null){
        dialog = document.getElementById("questionModal");
    }

    function openCheck(dialog) {
        if (dialog.open) {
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
