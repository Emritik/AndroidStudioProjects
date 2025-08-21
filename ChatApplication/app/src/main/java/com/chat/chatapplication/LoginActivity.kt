package com.chat.chatapplication

import android.os.Bundle
import android.content.Intent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation


class LoginActivity() : ComponentActivity() {
    private lateinit var auth : FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = FirebaseAuth.getInstance()
        setContent {
            LoginScreen()
        }
    }

}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf <String?>(null) }
    var auth = FirebaseAuth.getInstance()

    val context = LocalContext.current

    Column (
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text( text = "Login", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Black)

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = { Text(text = "Email")},
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email")},
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it},
            label = { Text(text = "Password")},
            leadingIcon = { Icon(Icons.Default.Settings, contentDescription = "Password")},
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            visualTransformation = PasswordVisualTransformation()
        )

        Button(
            onClick = {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            var intent = Intent(context, MainActivity::class.java)
                            context.startActivity(intent)
                        }
                        else {
                            errorMessage = task.exception?.message
                        }
                    }
            }
        ) {
            Text( text = "Login")
        }
        if (errorMessage != null){
            Text( text = errorMessage!!, color = Color.Red)
        }
        TextButton(
            onClick = {
                var intent = Intent(context, SignUpActivity:: class.java)
                context.startActivity(intent)
            }
        ) {
            Text(text = "Don't have an account?", color = Color.Black)
        }
    }

}
