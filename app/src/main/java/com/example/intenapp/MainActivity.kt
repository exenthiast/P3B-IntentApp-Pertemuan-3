package com.example.intenapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intenapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    companion object {
        const val EXTRA_NAME = "data_name"
        const val EXTRA_ADDRESS = "data_address"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Log.d("MAINACTIVITY", "onCreate dipanggil")

        with(binding) {
            btnToSecondActivity.setOnClickListener {
                var intentToSecondActivity = Intent(
                    this@MainActivity,
                    SecondActivity::class.java)
                intentToSecondActivity.putExtra(MainActivity.EXTRA_NAME, "Alfiz")
                intentToSecondActivity.putExtra(MainActivity.EXTRA_ADDRESS, "Prambanan")
                startActivity(intentToSecondActivity)
            }
        }

    }

    override fun onStart() {
        super.onStart()
        Log.d("MAINACTIVITY", "onStart dipanggil")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MAINACTIVITY", "onResume dipanggil")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MAINACTIVITY", "onPause dipanggil")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MAINACTIVITY", "onStop dipanggil")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MAINACTIVITY", "onDestroy dipanggil")
    }
}
