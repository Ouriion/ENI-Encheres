
function toggleCheckbox() {
    const radioButtonVentes = document.getElementById('venteRadio');
    if (radioButtonVentes !== null) {
        const checkboxVentes1 = document.getElementById('mesVentesEnCoursCheck');
        const checkboxVentes2 = document.getElementById('mesVentesNonDebuteesCheck');
        const checkboxVentes3 = document.getElementById('mesVentesTermineesCheck');
        checkboxVentes1.disabled = !radioButtonVentes.checked;
        checkboxVentes2.disabled = !radioButtonVentes.checked;
        checkboxVentes3.disabled = !radioButtonVentes.checked;

        const radioButtonAchats = document.getElementById('achatRadio');
        const checkboxAchats1 = document.getElementById('encheresRemporteesCheck');
        const checkboxAchats2 = document.getElementById('encheresEnCoursCheck');
        const checkboxAchats3 = document.getElementById('encheresOuvertesCheck');
        checkboxAchats1.disabled = !radioButtonAchats.checked;
        checkboxAchats2.disabled = !radioButtonAchats.checked;
        checkboxAchats3.disabled = !radioButtonAchats.checked;
    }
}

// Initial call to set the checkbox state based on the current state of the radio button
toggleCheckbox();
