package com.example.array_user

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.array_user.ui.theme.Array_UserTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Main variable declarations
        val editText = findViewById<EditText>(R.id.editInput)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val textOutput = findViewById<TextView>(R.id.txtOutput)

        btnCalculate.setOnClickListener {
            //input declaration
            val input = editText.text.toString()

            if(input.isEmpty()){
                textOutput.text = "Please enter numbers like 70,85,60"
                return@setOnClickListener
            }

            try {
                //Convert input to array
                val numbers = input.split(",").map {
                    it.trim().toInt()
                }

                var total = 0
                var highest = numbers[0]
                var lowest = numbers[0]

                var result = "Numbers:\n"

                for (num in numbers) {
                    result += "$num\n"
                    total += num

                    if (num > highest) {
                        highest = num
                    }

                    if (num < lowest) {
                        lowest = num
                    }
                }

                val average = total / numbers.size

                result += "\nTotal:$total"
                result += "\nAverage:$average"
                result += "\nHighest:$highest"
                result += "\nLowest:$lowest"

                textOutput.text = result
            } catch (e: Exception) {


            }
        }
    }
}

