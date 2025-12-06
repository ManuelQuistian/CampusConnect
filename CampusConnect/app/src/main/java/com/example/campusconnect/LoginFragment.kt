package com.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView

class LoginFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        // Inicializar Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Obtener referencias de la UI
        etEmail = view.findViewById(R.id.et_email_login)
        etPassword = view.findViewById(R.id.et_password_login)
        val btnLogin = view.findViewById<View>(R.id.btn_login)
        // Referencia al nuevo enlace de registro
        val tvRegisterLink = view.findViewById<TextView>(R.id.tv_register_link)

        // Configurar Listeners
        btnLogin.setOnClickListener { loginUser() }

        // --- NAVEGACIÓN A REGISTRO ---
        tvRegisterLink.setOnClickListener {
            navigateToRegister()
        }

        return view
    }

    /**
     * Valida los campos e intenta iniciar sesión del usuario en Firebase.
     */
    private fun loginUser() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val mainActivity = activity as? MainActivity

        if (email.isEmpty() || password.isEmpty()) {
            mainActivity?.showToast("El correo y la contraseña son obligatorios.")
            return
        }

        // Iniciar sesión con Firebase
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful) {
                    mainActivity?.showToast("Inicio de sesión exitoso.")
                    // Navegar al menú principal tras el inicio de sesión exitoso
                    mainActivity?.replaceFragment(MenuFragment())
                } else {
                    // Mostrar error (ej. 'Contraseña incorrecta' o 'Usuario no encontrado')
                    val errorMessage = task.exception?.message ?: "Error desconocido al iniciar sesión."
                    mainActivity?.showToast("Fallo al iniciar sesión: $errorMessage")
                }
            }
    }

    /**
     * Navega al RegisterFragment.
     */
    private fun navigateToRegister() {
        // Usa el método de reemplazo de fragmento definido en MainActivity
        (activity as? MainActivity)?.replaceFragment(RegisterFragment())
    }
}