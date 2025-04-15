document.addEventListener("DOMContentLoaded", () => {
    const closeButton = document.getElementById("close");
    const cancelButton = document.getElementById("cancel");
    const successDialog = document.getElementById("successModal");
    const questionDialog = document.getElementById("questionModal");

    function openCheck(dialog) {
        if (dialog.open) {
            dialog.close();
            dialog.showModal();
            //close then open to trigger ::backdrop css
        }
    }

    if(successDialog !== null) openCheck(successDialog);
    if(questionDialog !== null) openCheck(questionDialog);

    // Form cancel button closes the dialog box
    if(closeButton !== null) closeButton.addEventListener("click", () => {
        successDialog.close();
    });

    // Form cancel button closes the dialog box
    if(cancelButton !== null) cancelButton.addEventListener("click", () => {
        questionDialog.close();
    });
})
