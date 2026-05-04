package com.example.lab10rmp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab10rmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Basic Animations
        binding.btnBlink.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(this, R.anim.blink)
            binding.animationTarget.startAnimation(anim)
        }

        binding.btnRotate.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(this, R.anim.rotate)
            binding.animationTarget.startAnimation(anim)
        }

        binding.btnFadeIn.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            binding.animationTarget.startAnimation(anim)
        }

        binding.btnMove.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(this, R.anim.move)
            binding.animationTarget.startAnimation(anim)
        }

        binding.btnSlide.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(this, R.anim.slide)
            binding.animationTarget.startAnimation(anim)
        }

        binding.btnAnimated.setOnClickListener {
            binding.btnAnimated.animate()
                .scaleX(0.9f)
                .scaleY(0.9f)
                .alpha(0.5f)
                .setDuration(100)
                .withEndAction {
                    binding.btnAnimated.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .alpha(1.0f)
                        .setDuration(100)
                        .start()
                }.start()
        }

        // CardView Animation (Complex)
        binding.cardView.setOnClickListener {
            binding.cardView.animate()
                .scaleX(1.1f)
                .scaleY(1.1f)
                .rotation(5f)
                .setDuration(200)
                .withEndAction {
                    binding.cardView.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .rotation(0f)
                        .setDuration(200)
                        .start()
                }.start()
        }

        // RecyclerView Setup
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val items = List(10) { "Item #$it" }
        val adapter = MyAdapter(items)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    inner class MyAdapter(private val items: List<String>) : RecyclerView.Adapter<MyAdapter.ViewHolder>() {
        
        inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val textView: TextView = view.findViewById(R.id.item_text)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_view, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.textView.text = items[position]
            // Item Animation
            val animation = AnimationUtils.loadAnimation(holder.itemView.context, android.R.anim.slide_in_left)
            holder.itemView.startAnimation(animation)
        }

        override fun getItemCount() = items.size
    }
}