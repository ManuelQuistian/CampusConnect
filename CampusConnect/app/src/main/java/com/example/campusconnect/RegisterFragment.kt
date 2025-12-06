package com.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import com.google.android.material.textfield.TextInputEditText

class RegisterFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var etConfirmPassword: TextInputEditText

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Usamos el layout de registro que ya hemos diseñado
        val view = inflater.inflate(R.layout.fragment_register, container, false)

        // Inicializar Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Obtener referencias de la UI
        etEmail = view.findViewById(R.id.et_email_register)
        etPassword = view.findViewById(R.id.et_password_register)
        etConfirmPassword = view.findViewById(R.id.et_confirm_password_register)
        val btnRegister = view.findViewById<View>(R.id.btn_register)
        val tvLoginLink = view.findViewById<View>(R.id.tv_login_link)

        // Configurar Listeners
        btnRegister.setOnClickListener { registerUser() }
        tvLoginLink.setOnClickListener { navigateToLogin() }

        return view
    }

    /**
     * Valida los campos y realiza el registro del usuario en Firebase.
     */
    private fun registerUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()
        val mainActivity = activity as? MainActivity

        // 1. Validar que los campos no estén vacíos
        if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            mainActivity?.showToast("Todos los campos son obligatorios.")
            return
        }

        // 2. Validar que las contraseñas coincidan
        if (password != confirmPassword) {
            mainActivity?.showToast("Las contraseñas no coinciden.")
            return
        }

        // 3. Validar longitud mínima de contraseña (Firebase requiere al menos 6 caracteres)
        if (password.length < 6) {
            mainActivity?.showToast("La contraseña debe tener al menos 6 caracteres.")
            return
        }

        // 4. Crear el usuario en Firebase
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful) {
                    mainActivity?.showToast("¡Registro exitoso! Sesión iniciada.")
                    // Navegar al menú principal tras el registro exitoso
                    mainActivity?.replaceFragment(MenuFragment())
                } else {
                    // Mostrar error de Firebase (ej. 'Email ya en uso' o 'Formato de email inválido')
                    val errorMessage = task.exception?.message ?: "Error desconocido en el registro."
                    mainActivity?.showToast("Fallo en el registro: $errorMessage")
                }
            }
    }

    /**
     * Navega de vuelta al LoginFragment.
     */
    private fun navigateToLogin() {
        (activity as? MainActivity)?.replaceFragment(LoginFragment())
    }
}