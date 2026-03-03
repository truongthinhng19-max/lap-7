// Danh sách email và username đã đăng ký (mô phỏng database)
const registeredEmails = ['test@example.com', 'admin@shopvn.vn'];
const registeredUsernames = ['admin', 'testuser', 'shopvn'];
const validReferralCodes = ['ABC12345', 'XYZ98765', 'WELCOME2024'];

// Validation patterns
const patterns = {
    fullName: /^[a-zA-ZÀÁÂÃÈÉÊÌÍÒÓÔÕÙÚĂĐĨŨƠàáâãèéêìíòóôõùúăđĩũơƯĂẠẢẤẦẨẪẬẮẰẲẴẶẸẺẼỀỀỂẾưăạảấầẩẫậắằẳẵặẹẻẽềềểếỄỆỈỊỌỎỐỒỔỖỘỚỜỞỠỢỤỦỨỪễệỉịọỏốồổỗộớờởỡợụủứừỬỮỰỲỴÝỶỸửữựỳỵỷỹ\s-]{2,50}$/,
    username: /^[a-z][a-z0-9_.]{4,19}$/,
    email: /^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*$/,
    phone: /^0\d{9}$/,
    password: /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]).{8,32}$/,
    referralCode: /^[A-Z0-9]{8}$/,
    birthdate: /^\d{2}\/\d{2}\/\d{4}$/
};

// Validation messages
const messages = {
    fullName: {
        required: 'Vui lòng nhập họ và tên',
        invalid: 'Họ và tên chỉ chứa chữ cái, dấu cách và dấu gạch ngang (2-50 ký tự)'
    },
    username: {
        required: 'Vui lòng nhập tên đăng nhập',
        invalid: 'Tên đăng nhập phải bắt đầu bằng chữ cái, chỉ chứa chữ thường, số, dấu gạch dưới, dấu chấm (5-20 ký tự)',
        exists: 'Tên đăng nhập đã tồn tại'
    },
    email: {
        required: 'Vui lòng nhập email',
        invalid: 'Email không đúng định dạng',
        exists: 'Email đã được đăng ký trong hệ thống'
    },
    phone: {
        required: 'Vui lòng nhập số điện thoại',
        invalid: 'Số điện thoại phải bắt đầu bằng 0 và có 10 chữ số liên tiếp'
    },
    password: {
        required: 'Vui lòng nhập mật khẩu',
        invalid: 'Mật khẩu phải có 8-32 ký tự, bao gồm chữ hoa, chữ thường, số và ký tự đặc biệt'
    },
    confirmPassword: {
        required: 'Vui lòng xác nhận mật khẩu',
        notMatch: 'Mật khẩu xác nhận không khớp'
    },
    birthdate: {
        invalid: 'Ngày sinh phải có định dạng dd/mm/yyyy',
        age: 'Tuổi phải từ 16 đến dưới 100'
    },
    referralCode: {
        invalid: 'Mã giới thiệu phải có 8 ký tự (chữ hoa và số)',
        notFound: 'Mã giới thiệu không tồn tại trong hệ thống'
    },
    agreeTerms: {
        required: 'Bạn phải đồng ý với điều khoản sử dụng'
    }
};

// Get form elements
const form = document.getElementById('registerForm');
const submitBtn = document.getElementById('submitBtn');
const loginBtn = document.getElementById('loginBtn');
const termsModal = document.getElementById('termsModal');
const viewTermsLink = document.getElementById('viewTerms');
const closeModal = document.querySelector('.close');

// Form fields
const fields = {
    fullName: document.getElementById('fullName'),
    username: document.getElementById('username'),
    email: document.getElementById('email'),
    phone: document.getElementById('phone'),
    password: document.getElementById('password'),
    confirmPassword: document.getElementById('confirmPassword'),
    birthdate: document.getElementById('birthdate'),
    referralCode: document.getElementById('referralCode'),
    agreeTerms: document.getElementById('agreeTerms')
};

// Validation state
let validationState = {
    fullName: false,
    username: false,
    email: false,
    phone: false,
    password: false,
    confirmPassword: false,
    birthdate: true, // Not required
    referralCode: true, // Not required
    agreeTerms: false
};

// Show error message
function showError(field, message) {
    const formGroup = field.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');
    errorElement.textContent = message;
    field.classList.add('error');
    field.classList.remove('valid');
}

// Show success
function showSuccess(field) {
    const formGroup = field.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');
    errorElement.textContent = '';
    field.classList.remove('error');
    field.classList.add('valid');
}

// Clear validation
function clearValidation(field) {
    const formGroup = field.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');
    errorElement.textContent = '';
    field.classList.remove('error', 'valid');
}

// Validate full name
function validateFullName() {
    const value = fields.fullName.value.trim();

    if (!value) {
        showError(fields.fullName, messages.fullName.required);
        validationState.fullName = false;
        return false;
    }

    if (!patterns.fullName.test(value)) {
        showError(fields.fullName, messages.fullName.invalid);
        validationState.fullName = false;
        return false;
    }

    showSuccess(fields.fullName);
    validationState.fullName = true;
    return true;
}

// Validate username
function validateUsername() {
    const value = fields.username.value.trim();

    if (!value) {
        showError(fields.username, messages.username.required);
        validationState.username = false;
        return false;
    }

    if (!patterns.username.test(value)) {
        showError(fields.username, messages.username.invalid);
        validationState.username = false;
        return false;
    }

    // Check if username exists (simulated)
    if (registeredUsernames.includes(value.toLowerCase())) {
        showError(fields.username, messages.username.exists);
        validationState.username = false;
        return false;
    }

    showSuccess(fields.username);
    validationState.username = true;
    return true;
}

// Validate email
function validateEmail() {
    const value = fields.email.value.trim();

    if (!value) {
        showError(fields.email, messages.email.required);
        validationState.email = false;
        return false;
    }

    if (!patterns.email.test(value)) {
        showError(fields.email, messages.email.invalid);
        validationState.email = false;
        return false;
    }

    // Check if email exists (simulated)
    if (registeredEmails.includes(value.toLowerCase())) {
        showError(fields.email, messages.email.exists);
        validationState.email = false;
        return false;
    }

    showSuccess(fields.email);
    validationState.email = true;
    return true;
}

// Validate phone
function validatePhone() {
    const value = fields.phone.value.trim();

    if (!value) {
        showError(fields.phone, messages.phone.required);
        validationState.phone = false;
        return false;
    }

    if (!patterns.phone.test(value)) {
        showError(fields.phone, messages.phone.invalid);
        validationState.phone = false;
        return false;
    }

    showSuccess(fields.phone);
    validationState.phone = true;
    return true;
}

// Validate password
function validatePassword() {
    const value = fields.password.value;

    if (!value) {
        showError(fields.password, messages.password.required);
        validationState.password = false;
        return false;
    }

    if (!patterns.password.test(value)) {
        showError(fields.password, messages.password.invalid);
        validationState.password = false;
        return false;
    }

    showSuccess(fields.password);
    validationState.password = true;

    // Re-validate confirm password if it has value
    if (fields.confirmPassword.value) {
        validateConfirmPassword();
    }

    return true;
}

// Validate confirm password
function validateConfirmPassword() {
    const value = fields.confirmPassword.value;
    const passwordValue = fields.password.value;

    if (!value) {
        showError(fields.confirmPassword, messages.confirmPassword.required);
        validationState.confirmPassword = false;
        return false;
    }

    if (value !== passwordValue) {
        showError(fields.confirmPassword, messages.confirmPassword.notMatch);
        validationState.confirmPassword = false;
        return false;
    }

    showSuccess(fields.confirmPassword);
    validationState.confirmPassword = true;
    return true;
}

// Validate birthdate
function validateBirthdate() {
    const value = fields.birthdate.value.trim();

    // Not required
    if (!value) {
        clearValidation(fields.birthdate);
        validationState.birthdate = true;
        return true;
    }

    if (!patterns.birthdate.test(value)) {
        showError(fields.birthdate, messages.birthdate.invalid);
        validationState.birthdate = false;
        return false;
    }

    // Parse date
    const parts = value.split('/');
    const day = parseInt(parts[0], 10);
    const month = parseInt(parts[1], 10);
    const year = parseInt(parts[2], 10);

    // Validate date
    const date = new Date(year, month - 1, day);
    if (date.getDate() !== day || date.getMonth() !== month - 1 || date.getFullYear() !== year) {
        showError(fields.birthdate, messages.birthdate.invalid);
        validationState.birthdate = false;
        return false;
    }

    // Calculate age
    const today = new Date();
    let age = today.getFullYear() - date.getFullYear();
    const monthDiff = today.getMonth() - date.getMonth();
    if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < date.getDate())) {
        age--;
    }

    // Check age range (16 to under 100)
    if (age < 16 || age >= 100) {
        showError(fields.birthdate, messages.birthdate.age);
        validationState.birthdate = false;
        return false;
    }

    showSuccess(fields.birthdate);
    validationState.birthdate = true;
    return true;
}

// Validate referral code
function validateReferralCode() {
    const value = fields.referralCode.value.trim();

    // Not required
    if (!value) {
        clearValidation(fields.referralCode);
        validationState.referralCode = true;
        return true;
    }

    if (!patterns.referralCode.test(value)) {
        showError(fields.referralCode, messages.referralCode.invalid);
        validationState.referralCode = false;
        return false;
    }

    // Check if referral code exists (simulated)
    if (!validReferralCodes.includes(value.toUpperCase())) {
        showError(fields.referralCode, messages.referralCode.notFound);
        validationState.referralCode = false;
        return false;
    }

    showSuccess(fields.referralCode);
    validationState.referralCode = true;
    return true;
}

// Validate agree terms
function validateAgreeTerms() {
    const formGroup = fields.agreeTerms.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');

    if (!fields.agreeTerms.checked) {
        errorElement.textContent = messages.agreeTerms.required;
        validationState.agreeTerms = false;
        return false;
    }

    errorElement.textContent = '';
    validationState.agreeTerms = true;
    return true;
}

// Update submit button state
function updateSubmitButton() {
    const isValid = Object.values(validationState).every(state => state === true);
    submitBtn.disabled = !isValid;
}

// Add event listeners for real-time validation
fields.fullName.addEventListener('blur', () => {
    validateFullName();
    updateSubmitButton();
});

fields.username.addEventListener('blur', () => {
    validateUsername();
    updateSubmitButton();
});

fields.email.addEventListener('blur', () => {
    validateEmail();
    updateSubmitButton();
});

fields.phone.addEventListener('blur', () => {
    validatePhone();
    updateSubmitButton();
});

fields.password.addEventListener('blur', () => {
    validatePassword();
    updateSubmitButton();
});

fields.password.addEventListener('input', () => {
    if (fields.confirmPassword.value) {
        validateConfirmPassword();
        updateSubmitButton();
    }
});

fields.confirmPassword.addEventListener('blur', () => {
    validateConfirmPassword();
    updateSubmitButton();
});

fields.birthdate.addEventListener('blur', () => {
    validateBirthdate();
    updateSubmitButton();
});

fields.referralCode.addEventListener('blur', () => {
    validateReferralCode();
    updateSubmitButton();
});

// Convert referral code to uppercase on input
fields.referralCode.addEventListener('input', (e) => {
    e.target.value = e.target.value.toUpperCase();
});

fields.agreeTerms.addEventListener('change', () => {
    validateAgreeTerms();
    updateSubmitButton();
});

// Format birthdate input
fields.birthdate.addEventListener('input', (e) => {
    let value = e.target.value.replace(/\D/g, '');

    if (value.length >= 2) {
        value = value.slice(0, 2) + '/' + value.slice(2);
    }
    if (value.length >= 5) {
        value = value.slice(0, 5) + '/' + value.slice(5, 9);
    }

    e.target.value = value;
});

// Form submit
form.addEventListener('submit', (e) => {
    e.preventDefault();

    // Validate all fields
    const isFullNameValid = validateFullName();
    const isUsernameValid = validateUsername();
    const isEmailValid = validateEmail();
    const isPhoneValid = validatePhone();
    const isPasswordValid = validatePassword();
    const isConfirmPasswordValid = validateConfirmPassword();
    const isBirthdateValid = validateBirthdate();
    const isReferralCodeValid = validateReferralCode();
    const isAgreeTermsValid = validateAgreeTerms();

    updateSubmitButton();

    if (Object.values(validationState).every(state => state === true)) {
        // Form is valid
        const formData = {
            fullName: fields.fullName.value.trim(),
            username: fields.username.value.trim(),
            email: fields.email.value.trim(),
            phone: fields.phone.value.trim(),
            password: fields.password.value,
            birthdate: fields.birthdate.value.trim(),
            gender: document.querySelector('input[name="gender"]:checked')?.value || null,
            referralCode: fields.referralCode.value.trim().toUpperCase() || null
        };

        console.log('Form submitted successfully!', formData);
        alert('Đăng ký thành công!\n\nThông tin đã được lưu. Kiểm tra console để xem dữ liệu.');

        // In production, send data to server
        // fetch('/api/register', { method: 'POST', body: JSON.stringify(formData) })
    } else {
        // Scroll to first error
        const firstError = form.querySelector('.error');
        if (firstError) {
            firstError.scrollIntoView({ behavior: 'smooth', block: 'center' });
            firstError.focus();
        }
    }
});

// Login button
loginBtn.addEventListener('click', () => {
    // Redirect to login page
    alert('Chuyển đến trang đăng nhập...');
    // window.location.href = '/login';
});

// Terms modal
viewTermsLink.addEventListener('click', (e) => {
    e.preventDefault();
    termsModal.style.display = 'block';
});

closeModal.addEventListener('click', () => {
    termsModal.style.display = 'none';
});

window.addEventListener('click', (e) => {
    if (e.target === termsModal) {
        termsModal.style.display = 'none';
    }
});

// Initial button state
updateSubmitButton();
