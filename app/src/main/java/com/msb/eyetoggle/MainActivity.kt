
package com.msb.eyetoggle

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.msb.eyetoggle.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var visible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        updateText()
        binding.btnToggle.setOnClickListener {
            visible = !visible
            updateText()
        }
    }

    private fun updateText() {
        if (visible) {
            binding.tvAmount.text = getString(R.string.amount_visible)
            binding.btnToggle.setImageResource(R.drawable.ic_eye)
        } else {
            binding.tvAmount.text = getString(R.string.amount_hidden)
            binding.btnToggle.setImageResource(R.drawable.ic_eye_off)
        }
    }
}
