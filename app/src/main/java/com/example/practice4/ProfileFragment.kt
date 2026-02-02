package com.example.practice4

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private lateinit var tvFullName: TextView
    private lateinit var tvEmail: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvFullName = view.findViewById(R.id.tvFullName)
        tvEmail = view.findViewById(R.id.tvEmail)

        view.findViewById<MaterialButton>(R.id.btnEditProfile).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.container, EditProfileFragment())
                .addToBackStack(null)
                .commit()
        }

        view.findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            UserPrefs.clear(requireContext())
            loadUser()
            Toast.makeText(requireContext(), "Logout", Toast.LENGTH_SHORT).show()
        }

        loadUser()
    }

    override fun onResume() {
        super.onResume()
        loadUser()
    }

    private fun loadUser() {
        val name = UserPrefs.getName(requireContext())
        val email = UserPrefs.getEmail(requireContext())

        tvFullName.text = if (name.isBlank()) "" else name
        tvEmail.text = if (email.isBlank()) "" else email
    }
}
