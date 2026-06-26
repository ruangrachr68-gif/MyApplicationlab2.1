package com.example.myapplicationlab2

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var numMessage: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })

        numMessage = 10
        Log.i("nimMessage = ", "" + numMessage)

        numMessage++
        numMessage = numMessage + 1
        Log.i("nimMessage = ", "" + numMessage)

        val isFriend = true
        Log.i("isFriend = ", "" + isFriend)

        val contact = "Phonchai"
        val message = "This is my first APP "

        Toast.makeText(this, "Message from " + contact, Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "Message is " + message, Toast.LENGTH_SHORT).show()

        Log.i("message:", "In countUp method")
        var x = 0

        while (true) {
            x++
            Log.i("x =", "" + x)
            if (x == 3) {
                break
            }
            val mess = joinThese("Method ", "are ", "cool")
            Log.i("message=", mess)

            val area = getAreaCircle(5f)
            Log.i("area= ", "" + area)
        }
    }

    fun joinThese(a: String?, b: String, c: String?): String {
        return a + b + c
    }

    fun getAreaCircle(radius: Float): Float {
        return 3.14f * radius * radius
    }
}