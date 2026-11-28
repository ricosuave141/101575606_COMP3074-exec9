// Aaron Balayo - 101575606
// COMP3074 - Web Service Lab 1

package com.ricosuave141.webservicecontacts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ricosuave141.webservicecontacts.ui.theme.WebServiceContactsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WebServiceContactsTheme {
                ContactApp()
            }
        }
    }
}
