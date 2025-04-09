function toggleCheckbox() {
    var radioButtonVentes = document.getElementById('venteRadio');
    var checkboxVentes1 = document.getElementById('mesVentesEnCoursCheck');
    var checkboxVentes2 = document.getElementById('mesVentesNonDebuteesCheck');
    var checkboxVentes3 = document.getElementById('mesVentesTermineesCheck');
    checkboxVentes1.disabled = !radioButtonVentes.checked;
    checkboxVentes2.disabled = !radioButtonVentes.checked;
    checkboxVentes3.disabled = !radioButtonVentes.checked;

    var radioButtonAchats = document.getElementById('achatRadio');
    var checkboxAchats1 = document.getElementById('encheresRemporteesCheck');
    var checkboxAchats2 = document.getElementById('encheresEnCoursCheck');
    var checkboxAchats3 = document.getElementById('encheresOuvertesCheck');
    checkboxAchats1.disabled = !radioButtonAchats.checked;
    checkboxAchats2.disabled = !radioButtonAchats.checked;
    checkboxAchats3.disabled = !radioButtonAchats.checked;
}

// Initial call to set the checkbox state based on the current state of the radio button
toggleCheckbox();