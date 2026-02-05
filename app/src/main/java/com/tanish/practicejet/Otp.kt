package com.tanish.practicejet

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.material3.Button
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
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color


class Otp : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OtpPage()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OtpPage() {
    val context = LocalContext.current
    var one by remember { mutableStateOf("") }
    var two by remember { mutableStateOf("") }
    var three by remember { mutableStateOf("") }
    var four by remember { mutableStateOf("") }

    val focus2 = remember { FocusRequester() }     // dependency add ke hai focus ke
    val focus3 = remember { FocusRequester() }
    val focus4 = remember { FocusRequester() }


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {

        Text(
            text = "ENTER THE OTP",
            modifier = Modifier.padding(top = 60.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(30.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        )

        {
            OutlinedTextField(  // one box
                value = one,
                onValueChange = {
                    if (it.length == 1) {
                        focus2.requestFocus()
                    }
                    if (it.length <= 1 && it.toIntOrNull() != null) {
                        one = it
                    }
                },
                modifier = Modifier.size(70.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),

                singleLine = true


            )
            Spacer(modifier = Modifier.width(10.dp))
            OutlinedTextField(       //second box
                value = two,
                onValueChange = {
                    if (
                        it.length <= 1 && it.toIntOrNull() != null
                    ) {
                        two = it
                        if (it.length == 1) {
                            focus3.requestFocus()
                        }

                    }
                },
                modifier = Modifier
                    .size(70.dp)
                    .focusRequester(focus2),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                singleLine = true

            )
            Spacer(
                modifier = Modifier.width(10.dp)
            )
            OutlinedTextField(    // third box
                value = three,
                onValueChange = {
                    if (
                        it.length <= 1 && it.toIntOrNull() != null

                    ) {
                        three = it

                        if (it.length == 1) {
                            focus4.requestFocus()

                        }
                    }
                },
                modifier = Modifier
                    .size(70.dp)
                    .focusRequester(focus3),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                singleLine = true


            )
            Spacer(modifier = Modifier.width(10.dp))
            OutlinedTextField(
                value = four,
                onValueChange = {
                    if (
                        it.length <= 1 && it.toIntOrNull() != null
                    ) {
                        four = it
                        if (it.length == 1) {
                            focus4.requestFocus()

                        }

                    }
                },
                modifier = Modifier
                    .size(70.dp)
                    .focusRequester(focus4),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),

                singleLine = true

            )


        }

        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = {
                if (one.isEmpty()) {
                    Toast.makeText(context, "enter 1stplace", Toast.LENGTH_SHORT).show()

                } else if (two.isEmpty()) {
                    Toast.makeText(context, "enter 2rdplace", Toast.LENGTH_SHORT).show()
                } else if (three.isEmpty()) {
                    Toast.makeText(context, "enter 3thplace", Toast.LENGTH_SHORT).show()
                } else if (four.isEmpty()) {
                    Toast.makeText(context, "enter 4thplace", Toast.LENGTH_SHORT).show()
                } else {
                    val intent = Intent(context, MainActivity::class.java)
                    context.startActivity(intent)
                    (context as ComponentActivity).finish()

                    Toast.makeText(context, "otp is submited", Toast.LENGTH_SHORT).show()

                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray
            )
        ) {
            Text(
                text = "verify",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }


    }


}