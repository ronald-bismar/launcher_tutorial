package com.example.launcher_tutorial

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import com.example.launcher_tutorial.ui.theme.Launcher_tutorialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val apps = packageManager.queryIntentActivities(
            intent,
            PackageManager.MATCH_ALL
        )

        val installedApps = apps.map {

            AppInfo(
                appName = it.loadLabel(packageManager).toString(),
                packageName = it.activityInfo.packageName,
                icon = it.loadIcon(packageManager)
            )
        }

        setContent {
            Launcher_tutorialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyVerticalGrid(
                        modifier = Modifier
                            .padding(innerPadding)
                            .paint(
                                painter = painterResource(id = R.drawable.neon_joystick),
                                contentScale = ContentScale.Crop
                            ),
                        columns = GridCells.Fixed(4)
                    ) {

                        items(installedApps) { app ->
                            Column(
                                modifier = Modifier
                                    .padding(20.dp)
                                    .clickable(
                                        onClick = {
                                            val intent =
                                                packageManager.getLaunchIntentForPackage(app.packageName)
                                            startActivity(intent)
                                        }
                                    )
                                        ,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {

                                        Image(
                                            bitmap = app.icon.toBitmap().asImageBitmap(),
                                            contentDescription = app.appName
                                )

                                Text(
                                    text = app.appName,
                                    maxLines = 1,
                                    textAlign = TextAlign.Center,
                                    fontSize = 12.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
