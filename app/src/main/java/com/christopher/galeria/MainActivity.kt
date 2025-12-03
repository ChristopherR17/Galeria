package com.christopher.galeria

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {

    private lateinit var btnSelectImage: Button
    private lateinit var imageView: ImageView
    private lateinit var tvImageInfo: TextView

    // Código corto como en la documentación
    private val getContent = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        // Handle the returned Uri
        uri?.let {
            imageView.setImageURI(it)
            tvImageInfo.text = "Imagen: ${it.lastPathSegment}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSelectImage = findViewById(R.id.btnSelectImage)
        imageView = findViewById(R.id.imageView)
        tvImageInfo = findViewById(R.id.tvImageInfo)

        btnSelectImage.setOnClickListener {
            getContent.launch("image/*")
        }
    }
}