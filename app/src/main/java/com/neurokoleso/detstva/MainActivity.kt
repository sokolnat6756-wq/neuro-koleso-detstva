package com.neurokoleso.detstva

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.neurokoleso.detstva.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var statsRepository: StatsRepository
    private var currentTask: Task? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, true)

        try {
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)

            statsRepository = StatsRepository(this)

            binding.taskCard.visibility = View.GONE
            binding.confettiView.visibility = View.INVISIBLE

            binding.btnAchievements.setOnClickListener {
                startActivity(Intent(this, AchievementsActivity::class.java))
            }

            binding.btnAbout.setOnClickListener {
                startActivity(Intent(this, AboutActivity::class.java))
            }

            binding.spinButton.setOnClickListener { spinWheel() }

            binding.doneButton.setOnClickListener {
                currentTask?.let {
                    statsRepository.recordTaskCompleted()
                    binding.doneButton.isEnabled = false
                    binding.doneButton.text = getString(R.string.task_done_confirmed)
                    binding.confettiView.burstCelebration()
                }
            }
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.startup_error, e.message ?: ""), Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun spinWheel() {
        if (binding.wheelView.isSpinning()) return

        binding.taskCard.visibility = View.GONE
        binding.confettiView.visibility = View.INVISIBLE
        binding.wheelView.clearHighlight()
        binding.spinButton.isEnabled = false
        binding.doneButton.isEnabled = true
        binding.doneButton.text = getString(R.string.task_done)

        val task = TaskRepository.getRandomTask()
        currentTask = task
        statsRepository.recordSpin(task.category)

        binding.wheelView.spinToCategory(task.category) {
            showTask(task)
            binding.spinButton.isEnabled = true
        }
    }

    private fun showTask(task: Task) {
        binding.taskCategoryIcon.text = task.category.emoji
        binding.taskCategoryName.text = task.category.displayName
        binding.taskTitle.text = task.title
        binding.taskDescription.text = task.description

        binding.taskCard.setCardBackgroundColor(
            ContextCompat.getColor(this, task.category.colorResId)
        )

        binding.taskCard.alpha = 0f
        binding.taskCard.scaleX = 0.75f
        binding.taskCard.scaleY = 0.75f
        binding.taskCard.translationY = 48f
        binding.taskCard.visibility = View.VISIBLE

        binding.taskCard.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .translationY(0f)
            .setDuration(550)
            .setInterpolator(OvershootInterpolator(1.1f))
            .start()

        binding.taskCategoryIcon.animate()
            .rotation(-12f)
            .setDuration(300)
            .withEndAction {
                binding.taskCategoryIcon.animate()
                    .rotation(0f)
                    .setDuration(250)
                    .setInterpolator(DecelerateInterpolator())
                    .start()
            }
            .start()
    }
}
