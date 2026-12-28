package com.example.C39A.view

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.C39A.R
import com.example.C39A.repository.UserRepoImpl
import com.example.C39A.ui.theme.MyApplicationTheme
import com.example.C39A.ui.theme.Skyblue
import com.example.C39A.viewmodel.UserViewModel

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                LoginBody()
            }
        }
    }
}

@Composable
fun LoginBody(){

    val context = LocalContext.current
    val activity = context as? Activity
    val isPreview = LocalInspectionMode.current

    val userVM = if (!isPreview) remember { UserViewModel(UserRepoImpl()) } else null

    val sharedPreferences = remember(isPreview) {
        if (isPreview) null else context.getSharedPreferences("User", Context.MODE_PRIVATE)
    }
    val localEmail = remember(sharedPreferences) {
        sharedPreferences?.getString("email", "") ?: ""
    }
    val localPassword = remember(sharedPreferences) {
        sharedPreferences?.getString("password", "") ?: ""
    }

    var username by remember { mutableStateOf(localEmail) }
    var password by remember { mutableStateOf(localPassword) }
    var rememberMe by remember { mutableStateOf(localEmail.isNotEmpty()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(3.dp)
            .background(color = Color.White)


    ) {
        Spacer(modifier = Modifier.height(80.dp))
        //sign in
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text("Sign in", style = TextStyle(
                fontSize = 29.sp,
                color = Skyblue,
                fontWeight = FontWeight.W600,
            ))
        }

        //texts afteer sign in

        Spacer(Modifier.height(20.dp))
        Text(
            "Welcome back! Please enter your details.",
            style = TextStyle(
                fontSize = 16.sp,
                color = Color.Gray,
                fontWeight = FontWeight.W400,
                textAlign = TextAlign.Center,
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // card face and google button

        Row(
            modifier = Modifier
                .padding(vertical = 15.dp, horizontal = 15.dp)
                .fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.width(10.dp))

            SocialMediaCard(
                "Facebook", R.drawable.facebook, Modifier
                    .weight(1f)
                    .height(70.dp)
            )

            Spacer(Modifier.width(10.dp))
            SocialMediaCard(
                "Google", R.drawable.goodle, Modifier
                    .weight(1f)
                    .height(70.dp)
            )


        }
    // or and line
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically

        ) {
            HorizontalDivider(
                thickness = 1.dp,
                modifier = Modifier.weight(1f),
            )
            Text("OR", modifier = Modifier.padding(horizontal = 10.dp))
            HorizontalDivider(
                thickness = 1.dp,
                modifier = Modifier.weight(1f)
            )
        }


        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            placeholder = { Text("Email / Username") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedTextColor = Color.Blue,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
                focusedTextColor = Color.Blue,
                focusedIndicatorColor = Color.Green,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        )
        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { rememberMe = !rememberMe }
            ) {
                Checkbox(
                    checked = rememberMe,
                    onCheckedChange = { rememberMe = it }
                )
                Text("Remember me")
            }
            TextButton(onClick = {
                val intent = Intent(context, ForgetPasswordActivity::class.java)
                context.startActivity(intent)
            }) {
                Text("Forgot Password?")
            }
        }
        Button(
            onClick = {
                if (username.isBlank() || password.isBlank()) {
                    Toast.makeText(context, "Please enter email and password", Toast.LENGTH_SHORT).show()
                } else {
                    val trimmedEmail = username.trim()
                    userVM?.login(trimmedEmail, password) { success, message ->
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        if (success) {
                            sharedPreferences?.edit()?.apply {
                                if (rememberMe) {
                                    putString("email", trimmedEmail)
                                    putString("password", password)
                                } else {
                                    remove("email")
                                    remove("password")
                                }
                                apply()
                            }
                            val intent = Intent(context, DashboardActivity::class.java)
                            intent.putExtra("email", trimmedEmail)
                            intent.putExtra("password", password)
                            context.startActivity(intent)
                            activity?.finish()
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            Text("Login")
        }


        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Don't have an account? Sign up",
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    val intent = Intent(context, RegistrationActivity::class.java)
                    context.startActivity(intent)
                },
            textAlign = TextAlign.Center,
            color = Color.Blue
        )


    }
}



@Composable
fun SocialMediaCard(label: String, image: Int, modifier: Modifier) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Blue.copy(0.1f)
        )
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painterResource(image),
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(label, style = TextStyle(
                fontWeight = FontWeight.W600
            ))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginReview(){
    MyApplicationTheme {
        LoginBody()
    }
}
