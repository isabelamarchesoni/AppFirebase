package br.edu.fatecpg.appfirebase

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.edu.fatecpg.appfirebase.databinding.ActivityUserBinding
import com.bumptech.glide.Glide
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth

class UserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = FirebaseAuth.getInstance().currentUser

        binding.txvNome.text = user?.displayName?.ifEmpty { "Sem nome" } ?: "Sem nome"
        binding.txvEmail.text = user?.email ?: "Sem email"

        val provedor = user?.providerData
            ?.map { it.providerId }
            ?.filter { it != "firebase" }
            ?.joinToString()
        binding.txvProvedor.text = "Login via: ${provedor ?: "desconhecido"}"

        user?.photoUrl?.let {
            Glide.with(this)
                .load(it)
                .circleCrop()
                .into(binding.imgPerfil)
        }

        binding.btnLogout.setOnClickListener {
            AuthUI.getInstance().signOut(this).addOnCompleteListener {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }
}