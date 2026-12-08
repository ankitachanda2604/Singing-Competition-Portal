/**
 * Singing Competition Registration Portal - Client-Side Validation
 *
 * Handles form validation, DOM manipulation, error highlighting,
 * and resilient client-server submission.
 */

// Initial seed data to support instant offline and Live Server testing
const SEED_PARTICIPANTS = [
    { registrationId: 'SC001', name: 'Ankita Chanda', age: 21, gender: 'Female', email: 'ankita.chanda@college.edu', phone: '9876543210', address: 'Kolkata, West Bengal', category: 'Classical', experience: 'Advanced', language: 'Bengali / Hindi', songType: 'Raga Bhairavi Classical', registrationTime: '2026-10-01 10:30 AM' },
    { registrationId: 'SC002', name: 'Rahul Sharma', age: 23, gender: 'Male', email: 'rahul.sharma@example.com', phone: '9812345678', address: 'New Delhi, India', category: 'Solo', experience: 'Intermediate', language: 'Hindi', songType: 'Bollywood Melody', registrationTime: '2026-10-02 02:15 PM' },
    { registrationId: 'SC003', name: 'Priya Patel', age: 19, gender: 'Female', email: 'priya.patel@example.com', phone: '9765432190', address: 'Ahmedabad, Gujarat', category: 'Western', experience: 'Advanced', language: 'English', songType: 'Acoustic Pop Vocal', registrationTime: '2026-10-03 11:45 AM' },
    { registrationId: 'SC004', name: 'Vikram Sen', age: 22, gender: 'Male', email: 'vikram.sen@example.com', phone: '9654321098', address: 'Guwahati, Assam', category: 'Folk', experience: 'Intermediate', language: 'Assamese / Hindi', songType: 'Bihu & Traditional Folk', registrationTime: '2026-10-04 04:00 PM' },
    { registrationId: 'SC005', name: 'Aarav & Meera', age: 20, gender: 'Other', email: 'aarav.duet@example.com', phone: '9543210987', address: 'Mumbai, Maharashtra', category: 'Duet', experience: 'Advanced', language: 'Hindi / English', songType: 'Harmonic Duet Medley', registrationTime: '2026-10-05 01:20 PM' }
];

// Helper: Retrieve all stored participants
function getStoredParticipants() {
    const raw = localStorage.getItem('singingParticipants');
    if (raw) {
        try {
            return JSON.parse(raw);
        } catch (e) {
            return SEED_PARTICIPANTS;
        }
    }
    localStorage.setItem('singingParticipants', JSON.stringify(SEED_PARTICIPANTS));
    return SEED_PARTICIPANTS;
}

// Function called on form submission (onsubmit="return validateForm(event)")
function validateForm(event) {
    let isValid = true;
    const errors = [];

    // 1. Get Form Field Elements
    const nameInput = document.getElementById("name");
    const ageInput = document.getElementById("age");
    const emailInput = document.getElementById("email");
    const phoneInput = document.getElementById("phone");
    const categoryInput = document.getElementById("category");
    const languageInput = document.getElementById("language");
    const songTypeInput = document.getElementById("songType");
    const addressInput = document.getElementById("address");
    const experienceInput = document.getElementById("experience");
    const genderChecked = document.querySelector('input[name="gender"]:checked');

    // Clear previous error states
    clearErrors();

    // 2. Validate Full Name
    if (!nameInput.value || nameInput.value.trim().length < 2) {
        showFieldError(nameInput, "name-error", "Full Name is required (minimum 2 characters).");
        errors.push("Full Name must be at least 2 characters long.");
        isValid = false;
    }

    // 3. Validate Age (Must be a number between 5 and 100)
    const ageVal = parseInt(ageInput.value, 10);
    if (!ageInput.value || isNaN(ageVal) || ageVal < 5 || ageVal > 100) {
        showFieldError(ageInput, "age-error", "Please enter a valid age between 5 and 100 years.");
        errors.push("Age must be between 5 and 100 years.");
        isValid = false;
    }

    // 4. Validate Email Address (Standard Email Regex)
    const emailRegex = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
    if (!emailInput.value || !emailRegex.test(emailInput.value.trim())) {
        showFieldError(emailInput, "email-error", "Please provide a valid email format (e.g., student@example.com).");
        errors.push("A valid email address is required.");
        isValid = false;
    }

    // 5. Validate Phone Number (10 digits)
    const cleanPhone = phoneInput.value.replace(/[^0-9]/g, "");
    if (!phoneInput.value || cleanPhone.length !== 10) {
        showFieldError(phoneInput, "phone-error", "Phone number must be exactly 10 digits.");
        errors.push("Phone number must contain exactly 10 numeric digits.");
        isValid = false;
    }

    // 6. Validate Category Selection
    if (!categoryInput.value || categoryInput.value === "select" || categoryInput.value === "") {
        showFieldError(categoryInput, "category-error", "Please select a valid singing category.");
        errors.push("Please select a competition singing category.");
        isValid = false;
    }

    // 7. Validate Preferred Language
    if (!languageInput.value || languageInput.value.trim().length === 0) {
        showFieldError(languageInput, "language-error", "Please specify performance language.");
        errors.push("Preferred performance language is required.");
        isValid = false;
    }

    // 8. Validate Song Type / Style
    if (!songTypeInput.value || songTypeInput.value.trim().length === 0) {
        showFieldError(songTypeInput, "songType-error", "Please specify song genre or track title.");
        errors.push("Song genre or track title is required.");
        isValid = false;
    }

    // 9. Display Error Summary or Allow Submission
    const errorSummary = document.getElementById("error-summary");
    const errorList = document.getElementById("error-list");

    if (!isValid) {
        if (errorSummary && errorList) {
            errorList.innerHTML = "";
            errors.forEach(function (err) {
                const li = document.createElement("li");
                li.textContent = err;
                errorList.appendChild(li);
            });
            errorSummary.style.display = "block";
            errorSummary.scrollIntoView({ behavior: "smooth", block: "start" });
        }
        return false; // Prevent form submission
    }

    // 10. Generate sequential Registration ID (SC001, SC002...)
    const participants = getStoredParticipants();
    const nextSeq = participants.length + 1;
    const formattedId = "SC" + String(nextSeq).padStart(3, "0");

    const newParticipant = {
        registrationId: formattedId,
        name: nameInput.value.trim(),
        age: ageVal,
        gender: genderChecked ? genderChecked.value : "Female",
        email: emailInput.value.trim(),
        phone: cleanPhone,
        address: addressInput && addressInput.value.trim() ? addressInput.value.trim() : "Not specified",
        category: categoryInput.value,
        experience: experienceInput ? experienceInput.value : "Intermediate",
        language: languageInput.value.trim(),
        songType: songTypeInput.value.trim(),
        registrationTime: new Date().toLocaleDateString() + " " + new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
    };

    // Save into localStorage
    participants.unshift(newParticipant);
    localStorage.setItem("singingParticipants", JSON.stringify(participants));
    sessionStorage.setItem("lastParticipant", JSON.stringify(newParticipant));

    // 11. Environment Detection:
    // If running in a static web server environment (VS Code Live Server on port 5500/5501, or file:// protocol),
    // standard POST action causes HTTP 405 Method Not Allowed because static servers cannot process POST.
    // In that case, smoothly transition to confirmation.html to show confirmation.
    // When running on Apache Tomcat (where the Java servlet engine runs on port 8080), allow standard HTTP POST to /register.
    const isTomcat = window.location.port === "8080" || window.location.pathname.includes("/SingingCompetition");

    if (!isTomcat) {
        const ev = event || window.event;
        if (ev && ev.preventDefault) {
            ev.preventDefault();
        }
        window.location.href = "confirmation.html";
        return false;
    }

    // Tomcat running: continue with HTTP POST to RegistrationServlet
    return true;
}

// Helper: Show error on input field and matching hint
function showFieldError(inputEl, hintId, message) {
    if (inputEl) {
        inputEl.classList.add("input-error");
    }
    const hint = document.getElementById(hintId);
    if (hint) {
        hint.textContent = message;
        hint.classList.add("visible");
    }
}

// Helper: Reset all validation feedback
function clearErrors() {
    const errorInputs = document.querySelectorAll(".form-control");
    errorInputs.forEach(function (el) {
        el.classList.remove("input-error");
    });

    const errorHints = document.querySelectorAll(".error-hint");
    errorHints.forEach(function (el) {
        el.textContent = "";
        el.classList.remove("visible");
    });

    const errorSummary = document.getElementById("error-summary");
    if (errorSummary) {
        errorSummary.style.display = "none";
    }
}

// Reset button handler to clear both form and error hints
function handleFormReset() {
    clearErrors();
    const nameInput = document.getElementById("name");
    if (nameInput) {
        nameInput.focus();
    }
}
