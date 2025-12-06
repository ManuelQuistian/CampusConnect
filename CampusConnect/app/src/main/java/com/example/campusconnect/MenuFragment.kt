package com.example.campusconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth

class MenuFragment : Fragment() {

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_menu, container, false)

        auth = FirebaseAuth.getInstance()

        val productListButton: Button = view.findViewById(R.id.button_product_list)
        val profileButton: Button = view.findViewById(R.id.button_profile)
        val logoutButton: Button = view.findViewById(R.id.button_logout)

        productListButton.setOnClickListener {
            (activity as MainActivity).loadFragment(ProductListFragment(), true)
        }

        profileButton.setOnClickListener {
            (activity as MainActivity).loadFragment(ProfileFragment(), true)
        }

        logoutButton.setOnClickListener {
            auth.signOut()
            Toast.makeText(context, "Sesión cerrada.", Toast.LENGTH_SHORT).show()
            (activity as MainActivity).loadFragment(LoginFragment(), false)
        }

        return view
    }
}