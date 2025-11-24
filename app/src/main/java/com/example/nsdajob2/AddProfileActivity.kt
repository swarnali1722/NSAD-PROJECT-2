package com.example.nsdajob2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class AddProfileActivity : AppCompatActivity() {

    private lateinit var profileViewModel: UserProfileViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_profile)


        profileViewModel = ViewModelProvider(this)[UserProfileViewModel::class.java]


        val nameEditText = findViewById<EditText>(R.id.profileNameEt)
        val emailEditText = findViewById<EditText>(R.id.profileEmailEt)
        val dobEditText = findViewById<EditText>(R.id.profileDOBEt)
        val districtEditText = findViewById<EditText>(R.id.profileDistrictEt)
        val mobileEditText = findViewById<EditText>(R.id.profilemobileEt) // small typo: profilemobileEt → profileMobileEt


        findViewById<Button>(R.id.addBtn).setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val dob = dobEditText.text.toString().trim()
            val district = districtEditText.text.toString().trim()
            val mobile = mobileEditText.text.toString().trim()

            if (name.isNotEmpty() && email.isNotEmpty() && dob.isNotEmpty() && district.isNotEmpty() && mobile.isNotEmpty()) {
                val userProfile = UserProfile(
                    name = name,
                    email = email,
                    dob = dob,
                    district = district,
                    mobile = mobile
                )
                profileViewModel.insertUserProfile(userProfile)
                finish() // go back to previous screen
            } else {
                // Optional: show error if any field is empty
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
