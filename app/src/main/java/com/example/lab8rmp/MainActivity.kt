package com.example.lab8rmp

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.android.volley.Request
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.VolleyError
import android.widget.ImageView
import com.example.lab8rmp.ui.theme.Lab8rmpTheme
import org.json.JSONArray

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab8rmpTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CatViewer(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CatViewer(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    
    // History for Prev/Next
    val history = remember { mutableStateListOf<String>() }
    var currentIndex by remember { mutableIntStateOf(-1) }

    fun loadImage(url: String) {
        isLoading = true
        val imageRequest = ImageRequest(
            url,
            { response: Bitmap ->
                bitmap = response
                isLoading = false
            },
            0,
            0,
            ImageView.ScaleType.FIT_CENTER,
            Bitmap.Config.RGB_565,
            { error: VolleyError ->
                isLoading = false
                Toast.makeText(context, "Image load error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        )
        VolleySingleton.getInstance(context).addToRequestQueue(imageRequest)
    }

    fun fetchNewCat() {
        isLoading = true
        val url = "https://api.thecatapi.com/v1/images/search"
        val jsonArrayRequest = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response: JSONArray ->
                val catUrl = response.getJSONObject(0).getString("url")
                history.add(catUrl)
                currentIndex = history.size - 1
                loadImage(catUrl)
            },
            { error: VolleyError ->
                isLoading = false
                Toast.makeText(context, "API error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        )
        VolleySingleton.getInstance(context).addToRequestQueue(jsonArrayRequest)
    }

    // Initial fetch
    LaunchedEffect(Unit) {
        if (history.isEmpty()) {
            fetchNewCat()
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                if (isLoading) {
                    CircularProgressIndicator()
                } else {
                    bitmap?.let {
                        Image(
                            bitmap = it.asImageBitmap(),
                            contentDescription = "Cat Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    } ?: Text("No image loaded")
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    if (currentIndex > 0) {
                        currentIndex--
                        val prevUrl = history[currentIndex]
                        loadImage(prevUrl)
                    }
                },
                enabled = currentIndex > 0 && !isLoading
            ) {
                Text("Prev")
            }

            Button(
                onClick = {
                    if (currentIndex < history.size - 1) {
                        currentIndex++
                        val nextUrl = history[currentIndex]
                        loadImage(nextUrl)
                    } else {
                        fetchNewCat()
                    }
                },
                enabled = !isLoading
            ) {
                Text(if (currentIndex < history.size - 1) "Next" else "Fetch New")
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "History: ${currentIndex + 1} / ${history.size}",
            style = MaterialTheme.typography.bodySmall
        )
    }
}