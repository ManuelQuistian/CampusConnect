package com.example.campusconnect

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ProfileFragment : Fragment() {

    private lateinit var auth: FirebaseAuth

    private lateinit var profileImage: ImageView
    private lateinit var nameTextView: TextView
    private lateinit var emailTextView: TextView
    private lateinit var locationTextView: TextView
    private lateinit var progressBar: ProgressBar

    private val retrofitUser: Retrofit = Retrofit.Builder()
        .baseUrl("https://randomuser.me/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: ApiService = retrofitUser.create(ApiService::class.java)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        auth = FirebaseAuth.getInstance()

        profileImage = view.findViewById(R.id.image_view_profile)
        nameTextView = view.findViewById(R.id.text_view_name)
        emailTextView = view.findViewById(R.id.text_view_email)
        locationTextView = view.findViewById(R.id.text_view_location)
        progressBar = view.findViewById(R.id.progress_bar_profile)

        emailTextView.text = auth.currentUser?.email ?: "Email no disponible"

        fetchUserProfile()

        return view
    }

    private fun fetchUserProfile() {
        progressBar.visibility = View.VISIBLE

        CoroutineScope(Dispatchers.IO).launch {
            try {
                // Requiere las data classes para la respuesta de RandomUserResponse (User, Name, Location, Picture)
                val response = apiService.getRandomUser()
                val user = response.results.firstOrNull()

                launch(Dispatchers.Main) {
                    progressBar.visibility = View.GONE

                    if (user != null) {
                        nameTextView.text = user.name.getFullName()
                        locationTextView.text = user.location.getFullLocation()

                        Glide.with(this@ProfileFragment)
                            .load(user.picture.largeUrl)
                            .circleCrop()
                            .placeholder(R.drawable.ic_profile_placeholder)
                            .into(profileImage)
                    } else {
                        Toast.makeText(context, "No se pudo cargar el perfil aleatorio.", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                Log.e("Profile", "Error al cargar perfil", e)
                launch(Dispatchers.Main) {
                    progressBar.visibility = View.GONE
                    Toast.makeText(context, "Error de conexión al cargar perfil: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}