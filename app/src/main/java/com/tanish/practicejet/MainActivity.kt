package com.tanish.practicejet

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.font.FontWeight.Companion.Thin
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.intellij.lang.annotations.JdkConstants
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import java.nio.file.WatchEvent


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginPage()

        }
    }
}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun LoginPage() {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally

    )

    {
        Image(
            painter = painterResource(R.drawable.gym),
            contentDescription = ""
        )
        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "gym ",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("enter the email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(30.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("enter the password") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            singleLine = true

        )
        Spacer(modifier = Modifier.height(35.dp))
        Button(
            onClick = {
                when {
                    name.isEmpty() -> {
                        Toast.makeText(context, "enter the Name ", Toast.LENGTH_SHORT).show()
                    }

                    "@" !in name -> {
                        Toast.makeText(context, "enter @ in the mail", Toast.LENGTH_SHORT).show()

                    }

                    password.isEmpty() -> {
                        Toast.makeText(context, "password", Toast.LENGTH_SHORT).show()

                    }

                    password.length < 6 -> {
                        Toast.makeText(context, "enter password of 6 words", Toast.LENGTH_SHORT)
                            .show()
                    }

                    name != "tanish@coder" || password != "tanish" -> {
                        Toast.makeText(context, "Incorrect password or email", Toast.LENGTH_SHORT)
                            .show()
                    }

                    else -> {
                        Toast.makeText(context, "login succeful", Toast.LENGTH_SHORT).show()
                    }
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp),
            shape = RoundedCornerShape(7.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.DarkGray,


                )
        )

        {
            Text(
                text = "login",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(30.dp))


        Row() {
            Text(
                text = "if you do not have account  plz",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "forgot password?",
                modifier = Modifier.clickable {
                    val intent = Intent(context, OtpGenr::class.java)
                    context.startActivity(intent)
                    (context as ComponentActivity).finish()
                })
        }

        Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "Signup?",
            fontWeight = Bold,
            fontSize = 20.sp, modifier = Modifier.clickable {
                Toast.makeText(context, "clicked signup", Toast.LENGTH_SHORT).show()
                val intent = Intent(context, Signup()::class.java)
                context.startActivity(intent)
                (context as ComponentActivity).finish()

            })

    }

}