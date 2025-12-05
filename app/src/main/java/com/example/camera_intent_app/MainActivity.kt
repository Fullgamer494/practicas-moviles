package com.example.camera_intent_app

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import kotlinx.coroutines.launch

data class RandomUserResponse(val results: List<UserResult>)
data class UserResult(
    val name: UserName,
    val location: UserLocation,
    val email: String,
    val phone: String,
    val picture: UserPicture,
    val dob: UserDob
)
data class UserName(val first: String, val last: String)
data class UserLocation(val city: String, val country: String)
data class UserPicture(val large: String)
data class UserDob(val age: Int)

interface RandomUserService {
    @GET("api/")
    suspend fun getUser(): RandomUserResponse
}

object RetrofitClient {
    private const val BASE_URL = "https://randomuser.me/"
    val service: RandomUserService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RandomUserService::class.java)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.LightGray) {
                    SmartIDCardScreen()
                }
            }
        }
    }
}

@Composable
fun SmartIDCardScreen() {
    var capturedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var userData by remember { mutableStateOf<UserResult?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        try {
            val response = RetrofitClient.service.getUser()
            userData = response.results.first()
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val bitmap = result.data?.extras?.get("data") as? Bitmap
            capturedBitmap = bitmap
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isLoading) {
            Text("Cargando datos...")
        } else {
            userData?.let { user ->

                IDCardComponent(user = user, capturedImage = capturedBitmap)

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val takePictureIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                        try {
                            cameraLauncher.launch(takePictureIntent)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6D00))
                ) {
                    Text("TOMAR FOTO")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {
                        isLoading = true
                        capturedBitmap = null
                        scope.launch {
                            try {
                                userData = RetrofitClient.service.getUser().results.first()
                            } catch(e: Exception){ }
                            isLoading = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("GENERAR OTRO USUARIO")
                }
            }
        }
    }
}

@Composable
fun IDCardComponent(user: UserResult, capturedImage: Bitmap?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(Color(0xFFFF6D00)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "IDENTIFICACIÓN OFICIAL",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .background(Color.LightGray)
                ) {
                    if (capturedImage != null) {
                        Image(
                            bitmap = capturedImage.asImageBitmap(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        AsyncImage(
                            model = user.picture.large,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(text = "NOMBRE:", fontSize = 10.sp, color = Color.Gray)
                    Text(text = "${user.name.first} ${user.name.last}", fontSize = 16.sp)

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(text = "UBICACIÓN:", fontSize = 10.sp, color = Color.Gray)
                    Text(text = "${user.location.city}, ${user.location.country}", fontSize = 14.sp)

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(text = "EDAD:", fontSize = 10.sp, color = Color.Gray)
                    Text(text = "${user.dob.age} años", fontSize = 14.sp)
                }
            }
        }
    }
}