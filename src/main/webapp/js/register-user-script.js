(function () {
    const form = document.getElementById('registerForm');
    const toggle = document.getElementById('togglePass');
    const pwd = document.getElementById('password');
    const msg = document.getElementById('msg');
    const resetBtn = document.getElementById('resetBtn');

    toggle.addEventListener('click', () => {
        const isHidden = pwd.type === 'password';
        pwd.type = isHidden ? 'text' : 'password';
        toggle.setAttribute('aria-pressed', String(isHidden));
        toggle.textContent = isHidden ? '🙈' : '👁️';
    });

    resetBtn.addEventListener('click', () => {
        form.reset();
        msg.textContent = '';
        msg.className = '';
    });

    form.addEventListener('submit', (e) => {
        e.preventDefault();
        msg.textContent = '';
        msg.className = '';

        if (!form.checkValidity()) {
            form.reportValidity();
            msg.textContent = 'Corrige los campos marcados.';
            msg.className = 'error';
            return;
        }

        // Validación adicional: edad mínima (ej. 13 años)
        const birth = document.getElementById('birthDate').value;
        if (birth) {
            const diff = Date.now() - new Date(birth).getTime();
            const age = new Date(diff).getUTCFullYear() - 1970;
            if (age < 13) {
                msg.textContent = 'Debes tener al menos 13 años.';
                msg.className = 'error';
                return;
            }
        }

        const data = new FormData(form);
        const obj = Object.fromEntries(data.entries());
        console.log('Enviando datos de registro:', obj);

        msg.textContent = '¡Registro completado con éxito! (simulado)';
        msg.className = 'success';

        // form.reset();
    });
})();