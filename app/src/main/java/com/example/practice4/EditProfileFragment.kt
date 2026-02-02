package com.example.practice4

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class EditProfileFragment : Fragment(R.layout.fragment_edit_profile) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tilEmail = view.findViewById<TextInputLayout>(R.id.tilEmail)
        val etName = view.findViewById<TextInputEditText>(R.id.etName)
        val etEmail = view.findViewById<TextInputEditText>(R.id.etEmail)

        etName.setText(UserPrefs.getName(requireContext()))
        etEmail.setText(UserPrefs.getEmail(requireContext()))

        view.findViewById<MaterialButton>(R.id.btnSave).setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            val email = etEmail.text?.toString()?.trim().orEmpty()

            // ❗ ВАЛИДАЦИЯ EMAIL
            if (email.isBlank()) {
                tilEmail.error = "Email is required"
                return@setOnClickListener
            }

            if (!email.contains("@")) {
                tilEmail.error = "Invalid email format"
                return@setOnClickListener
            }

            tilEmail.error = null // очищаем ошибку

            UserPrefs.save(requireContext(), name, email)
            Toast.makeText(requireContext(), "Profile saved", Toast.LENGTH_SHORT).show()

            parentFragmentManager.popBackStack()
        }

        view.findViewById<MaterialButton>(R.id.btnCancel).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
