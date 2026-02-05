package com.tanish.practicejet

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tanish.practicejet.ui.theme.PracticeJetTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Signup : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SignupPage()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SignupPage() {
    var context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    )


    {
        Image(
            painter = painterResource(R.drawable.gym),
            contentDescription = ""

        )
        Spacer(modifier = Modifier.height(30.dp))
        Text(text = "Gym", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(
            modifier = Modifier
                .height(30.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Set Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(

            value = password,
            onValueChange = { password = it },
            label = { Text("Set  Password") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            singleLine = true

        )
        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = {

                if ("@" !in email) {
                    Toast.makeText(context, "enter @ in email", Toast.LENGTH_SHORT).show()

                } else if (password.length < 6) {
                    Toast.makeText(context, "enter min six char", Toast.LENGTH_SHORT).show()
                } else if (email.isEmpty()) {
                    Toast.makeText(context, "enter the email", Toast.LENGTH_SHORT).show()

                } else if (password.isEmpty()) {
                    Toast.makeText(context, "enter the password", Toast.LENGTH_SHORT).show()

                } else {
                    Toast.makeText(context, "NEW ID CREATED", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red
            )
        ) {
            Text(text = "signup")

        }
        Spacer(modifier = Modifier.height(50.dp))
        Text(
            text = "Back to login page ?",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,

            modifier = Modifier.clickable {
                val intent = Intent(context, MainActivity::class.java)
                context.startActivity(intent)
                (context as ComponentActivity).finish()
            })


    }

}





