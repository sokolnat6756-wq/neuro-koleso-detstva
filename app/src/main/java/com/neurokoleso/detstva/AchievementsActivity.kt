package com.neurokoleso.detstva

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.neurokoleso.detstva.databinding.ActivityAchievementsBinding

class AchievementsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAchievementsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)

        try {
            binding = ActivityAchievementsBinding.inflate(layoutInflater)
            setContentView(binding.root)
            binding.toolbar.setNavigationOnClickListener { finish() }
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.startup_error, e.message ?: ""), Toast.LENGTH_LONG).show()
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        refreshStats()
    }

    private fun refreshStats() {
        val stats = StatsRepository(this)

        binding.completedCount.text = stats.completedTasks.toString()
        binding.spinCount.text = stats.spinCount.toString()

        val favorite = stats.getFavoriteCategory()
        binding.favoriteCategory.text = if (favorite != null) {
            "${favorite.emoji} ${favorite.displayName}"
        } else {
            getString(R.string.no_favorite_yet)
        }
    }
}
