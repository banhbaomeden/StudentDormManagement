/* ==========================================
   2. FORM VALIDATION (Dùng chung cho Add/Edit Student)
   ========================================== */
function validateInput(inputId, errorId, requiredLength) {
    const input = document.getElementById(inputId);
    const errorText = document.getElementById(errorId);

    if (!input || !errorText) return;

    input.addEventListener('input', function () {
        this.value = this.value.replace(/[^0-9]/g, '');
        if (this.value.length !== requiredLength && this.value.length > 0) {
            this.classList.add('input-error');
            errorText.style.display = 'block';
        } else {
            this.classList.remove('input-error');
            errorText.style.display = 'none';
        }
    });
}

document.addEventListener("DOMContentLoaded", function () {
    // Kích hoạt bắt lỗi nếu trang hiện tại có thẻ input cccd
    const cccdInput = document.getElementById('cccd');
    if (cccdInput) {
        validateInput('cccd', 'cccdError', 12);
        validateInput('phone', 'phoneError', 10);
        const dobInput = document.getElementById('dob');
        if (dobInput) {
            // Lấy ngày hôm nay theo format YYYY-MM-DD
            const today = new Date().toISOString().split("T")[0];
            dobInput.setAttribute('max', today);
        }
    }

    // Xử lý submit cho form ADD
    const addForm = document.getElementById('addForm');
    if (addForm) {
        addForm.addEventListener('submit', function (e) {
            const cccdLen = document.getElementById('cccd').value.length;
            const phoneLen = document.getElementById('phone').value.length;
            if (cccdLen !== 12 || phoneLen !== 10) {
                e.preventDefault();
                alert("Please double check your Citizen Identification Number (12 digits) and Phone Number (10 digits)!");
            }
        });
    }

    // Xử lý submit cho form EDIT
    const editForm = document.getElementById('editForm');
    if (editForm) {
        editForm.addEventListener('submit', function (e) {
            const cccdLen = document.getElementById('cccd').value.length;
            const phoneLen = document.getElementById('phone').value.length;
            if (cccdLen !== 12 || phoneLen !== 10) {
                e.preventDefault();
                alert("Please double check your Citizen Identification Number (12 digits) and Phone Number (10 digits)!");
            }
        });
    }
});

/* ==========================================
   3. BILL CREATE LOGIC (Dùng cho Create Bill)
   ========================================== */
document.addEventListener("DOMContentLoaded", function () {
    const monthInput = document.getElementById("monthInput");
    const yearInput = document.getElementById("yearInput");
    const roomSelect = document.getElementById("roomSelect");
    const baseUrlInput = document.getElementById("baseUrl");

    if (monthInput && yearInput && roomSelect && baseUrlInput) {
        const currentDate = new Date();
        const currentMonth = currentDate.getMonth() + 1;
        const currentYear = currentDate.getFullYear();
        const baseUrl = baseUrlInput.value;

        function validateAndReload() {
            let m = parseInt(monthInput.value) || currentMonth;
            let y = parseInt(yearInput.value) || currentYear;
            let r = roomSelect.value;

            if (y < 2020) y = 2020;
            if (y > currentYear) y = currentYear;

            if (y === currentYear && m > currentMonth) {
                m = currentMonth;
            } else {
                if (m < 1) m = 12;
                if (m > 12) m = 1;
            }

            monthInput.value = m;
            yearInput.value = y;

            // FIX LỖI: Nếu chưa chọn phòng (r == "0") thì CHỈ ĐỔI SỐ trên giao diện, KHÔNG reload server
            if (r === "0") {
                return;
            }

            // Dùng setTimeout cực ngắn để thả giao diện ra trước khi reload
            setTimeout(function () {
                window.location.href = baseUrl + "?roomId=" + r + "&month=" + m + "&year=" + y;
            }, 50);
        }

        // FIX LỖI: Dùng 'change' thay vì 'input'.
        // 'change' chỉ kích hoạt khi người dùng gõ xong và click ra ngoài, hoặc bấm mũi tên xong.
        monthInput.addEventListener("change", validateAndReload);
        yearInput.addEventListener("change", validateAndReload);
        roomSelect.addEventListener("change", validateAndReload);
    }
});