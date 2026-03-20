package com.example.demo

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.ContactsContract
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.demo.ui.theme.Blue80
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.v(TAG, "onCreate Called")
        Toast.makeText(this, "onCreate Called", Toast.LENGTH_LONG).show()

        setContent {
            ContentView(R.drawable.descarga)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.v(TAG, "onStart Called")
        Toast.makeText(this, "onStart Called", Toast.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        Log.v(TAG, "onResume Called")
        Toast.makeText(this, "onResume Called", Toast.LENGTH_LONG).show()
    }

    override fun onPause() {
        super.onPause()
        Log.v(TAG, "onPause Called")
        Toast.makeText(this, "onPause Called", Toast.LENGTH_LONG).show()
    }

    override fun onRestart() {
        super.onRestart()
        Log.v(TAG, "onRestart Called")
        Toast.makeText(this, "onRestart Called", Toast.LENGTH_LONG).show()
    }

    override fun onStop() {
        super.onStop()
        Log.v(TAG, "onStop Called")
        Toast.makeText(this, "onStop Called", Toast.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.v(TAG, "onDestroy Called")
        Toast.makeText(this, "onDestroy Called", Toast.LENGTH_LONG).show()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContentView(image: Int) {

    var counter by rememberSaveable { mutableStateOf(0) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Aplicación", color = Color.White) },

                actions = {

                    IconButton(
                        onClick = {
                            Contactos(context)
                            Navegador(context)
                            Correo(context)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Compartir",
                            tint = Color.White
                        )
                    }

                    MinimalDropdownMenu()
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0D47A1)
                )
            )
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.Blue)
        ) {

            item {

                Image(
                    painter = painterResource(id = image),
                    contentDescription = stringResource(R.string.Image_description),
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillWidth
                )

                Row(
                    modifier = Modifier.padding(start = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.ic_favorite),
                        contentDescription = "Like",
                        modifier = Modifier.clickable { counter++ }
                    )

                    Text(
                        text = counter.toString(),
                        color = Color.Black,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            item {
                Text(
                    text = stringResource(R.string.message),
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally)
                        .padding(10.dp)
                )
            }

            item {
                Text(
                    text = stringResource(R.string.author),
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally)
                        .padding(10.dp)
                )
            }

            item {
                Text(
                    text = stringResource(R.string.message2),
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth(Alignment.CenterHorizontally)
                        .padding(10.dp)
                )
            }

            item {

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Blue80)
                        .padding(8.dp)
                ) {

                    item {
                        Image(
                            painter = painterResource(id = R.drawable.foto2),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(150.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    item {
                        Image(
                            painter = painterResource(id = R.drawable.foto3),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(150.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    item {
                        Image(
                            painter = painterResource(id = R.drawable.foto4),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(8.dp)
                                .size(150.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}

private fun Navegador(context: Context) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
    context.startActivity(intent)
}

private fun Contactos(context: Context) {
    val intent = Intent(Intent.ACTION_PICK).apply {
        type = ContactsContract.Contacts.CONTENT_TYPE
    }
    context.startActivity(intent)
}

private fun Correo(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:Floresoregelmariafernanda@gmail.com"))
    context.startActivity(intent)
}

@Preview(showBackground = true)
@Composable
fun ContentViewPreview() {
    ContentView(R.drawable.descarga)
}

@Composable
fun MinimalDropdownMenu(){
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box(modifier = Modifier.padding(16.dp)){
        IconButton(onClick = {expanded= !expanded}){
            Icon(Icons.Default.MoreVert, contentDescription = "More Options", tint = Color.Magenta)
        }
        DropdownMenu(expanded=expanded, onDismissRequest = {expanded= false}){

            DropdownMenuItem(
                text = {Text("WhatsApp")},
                onClick = {
                    expanded = false
                    val intent = Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://wa.me/5214491234567?text=Hola%20desde%20mi%20app"))
                    context.startActivity(intent)
                },
                        leadingIcon = {
                    Icon(Icons.Default.Favorite, contentDescription = null)
                }
            )

            DropdownMenuItem(
                text = {Text("Idioma")},
                onClick = {
                    expanded = false
                    context.startActivity(Intent(Settings.ACTION_LOCALE_SETTINGS))
                },
                leadingIcon = {
                    Icon(Icons.Default.Send, contentDescription = null)
                }
            )

            DropdownMenuItem(
                text = {Text("Red social")},
                onClick = {
                    expanded = false
                    context.startActivity(Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.facebook.com")))
                },
                leadingIcon = {
                    Icon(Icons.Default.AccountCircle, contentDescription = null)
                }
            )

            DropdownMenuItem(
                text = {Text("Settings")},
                onClick = {
                    expanded = false
                    context.startActivity(Intent(Settings.ACTION_SETTINGS))
                },
                leadingIcon = {
                    Icon(Icons.Default.Settings, contentDescription = null)
                }
            )

            DropdownMenuItem(
                text = {Text("About")},
                onClick = {
                    expanded = false
                    (context as? android.app.Activity)?.finish()
                },
                leadingIcon = {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                }
            )
        }
    }
}