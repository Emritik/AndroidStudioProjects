package com.example.chatapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.google.firebase.FirebaseApp


class SignUpActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        FirebaseApp.initializeApp(this)
        auth = FirebaseAuth.getInstance()
        setContent {
            SignUpScreen()
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SignUpScreen() {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var auth = FirebaseAuth.getInstance()

    val context = LocalContext.current

    Column (
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text= "Sign Up",
            fontSize = 32.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
        )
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
            label = { Text( text = " Password")},
            leadingIcon = { Icon(Icons.Default.Settings, contentDescription = "Password")},
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            visualTransformation = PasswordVisualTransformation()
        )
        OutlinedTextField (
            value = confirmPassword,
            onValueChange = { confirmPassword = it},
            label = { Text(text = " Confirm password")},
            leadingIcon = {Icon(Icons.Default.Settings, contentDescription = "Confirm Password")},
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            visualTransformation = PasswordVisualTransformation()
        )
        Button(
            onClick = {
                if (password == confirmPassword){
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful){
                                val intent = Intent(context, LoginActivity::class.java)
                                context.startActivity(intent)
                            }
                            else {
                                errorMessage = task.exception?.message
                            }
                        }
                }
                else{
                    errorMessage = "Password do not match"
                }
            }
        ) {
            Text(text = "Sign Up")
        }
        if (errorMessage != null){
            Text( text = errorMessage!!, color = Color.Red)
        }
        Spacer(modifier = Modifier.padding(16.dp))

        TextButton(
            onClick = {
                val intent = Intent(context, LoginActivity:: class.java)
                context.startActivity(intent)
            }
        ) {
            Text( text = "Already have an account? ", color = Color.Black)
        }
    }
}