package com.tanish.practicejet

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.tanish.practicejet.ui.theme.PracticeJetTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class OtpGenr : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OtpGeneration()

        }
    }
}

// emailvalidation
fun isValidEmail(email: String): Boolean {
    return Patterns.EMAIL_ADDRESS.matcher(email).matches()
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OtpGeneration() {
    val context = LocalContext.current
    var Email by remember() { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {


            Image(
                painter = painterResource(R.drawable.email),
                contentDescription = "email"
            )
            Text(
                text = "Enter the Email ",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        

        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(
            value = Email,
            onValueChange = {
                Email = it
                error = !isValidEmail(Email)
            },
            label = { Text("Enter Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),

            )

        Spacer(modifier = Modifier.height(36.dp))


        Button(
            onClick = {
                if (Email.isEmpty()) {
                    Toast.makeText(context, "Enter the email", Toast.LENGTH_SHORT).show()
                } else if (error) {
                    Toast.makeText(context, "enter valid email i.e .com or @", Toast.LENGTH_SHORT)
                        .show()
                } else {


                    Toast.makeText(context, "Email Sended", Toast.LENGTH_SHORT).show()
                    val intent = Intent(context, Otp::class.java)
                    context.startActivity(intent)
                    (context as ComponentActivity).finish()
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            shape = RoundedCornerShape(20.dp)

        ) {
            Text(
                text = "SEND"
            )
        }


    }

}

