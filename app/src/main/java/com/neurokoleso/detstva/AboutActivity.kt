package com.neurokoleso.detstva

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.neurokoleso.detstva.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)

        try {
            val binding = ActivityAboutBinding.inflate(layoutInflater)
            setContentView(binding.root)
            binding.toolbar.setNavigationOnClickListener { finish() }
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.startup_error, e.message ?: ""), Toast.LENGTH_LONG).show()
            finish()
        }
    }
}
